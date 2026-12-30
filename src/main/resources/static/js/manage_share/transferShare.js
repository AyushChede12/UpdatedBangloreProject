(function (window, $) {
	'use strict';

	var customersCache = [];
	var foundersCache = [];
	var banksCache = [];
	var savingsCache = [];
	var bootstrapMeta = {};
	var editingId = null;

	function escapeHtml(val) {
		if (val === null || val === undefined) return '';
		return String(val)
			.replace(/&/g, '&amp;')
			.replace(/</g, '&lt;')
			.replace(/>/g, '&gt;')
			.replace(/"/g, '&quot;')
			.replace(/'/g, '&#39;');
	}

	function fmt2(num) {
		var n = parseFloat(num);
		if (isNaN(n)) n = 0;
		return n.toLocaleString('en-IN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
	}

	function notify(msg, isErr) {
		var $box = $('#shareAlertBox');
		$box.stop(true, true)
			.removeClass('alert-success alert-danger')
			.addClass(isErr ? 'alert-danger' : 'alert-success')
			.html('<strong>' + (isErr ? 'Error: ' : 'Success: ') + '</strong>' + escapeHtml(msg))
			.fadeIn(150);
		$('html, body').animate({ scrollTop: 0 }, 200);
		setTimeout(function () { $box.fadeOut(450); }, 5000);
	}

	function extractErr(xhr) {
		if (xhr && xhr.responseJSON && xhr.responseJSON.message) return xhr.responseJSON.message;
		try {
			var p = JSON.parse(xhr.responseText);
			if (p && p.message) return p.message;
		} catch (e) {}
		return 'Share transfer operation failed. Please check inputs.';
	}

	function getTransferMode() {
		return $('input[name="transferType"]:checked').val() || 'BANK_TO_CUSTOMER';
	}

	function switchModeUI() {
		var mode = getTransferMode();
		if (mode === 'CUSTOMER_TO_CUSTOMER') {
			$('#bankSourcePanel').hide();
			$('#customerSourcePanel').show();
		} else {
			$('#customerSourcePanel').hide();
			$('#bankSourcePanel').show();
		}
		recalculateTransfer();
	}

	function recalculateTransfer() {
		var qty = parseFloat($('#noOfShare').val()) || 0;
		var face = parseFloat($('#faceValue').val()) || 0;
		var transferAmt = qty * face;
		$('#transferAmount').val(transferAmt.toFixed(2));

		var prevToShares = parseFloat($('#previousShareNo').val()) || 0;
		var prevToAmt = parseFloat($('#previousBalance').val()) || 0;
		$('#newTotalShares').val(prevToShares + qty);
		$('#sharebalance').val((prevToAmt + transferAmt).toFixed(2));

		if (getTransferMode() === 'CUSTOMER_TO_CUSTOMER') {
			var sellerShares = parseFloat($('#fromPrevShares').val()) || 0;
			var rem = Math.max(0, sellerShares - qty);
			$('#fromRemainingShares').val(rem);
		}

		if (!editingId && qty > 0 && bootstrapMeta.nextStartSerial) {
			var start = parseInt(bootstrapMeta.nextStartSerial, 10) || 1;
			var end = start + Math.max(1, Math.floor(qty)) - 1;
			$('#shareSerialNo').val(start + ' - ' + end);
		}
	}

	function findCustomer(codeOrId) {
		if (!codeOrId) return null;
		var key = String(codeOrId).trim().toLowerCase();
		return customersCache.find(function (c) {
			return (c.customerId || '').toLowerCase() === key
				|| (c.customerNo || '').toLowerCase() === key
				|| String(c.id) === key;
		}) || null;
	}

	function applyDestinationCustomer(c) {
		if (!c) return;
		$('#memberName').val(c.customerName || '');
		$('#memberNoInput').val(c.customerId || c.customerNo || '');
		$('#doj').val(c.registrationDate || '');
		$('#previousShareNo').val(c.noOfShares || '0');
		$('#previousBalance').val(c.shareAmount || '0.00');
		if (c.branchName) $('#branchName').val(c.branchName);
		if (c.photo) {
			var src = c.photo.indexOf('data:') === 0 ? c.photo : ('uploads/photos/' + c.photo);
			$('#preview').attr('src', src).on('error', function () {
				$(this).attr('src', 'dist/img/avatar5.png');
			});
		} else {
			$('#preview').attr('src', 'dist/img/avatar5.png');
		}
		var sb = savingsCache.find(function (s) {
			return (s.memberCode || '').toLowerCase() === (c.customerId || '').toLowerCase()
				|| (s.memberCode || '').toLowerCase() === (c.customerNo || '').toLowerCase();
		});
		if (sb) {
			$('#sbAccountNo').val(sb.accountNo).trigger('change');
		}
		recalculateTransfer();
	}

	function applySourceCustomer(c) {
		if (!c) {
			$('#fromMemberNo').val('');
			$('#fromPrevShares').val('0');
			$('#fromPrevAmount').val('0.00');
			$('#fromRemainingShares').val('0');
			return;
		}
		$('#fromMemberNo').val(c.customerId || c.customerNo || '');
		$('#fromPrevShares').val(c.noOfShares || '0');
		$('#fromPrevAmount').val(c.shareAmount || '0.00');
		recalculateTransfer();
	}

	function applyBankOrFounderSource() {
		var val = $('#bankSourceSelect').val() || 'BANK_CAPITAL';
		var $opt = $('#bankSourceSelect option:selected');
		var kind = $opt.attr('data-kind') || 'BANK_CAPITAL';

		if (kind === 'BANK') {
			var bk = banksCache.find(function (b) { return (b.bankId || ('BNK-' + b.id)) === val || b.bankName === val; });
			if (bk) {
				$('#bankSourceName').val(bk.bankName || '');
				$('#bankSourceAvailable').val('A/C: ' + (bk.accountNo || '-') + ' | Bal: Rs. ' + fmt2(bk.openingBalance));
				$('#bankOrCash').val(bk.bankName || '');
			}
		} else if (kind === 'FOUNDER') {
			var f = foundersCache.find(function (x) { return x.founderNo === val; });
			if (f) {
				$('#bankSourceName').val(f.fullName + ' (' + (f.type || 'Promoter') + ')');
				$('#bankSourceAvailable').val((f.noOfShare || '0') + ' Shares (Rs. ' + fmt2(f.shareAmount) + ')');
			}
		} else {
			var cap = bootstrapMeta.companyCapital || {};
			$('#bankSourceName').val(cap.companyName || 'Bank Authorized Share Capital');
			var auth = parseFloat(cap.authorizedCapital || 0);
			var paid = parseFloat(cap.paidUpCapital || 0);
			if (auth > 0) {
				$('#bankSourceAvailable').val('Avail Capital: Rs. ' + fmt2(Math.max(0, auth - paid)));
			} else {
				$('#bankSourceAvailable').val('Paid-Up: Rs. ' + fmt2(paid));
			}
		}
	}

	function resetForm() {
		editingId = null;
		$('#btnSave').text('SAVE TRANSFER');
		$('#btnCancelEdit').hide();
		$('#clientNo, #fromCustomerSelect').val('').trigger('change');
		$('#memberName, #memberNoInput, #doj, #fromMemberNo, #noOfShare, #sbAccountNo, #remarks').val('');
		$('#previousShareNo, #fromPrevShares, #fromRemainingShares, #newTotalShares').val('0');
		$('#previousBalance, #fromPrevAmount, #transferAmount, #sharebalance').val('0.00');
		$('#sbBalanceHint').text('');
		$('#preview').attr('src', 'dist/img/avatar5.png');
		$('#shareDetailsSection').show();
		$('#paymentDetailsSection').hide();
		$('#step1').removeClass('completed').addClass('active');
		$('#step2').removeClass('active').addClass('inactive');
		loadBootstrap();
	}

	function loadBootstrap(callback) {
		$.get('/api/shares/bootstrap', function (res) {
			var d = (res && res.data) ? res.data : {};
			bootstrapMeta = d;
			customersCache = d.customers || [];
			foundersCache = d.founders || [];
			banksCache = d.banks || [];
			savingsCache = d.savingsAccounts || [];

			// Branches
			var $br = $('#branchName');
			var $fBr = $('#filterBranch');
			var curBr = $br.val();
			$br.empty().append('<option value="">-- Select Branch --</option>');
			$fBr.empty().append('<option value="ALL">All Branches</option>');
			$.each(d.branches || [], function (_, b) {
				$br.append('<option value="' + escapeHtml(b.branchName) + '">' + escapeHtml(b.branchName) + '</option>');
				$fBr.append('<option value="' + escapeHtml(b.branchName) + '">' + escapeHtml(b.branchName) + '</option>');
			});
			if (curBr) $br.val(curBr);

			// Customers (Destination & Source Seller)
			var $to = $('#clientNo');
			var $from = $('#fromCustomerSelect');
			var curTo = $to.val();
			var curFrom = $from.val();
			$to.empty().append('<option value="">-- Select Destination Customer --</option>');
			$from.empty().append('<option value="">-- Select Seller Customer --</option>');
			$.each(customersCache, function (_, c) {
				var label = c.customerId + ' - ' + c.customerName + ' (Shares: ' + c.noOfShares + ')';
				$to.append('<option value="' + escapeHtml(c.customerId) + '">' + escapeHtml(label) + '</option>');
				$from.append('<option value="' + escapeHtml(c.customerId) + '">' + escapeHtml(label) + '</option>');
			});
			if (curTo) $to.val(curTo);
			if (curFrom) $from.val(curFrom);

			// Bank Master + Bank Authorized Capital + Promoter Sources
			var $src = $('#bankSourceSelect');
			var curSrc = $src.val();
			$src.empty();
			$.each(banksCache, function (_, bk) {
				var bkCode = bk.bankId || ('BNK-' + bk.id);
				$src.append('<option value="' + escapeHtml(bkCode) + '" data-kind="BANK">' +
					escapeHtml(bk.bankName + ' - A/C: ' + (bk.accountNo || '-') + ' (Bal: Rs. ' + fmt2(bk.openingBalance) + ')') +
					'</option>');
			});
			$src.append('<option value="BANK_CAPITAL" data-kind="BANK_CAPITAL">' + escapeHtml((d.companyCapital && d.companyCapital.companyName) || 'Bank Authorized Share Capital') + ' (Primary Capital Pool)</option>');
			$.each(foundersCache, function (_, f) {
				$src.append('<option value="' + escapeHtml(f.founderNo) + '" data-kind="FOUNDER">' + escapeHtml(f.founderNo + ' - ' + f.fullName + ' [' + f.noOfShare + ' Shares]') + '</option>');
			});
			if (curSrc && $src.find('option[value="' + curSrc + '"]').length) {
				$src.val(curSrc);
			} else if (banksCache.length && !editingId) {
				$src.prop('selectedIndex', 0);
			}
			applyBankOrFounderSource();

			// Settlement Banks
			var $bank = $('#bankOrCash');
			var curBank = $bank.val();
			$bank.empty().append('<option value="Cash">Cash Counter</option>');
			$.each(d.banks || [], function (_, bk) {
				$bank.append('<option value="' + escapeHtml(bk.bankName) + '">' + escapeHtml(bk.bankName + (bk.accountNo ? ' (' + bk.accountNo + ')' : '')) + '</option>');
			});
			if (curBank) $bank.val(curBank);

			// SB Account Datalist
			var $dl = $('#sbAccountDatalist');
			if (!$dl.length) $dl = $('<datalist id="sbAccountDatalist"></datalist>').appendTo('body');
			$dl.empty();
			$.each(savingsCache, function (_, s) {
				$dl.append('<option value="' + escapeHtml(s.accountNo) + '">' + escapeHtml(s.customerName + ' (Bal: Rs. ' + fmt2(s.balance) + ')') + '</option>');
			});
			$('#sbAccountNo').attr('list', 'sbAccountDatalist');

			if (!editingId) {
				$('#faceValue').val(d.defaultFaceValue || '10.00');
				$('#voucherNo').val(d.nextVoucherNo || '');
				$('#certificateNoTo').val(d.nextCertificateNo || '');
				if (!$('#transferDate').val()) $('#transferDate').val(d.today || '');
				recalculateTransfer();
			}

			var cap = d.companyCapital || {};
			$('#capitalStatusBadge').text((cap.companyName || 'Society Bank') + ' | Paid-Up Capital: Rs. ' + fmt2(cap.paidUpCapital || 0));

			if (typeof callback === 'function') callback();
		});
	}

	function loadTransfersTable() {
		var params = {};
		var tType = $('#filterTransferType').val();
		var br = $('#filterBranch').val();
		var fDt = $('#filterFromDate').val();
		var tDt = $('#filterToDate').val();
		var srch = $.trim($('#filterSearch').val() || '');
		if (tType && tType !== 'ALL') params.transferType = tType;
		if (br && br !== 'ALL') params.branchName = br;
		if (fDt) params.fromDate = fDt;
		if (tDt) params.toDate = tDt;
		if (srch) params.search = srch;

		$.get('/api/shares/transfers', params, function (res) {
			var list = (res && res.data) ? res.data : [];
			var $tbody = $('#shareTableBody');
			$tbody.empty();

			var b2c = 0, c2c = 0, totShares = 0, totAmt = 0;
			$.each(list, function (_, r) {
				if (r.transferType === 'CUSTOMER_TO_CUSTOMER') c2c++;
				else b2c++;
				totShares += parseFloat(r.noOfShare || 0);
				totAmt += parseFloat(r.transferAmount || 0);
			});
			$('#sumTransfers').text(list.length);
			$('#sumBankToCust').text(b2c);
			$('#sumCustToCust').text(c2c);
			$('#sumTotalSharesAmt').text(totShares + ' (Rs. ' + fmt2(totAmt) + ')');

			if (!list.length) {
				$tbody.append('<tr><td colspan="11" class="text-center text-muted">No share transfers recorded yet.</td></tr>');
				return;
			}
			$.each(list, function (idx, r) {
				var isC2C = r.transferType === 'CUSTOMER_TO_CUSTOMER';
				var badge = isC2C ? '<span class="label label-warning">Customer &rarr; Customer</span>'
					: '<span class="label label-info">Bank &rarr; Customer</span>';
				$tbody.append(
					'<tr>' +
					'<td>' + (idx + 1) + '</td>' +
					'<td><strong>' + escapeHtml(r.voucherNo || ('#' + r.id)) + '</strong><br><small>' + escapeHtml(r.transferDate) + '</small></td>' +
					'<td>' + badge + '</td>' +
					'<td>' + escapeHtml(r.memberNameFrom || '-') + '<br><small class="text-muted">' + escapeHtml(r.memberNoFrom || '') + '</small></td>' +
					'<td>' + escapeHtml(r.memberNameTo || '-') + '<br><small class="text-muted">' + escapeHtml(r.memberNoTo || '') + '</small></td>' +
					'<td>' + escapeHtml(r.branchName || '-') + '</td>' +
					'<td><strong>' + escapeHtml(r.noOfShare) + '</strong><br><small>@ ' + fmt2(r.faceValue || 10) + '</small></td>' +
					'<td class="text-success"><strong>' + fmt2(r.transferAmount) + '</strong></td>' +
					'<td>' + escapeHtml(r.shareSerialNo || '-') + '<br><small>' + escapeHtml(r.certificateNoTo || '') + '</small></td>' +
					'<td>' + escapeHtml(r.paymode || '-') + (r.bankOrCash ? '<br><small>' + escapeHtml(r.bankOrCash) + '</small>' : '') + '</td>' +
					'<td>' +
					'<button type="button" class="btn btn-xs btn-primary btn-edit-share" data-id="' + r.id + '"><i class="fa fa-edit"></i> Edit</button> ' +
					'<button type="button" class="btn btn-xs btn-danger btn-del-share" data-id="' + r.id + '"><i class="fa fa-trash"></i> Reverse/Delete</button>' +
					'</td>' +
					'</tr>'
				);
			});
		});
	}

	function saveTransfer() {
		var mode = getTransferMode();
		var toCode = $.trim($('#memberNoInput').val() || $('#clientNo').val() || '');
		var qty = parseFloat($('#noOfShare').val()) || 0;
		var face = parseFloat($('#faceValue').val()) || 0;

		if (!toCode) {
			notify('Please select a Destination Customer.', true);
			return;
		}
		if (mode === 'CUSTOMER_TO_CUSTOMER' && !$.trim($('#fromMemberNo').val() || '')) {
			notify('Please select a Source (Seller) Customer for Customer-to-Customer transfer.', true);
			return;
		}
		if (qty <= 0 || face <= 0) {
			notify('No. of Shares and Face Value must be greater than zero.', true);
			return;
		}
		if (!$('#transferDate').val()) {
			notify('Please select a Transfer Date.', true);
			return;
		}

		var srcVal = $('#bankSourceSelect').val() || 'BANK_CAPITAL';
		var srcKind = $('#bankSourceSelect option:selected').attr('data-kind') || 'BANK_CAPITAL';
		var payload = {
			voucherNo: $.trim($('#voucherNo').val() || ''),
			transferType: mode,
			sourceType: mode === 'CUSTOMER_TO_CUSTOMER' ? 'CUSTOMER' : srcKind,
			memberNoFrom: mode === 'CUSTOMER_TO_CUSTOMER' ? $.trim($('#fromMemberNo').val()) : srcVal,
			memberNameFrom: mode === 'BANK_TO_CUSTOMER' ? $.trim($('#bankSourceName').val()) : '',
			memberNoTo: toCode,
			branchName: $('#branchName').val() || '',
			membershipDate: $('#doj').val() || '',
			faceValue: String(face.toFixed(2)),
			noOfShare: String(qty),
			shareSerialNo: $.trim($('#shareSerialNo').val() || ''),
			certificateNoTo: $.trim($('#certificateNoTo').val() || ''),
			transferDate: $('#transferDate').val() || '',
			paymode: $('#paymode').val() || 'Cash',
			bankOrCash: $('#bankOrCash').val() || 'Cash',
			sbAccountNo: $.trim($('#sbAccountNo').val() || ''),
			remarks: $.trim($('#remarks').val() || '')
		};

		var url = editingId ? ('/api/shares/transfers/update/' + editingId) : '/api/shares/transfers/save';
		$('#btnSave').prop('disabled', true);
		$.ajax({
			type: 'POST',
			url: url,
			contentType: 'application/json',
			data: JSON.stringify(payload),
			success: function (res) {
				$('#btnSave').prop('disabled', false);
				notify((res && res.message) || 'Share transfer saved.', false);
				resetForm();
				loadTransfersTable();
			},
			error: function (xhr) {
				$('#btnSave').prop('disabled', false);
				notify(extractErr(xhr), true);
			}
		});
	}

	$(document).ready(function () {
		loadBootstrap();
		loadTransfersTable();

		$('input[name="transferType"]').on('change', switchModeUI);
		$('#bankSourceSelect').on('change', applyBankOrFounderSource);

		$('#clientNo').on('change', function () {
			var c = findCustomer($(this).val());
			applyDestinationCustomer(c);
		});
		$('#memberNoInput').on('change blur', function () {
			var c = findCustomer($(this).val());
			if (c) {
				$('#clientNo').val(c.customerId);
				applyDestinationCustomer(c);
			}
		});

		$('#fromCustomerSelect').on('change', function () {
			applySourceCustomer(findCustomer($(this).val()));
		});
		$('#fromMemberNo').on('change blur', function () {
			var c = findCustomer($(this).val());
			if (c) {
				$('#fromCustomerSelect').val(c.customerId);
				applySourceCustomer(c);
			}
		});

		$('.share-calc').on('input change', recalculateTransfer);

		$('#sbAccountNo').on('change blur input', function () {
			var q = $.trim($(this).val() || '').toLowerCase();
			var sb = savingsCache.find(function (s) { return (s.accountNo || '').toLowerCase() === q; });
			if (sb) {
				$('#sbBalanceHint').text('Available SB Balance: Rs. ' + fmt2(sb.balance));
			} else {
				$('#sbBalanceHint').text('');
			}
		});

		$('#btnNextStep').on('click', function () {
			if (!$.trim($('#memberNoInput').val() || $('#clientNo').val() || '')) {
				notify('Please select Destination Customer before proceeding.', true);
				return;
			}
			if ((parseFloat($('#noOfShare').val()) || 0) <= 0) {
				notify('Please enter a valid No. of Shares.', true);
				return;
			}
			$('#shareDetailsSection').hide();
			$('#paymentDetailsSection').show();
			$('#step1').removeClass('active').addClass('completed');
			$('#step2').removeClass('inactive').addClass('active');
		});

		$('#btnPrevStep').on('click', function () {
			$('#paymentDetailsSection').hide();
			$('#shareDetailsSection').show();
			$('#step2').removeClass('active').addClass('inactive');
			$('#step1').removeClass('completed').addClass('active');
		});

		$('#btnSave').on('click', saveTransfer);
		$('#btnResetTransfer, #btnCancelEdit').on('click', resetForm);
		$('#btnFilterTransfers').on('click', loadTransfersTable);
		$('#btnClearFilters').on('click', function () {
			$('#filterTransferType').val('ALL');
			$('#filterBranch').val('ALL');
			$('#filterFromDate, #filterToDate, #filterSearch').val('');
			loadTransfersTable();
		});

		$('#shareTableBody').on('click', '.btn-edit-share', function () {
			var id = $(this).data('id');
			$.get('/api/shares/transfers/' + id, function (res) {
				var r = res && res.data;
				if (!r) return;
				editingId = r.id;
				$('input[name="transferType"][value="' + (r.transferType || 'BANK_TO_CUSTOMER') + '"]').prop('checked', true);
				switchModeUI();

				if (r.transferType === 'CUSTOMER_TO_CUSTOMER') {
					$('#fromCustomerSelect').val(r.memberNoFrom || '');
					applySourceCustomer(findCustomer(r.memberNoFrom));
				} else {
					$('#bankSourceSelect').val((r.sourceType === 'FOUNDER' || r.sourceType === 'BANK') ? r.memberNoFrom : 'BANK_CAPITAL');
					applyBankOrFounderSource();
				}

				$('#branchName').val(r.branchName || '');
				$('#clientNo').val(r.memberNoTo || '');
				applyDestinationCustomer(findCustomer(r.memberNoTo));
				$('#voucherNo').val(r.voucherNo || '');
				$('#faceValue').val(r.faceValue || '10.00');
				$('#noOfShare').val(r.noOfShare || '');
				$('#shareSerialNo').val(r.shareSerialNo || '');
				$('#certificateNoTo').val(r.certificateNoTo || '');
				$('#transferDate').val(r.transferDate || '');
				$('#paymode').val(r.paymode || 'Cash');
				$('#bankOrCash').val(r.bankOrCash || 'Cash');
				$('#sbAccountNo').val(r.sbAccountNo || '').trigger('change');
				$('#remarks').val(r.remarks || '');
				recalculateTransfer();

				$('#btnSave').text('UPDATE TRANSFER');
				$('#btnCancelEdit').show();
				$('#btnPrevStep').trigger('click');
				$('html, body').animate({ scrollTop: 0 }, 200);
			});
		});

		$('#shareTableBody').on('click', '.btn-del-share', function () {
			var id = $(this).data('id');
			if (!id || !confirm('Reverse and delete this share transfer? Member shares, capital/SB/bank balances, and synced ledger entries will be restored.')) {
				return;
			}
			$.ajax({
				type: 'POST',
				url: '/api/shares/transfers/delete/' + id,
				success: function (res) {
					notify((res && res.message) || 'Share transfer reversed and deleted.', false);
					if (editingId === id) resetForm();
					else loadBootstrap();
					loadTransfersTable();
				},
				error: function (xhr) {
					notify(extractErr(xhr), true);
				}
			});
		});
	});
})(window, jQuery);
