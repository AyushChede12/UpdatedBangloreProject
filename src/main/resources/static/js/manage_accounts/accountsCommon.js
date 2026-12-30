(function (window, $) {
	'use strict';

	var AccountsUI = {};

	AccountsUI.escapeHtml = function (value) {
		if (value === null || value === undefined) return '';
		return String(value)
			.replace(/&/g, '&amp;')
			.replace(/</g, '&lt;')
			.replace(/>/g, '&gt;')
			.replace(/"/g, '&quot;')
			.replace(/'/g, '&#39;');
	};

	AccountsUI.formatAmount = function (value) {
		var num = parseFloat(value);
		if (isNaN(num)) num = 0;
		return num.toLocaleString('en-IN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
	};

	AccountsUI.notify = function (message, isError) {
		var $box = $('#accountsAlertBox');
		if ($box.length) {
			$box.stop(true, true)
				.removeClass('alert-success alert-danger')
				.addClass(isError ? 'alert-danger' : 'alert-success')
				.html('<strong>' + (isError ? 'Error: ' : 'Success: ') + '</strong>' + AccountsUI.escapeHtml(message))
				.fadeIn(150);
			setTimeout(function () {
				$box.fadeOut(400);
			}, 4500);
		} else {
			alert(message);
		}
	};

	AccountsUI.extractError = function (xhr) {
		if (xhr && xhr.responseJSON && xhr.responseJSON.message) {
			return xhr.responseJSON.message;
		}
		if (xhr && xhr.responseText) {
			try {
				var parsed = JSON.parse(xhr.responseText);
				if (parsed && parsed.message) return parsed.message;
			} catch (e) {}
		}
		return 'Operation failed. Please check inputs and try again.';
	};

	AccountsUI.postJson = function (url, payload, onSuccess, onError) {
		$.ajax({
			type: 'POST',
			url: url,
			contentType: 'application/json',
			data: JSON.stringify(payload),
			success: function (res) {
				if (typeof onSuccess === 'function') onSuccess(res);
			},
			error: function (xhr) {
				var msg = AccountsUI.extractError(xhr);
				if (typeof onError === 'function') onError(msg, xhr);
				else AccountsUI.notify(msg, true);
			}
		});
	};

	AccountsUI.postAction = function (url, onSuccess, onError) {
		$.ajax({
			type: 'POST',
			url: url,
			success: function (res) {
				if (typeof onSuccess === 'function') onSuccess(res);
			},
			error: function (xhr) {
				var msg = AccountsUI.extractError(xhr);
				if (typeof onError === 'function') onError(msg, xhr);
				else AccountsUI.notify(msg, true);
			}
		});
	};

	AccountsUI.fetchNextNumbers = function (onSuccess) {
		$.get('/api/accounts/next-numbers', function (res) {
			if (res && res.data && typeof onSuccess === 'function') {
				onSuccess(res.data);
			}
		});
	};

	AccountsUI.loadBranches = function ($select, $codeInput, includeAll, onDone) {
		if (!$select || !$select.length) return;
		$.get('/api/accounts/branches', function (res) {
			var list = (res && res.data) ? res.data : [];
			$select.empty();
			$select.append(includeAll ? '<option value="ALL">All Branches</option>' : '<option value="">-- Select Branch --</option>');
			$.each(list, function (_, b) {
				var name = b.branchName || '';
				var code = b.branchCode || '';
				if (name) {
					$select.append('<option value="' + AccountsUI.escapeHtml(name) + '" data-code="' + AccountsUI.escapeHtml(code) + '">' + AccountsUI.escapeHtml(name) + (code ? ' (' + AccountsUI.escapeHtml(code) + ')' : '') + '</option>');
				}
			});
			if ($codeInput && $codeInput.length) {
				$select.off('change.accBranch').on('change.accBranch', function () {
					var code = $(this).find('option:selected').attr('data-code') || '';
					$codeInput.val(code);
				});
			}
			if (typeof onDone === 'function') onDone(list);
		});
	};

	AccountsUI.loadBanks = function ($select, includeCash, onDone) {
		if (!$select || !$select.length) return;
		$.get('/api/accounts/banks', function (res) {
			var list = (res && res.data) ? res.data : [];
			$select.empty();
			$select.append('<option value="">-- Select Bank / Mode --</option>');
			if (includeCash) {
				$select.append('<option value="Cash" data-gl="1001" data-acc="CASH-COUNTER" data-bal="0">Cash Counter</option>');
			}
			$.each(list, function (_, b) {
				var name = b.bankName || '';
				var acc = b.accountNo || '';
				var bal = b.openingBalance !== null && b.openingBalance !== undefined ? b.openingBalance : 0;
				var bankId = b.bankId || '';
				if (name) {
					$select.append(
						'<option value="' + AccountsUI.escapeHtml(name) + '" data-gl="' + AccountsUI.escapeHtml(bankId || '1002') + '" data-acc="' + AccountsUI.escapeHtml(acc) + '" data-bal="' + bal + '">' +
						AccountsUI.escapeHtml(name) + (acc ? ' (' + AccountsUI.escapeHtml(acc) + ')' : '') +
						'</option>'
					);
				}
			});
			if (typeof onDone === 'function') onDone(list);
		});
	};

	AccountsUI.loadLedgers = function ($select, $glNoInput, includeAll, onDone) {
		if (!$select || !$select.length) return;
		$.get('/api/accounts/ledgers', function (res) {
			var list = (res && res.data) ? res.data : [];
			$select.empty();
			$select.append(includeAll ? '<option value="ALL">All Ledgers</option>' : '<option value="">-- Select GL Head / Ledger --</option>');
			$.each(list, function (_, l) {
				var name = l.ledgername || '';
				var glNo = l.glHeadNo || '';
				var grp = l.selectgroup || '';
				$select.append(
					'<option value="' + AccountsUI.escapeHtml(name) + '" data-glno="' + AccountsUI.escapeHtml(glNo) + '" data-group="' + AccountsUI.escapeHtml(grp) + '">' +
					AccountsUI.escapeHtml(name) + (grp ? ' [' + AccountsUI.escapeHtml(grp) + ']' : '') +
					'</option>'
				);
			});
			if ($glNoInput && $glNoInput.length) {
				$select.off('change.accGl').on('change.accGl', function () {
					var glNo = $(this).find('option:selected').attr('data-glno') || '';
					$glNoInput.val(glNo);
				});
			}
			if (typeof onDone === 'function') onDone(list);
		});
	};

	AccountsUI.populateSavingsHolders = function ($holderSelect, $accInput, onAccountResolved) {
		$.get('/api/accounts/savings-accounts', function (res) {
			var list = (res && res.data) ? res.data : [];
			var dlId = 'accountsSavingsDatalist';
			var $dl = $('#' + dlId);
			if (!$dl.length) {
				$dl = $('<datalist id="' + dlId + '"></datalist>').appendTo('body');
			}
			$dl.empty();
			if ($holderSelect && $holderSelect.length && $holderSelect.is('select')) {
				$holderSelect.empty().append('<option value="">-- Select Account Holder --</option>');
			}
			$.each(list, function (_, a) {
				$dl.append('<option value="' + AccountsUI.escapeHtml(a.accountNo) + '">' + AccountsUI.escapeHtml(a.customerName) + ' (Bal: ' + AccountsUI.formatAmount(a.balance) + ')</option>');
				if ($holderSelect && $holderSelect.length && $holderSelect.is('select')) {
					$holderSelect.append(
						'<option value="' + AccountsUI.escapeHtml(a.customerName) + '" data-accno="' + AccountsUI.escapeHtml(a.accountNo) + '">' +
						AccountsUI.escapeHtml(a.customerName) + ' (' + AccountsUI.escapeHtml(a.accountNo) + ')' +
						'</option>'
					);
				}
			});
			if ($accInput && $accInput.length) {
				$accInput.attr('list', dlId);
				$accInput.off('change.accLookup blur.accLookup').on('change.accLookup blur.accLookup', function () {
					var val = $.trim($(this).val());
					if (!val) return;
					AccountsUI.lookupAccount(val, null, onAccountResolved);
				});
			}
			if ($holderSelect && $holderSelect.length && $holderSelect.is('select')) {
				$holderSelect.off('change.holderLookup').on('change.holderLookup', function () {
					var accNo = $(this).find('option:selected').attr('data-accno');
					if (accNo) {
						if ($accInput && $accInput.length) $accInput.val(accNo);
						AccountsUI.lookupAccount(accNo, null, onAccountResolved);
					}
				});
			}
		});
	};

	AccountsUI.lookupAccount = function (accountNo, query, onSuccess, onNotFound) {
		var params = {};
		if (accountNo) params.accountNo = accountNo;
		if (query) params.query = query;
		$.ajax({
			type: 'GET',
			url: '/api/accounts/lookup-account',
			data: params,
			success: function (res) {
				if (res && res.data && typeof onSuccess === 'function') {
					onSuccess(res.data);
				}
			},
			error: function () {
				if (typeof onNotFound === 'function') onNotFound();
			}
		});
	};

	AccountsUI.numberToWords = function (num) {
		var amount = Math.floor(parseFloat(num) || 0);
		if (amount <= 0) return 'Zero Rupees Only';
		var a = ['', 'One', 'Two', 'Three', 'Four', 'Five', 'Six', 'Seven', 'Eight', 'Nine', 'Ten',
			'Eleven', 'Twelve', 'Thirteen', 'Fourteen', 'Fifteen', 'Sixteen', 'Seventeen', 'Eighteen', 'Nineteen'];
		var b = ['', '', 'Twenty', 'Thirty', 'Forty', 'Fifty', 'Sixty', 'Seventy', 'Eighty', 'Ninety'];

		function twoDigits(n) {
			if (n < 20) return a[n];
			return b[Math.floor(n / 10)] + (n % 10 ? ' ' + a[n % 10] : '');
		}
		function threeDigits(n) {
			var str = '';
			if (Math.floor(n / 100) > 0) {
				str += a[Math.floor(n / 100)] + ' Hundred';
				if (n % 100 > 0) str += ' ';
			}
			if (n % 100 > 0) str += twoDigits(n % 100);
			return str.trim();
		}

		var words = '';
		var crore = Math.floor(amount / 10000000);
		amount %= 10000000;
		var lakh = Math.floor(amount / 100000);
		amount %= 100000;
		var thousand = Math.floor(amount / 1000);
		amount %= 1000;
		var rest = amount;

		if (crore > 0) words += threeDigits(crore) + ' Crore ';
		if (lakh > 0) words += twoDigits(lakh) + ' Lakh ';
		if (thousand > 0) words += twoDigits(thousand) + ' Thousand ';
		if (rest > 0) words += threeDigits(rest);

		return words.trim() + ' Rupees Only';
	};

	window.AccountsUI = AccountsUI;
})(window, jQuery);
