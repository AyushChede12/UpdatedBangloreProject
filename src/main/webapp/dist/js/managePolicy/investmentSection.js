
$(function () {

    'use strict';

    // ==========================================
    // PLAN CONFIGURATION
    // ==========================================

    var PLANS = {

        dd: {
            api: 'dd',
            url: '/api/policies/saveDD',
            section: 'ddSection',
            body: 'ddTableBody',
            statusId: 'ddddactiveInactive',

            fields: {
                planName: ['planName', 'ddddplanName'],
                minimumAmount: ['minimumAmount', 'ddminimumAmount'],
                interestRate: ['interestRate', 'ddddinterestRate'],
                termMode: ['termMode', 'ddddtermType'],
                term: ['term', 'ddddterm'],
                commNew: ['commNew', 'ddddcomN'],
                commRenew: ['commRenew', 'ddddcomR'],
                compoundInterval: ['compoundInterval', 'ddddcompoundIntrval'],
                totalDeposit: ['totalDeposit', 'ddddtotalDeposit'],
                maturityAmount: ['maturityAmount', 'ddddmaturityAmount'],
                flexi: ['flexi', 'ddddanyAmountPlanIsFlexi'],
                grace: ['grace', 'ddddgrace'],
                latefine: ['latefine', 'ddddlatefine']
            },

            columns: [
                'planName',
                'term',
                'interestRate',
                'termMode',
                'commNew',
                'commRenew',
                'minimumAmount',
                'totalDeposit',
                'maturityAmount',
                'flexi',
                'grace',
                'latefine',
                'status'
            ]
        },

        rd: {
            api: 'rd',
            url: '/api/policies/saveRD',
            section: 'rdSection',
            body: 'rdTableBody',
            statusId: 'rdddactiveInactive',

            fields: {
                planName: ['planName', 'rdddplanName'],
                minimumAmount: ['minimumAmount', 'eDMinimumAmount'],
                interestRate: ['interestRate', 'rdddinterestRate'],
                termMode: ['termMode', 'rdrDTermType'],
                term: ['term', 'rdddterm'],
                commNew: ['commNew', 'rdddcomN'],
                commRenew: ['commRenew', 'rdddcomR'],
                compoundInterval: ['compoundInterval', 'rdrDCompoundIntrval'],
                totalDeposit: ['totalDeposit', 'rdddtotalDeposit'],
                maturityAmount: ['maturityAmount', 'rdddmaturityAmount'],
                flexi: ['flexi', 'rdddanyAmountPlanIsFlexi'],
                grace: ['grace', 'rdddgrace'],
                latefine: ['latefine', 'rdddlatefine']
            },

            columns: [
                'planName',
                'term',
                'interestRate',
                'termMode',
                'commNew',
                'commRenew',
                'minimumAmount',
                'totalDeposit',
                'maturityAmount',
                'flexi',
                'grace',
                'latefine',
                'status'
            ]
        },

        fd: {
            api: 'fd',
            url: '/api/policies/saveFD',
            section: 'fdSection',
            body: 'fdTableBody',
            statusId: 'fdddactiveInactive',

            fields: {
                planName: ['planName', 'fdddplanName'],
                minimumAmount: ['minimumAmount', 'fdminimumAmount'],
                interestRate: ['interestRate', 'fdddinterestRate'],
                termMode: ['termMode', 'fdrDTermType'],
                term: ['term', 'fdddterm'],
                interestType: ['interestType', 'fdfDInterestType'],
                compoundInterval: ['compoundInterval', 'fdfDCompoundIntrval'],
                totalDeposit: ['totalDeposit', 'fdddtotalDeposit'],
                maturityAmount: ['maturityAmount', 'fdddmaturityAmount'],
                commNew: ['commNew', 'fdddcomN']
            },

            columns: [
                'planName',
                'term',
                'interestRate',
                'termMode',
                'interestType',
                'compoundInterval',
                'commNew',
                'minimumAmount',
                'totalDeposit',
                'maturityAmount',
                'status'
            ]
        },

        misd: {
            api: 'misd',
            url: '/api/policies/saveMISD',
            section: 'misdSection',
            body: 'misdTableBody',
            statusId: 'misdmISStatus',

            fields: {
                planName: ['planName', 'misdddplanName'],
                minimumAmount: ['minimumAmount', 'misdminimumAmount'],
                interestRate: ['interestRate', 'misdmISInterestRate'],
                termMode: ['termMode', 'misdrDTermType'],
                term: ['term', 'misdddterm'],
                compoundInterval: ['compoundInterval', 'misdmISIterval'],
                interest: ['interest', 'misdmISInterest'],
                totalDeposit: ['totalDeposit', 'misdddtotalDeposit'],
                maturityAmount: ['maturityAmount', 'misdddmaturityAmount'],
                commNew: ['commNew', 'misdmISComN']
            },

            columns: [
                'planName',
                'term',
                'interestRate',
                'compoundInterval',
                'interest',
                'minimumAmount',
                'totalDeposit',
                'maturityAmount',
                'commNew',
                'status'
            ]
        }
    };


    // ==========================================
    // TABLE HEADINGS
    // ==========================================

    var HEADINGS = {
        planName: 'PLAN NAME',
        term: 'TERM',
        interestRate: 'ROI',
        termMode: 'MODE',
        commNew: 'COMM(N)',
        commRenew: 'COMM(R)',
        minimumAmount: 'MIN AMOUNT',
        totalDeposit: 'TOTAL DEPOSIT',
        maturityAmount: 'MATURITY AMOUNT',
        flexi: 'IS FLEXI',
        grace: 'GRACE DAYS',
        latefine: 'LATE FINE',
        interestType: 'INTEREST TYPE',
        compoundInterval: 'INTERVAL',
        interest: 'INTEREST',
        status: 'STATUS'
    };


    // ==========================================
    // COMPOUNDING FREQUENCY
    // ==========================================

    var PER_YEAR = {
        daily: 365,
        monthly: 12,
        quaterly: 4,
        quarterly: 4,
        'half-yearly': 2,
        yearly: 1
    };

    var MONTHS = {
        monthly: 1,
        quaterly: 3,
        quarterly: 3,
        'half-yearly': 6,
        yearly: 12
    };


    function normalize(value) {
        return $.trim(String(value || '')).toLowerCase();
    }


    // ==========================================
    // COMMON FIELD FUNCTIONS
    // ==========================================

    function getInput(p, key) {

        if (!p.fields[key]) {
            return $();
        }

        return $('#' + p.fields[key][1]);
    }


    function getValue(p, key) {
        return $.trim(getInput(p, key).val() || '');
    }


    function getNumber(p, key) {

        var value = parseFloat(getValue(p, key));

        return isNaN(value) ? 0 : value;
    }


    function setValue(p, key, value) {

        var $input = getInput(p, key);

        if (!$input.length) {
            return;
        }

        if (
            value === '' ||
            value === null ||
            value === undefined ||
            !isFinite(Number(value))
        ) {
            $input.val('');
        } else {
            $input.val(Number(value).toFixed(2));
        }
    }


    function getFrequency(p) {

        var interval = normalize(getValue(p, 'compoundInterval'));

        return PER_YEAR[interval] || 12;
    }


    // ==========================================
    // MATURITY CALCULATIONS
    // ==========================================

    function calculate(p) {

        var amount = getNumber(p, 'minimumAmount');
        var term = Math.floor(getNumber(p, 'term'));
        var annualRate = getNumber(p, 'interestRate') / 100;

        var total = '';
        var maturity = '';
        var interest = '';

        if (
            amount <= 0 ||
            term <= 0 ||
            term > 36500
        ) {
            setValue(p, 'totalDeposit', '');
            setValue(p, 'maturityAmount', '');

            if (p.api === 'misd') {
                setValue(p, 'interest', '');
            }

            return;
        }


        // DAILY DEPOSIT

        if (p.api === 'dd') {

            var days = term;
            var ddFrequency = getFrequency(p);

            total = amount * days;
            maturity = 0;

            for (var d = 1; d <= days; d++) {

                var remainingDays = days - d + 1;
                var remainingYears = remainingDays / 365;

                maturity += amount * Math.pow(
                    1 + annualRate / ddFrequency,
                    ddFrequency * remainingYears
                );
            }
        }


        // RECURRING DEPOSIT

        else if (p.api === 'rd') {

            var months = term;
            var rdFrequency = getFrequency(p);

            total = amount * months;
            maturity = 0;

            for (var m = 1; m <= months; m++) {

                var remainingMonths = months - m + 1;
                var remainingYears = remainingMonths / 12;

                maturity += amount * Math.pow(
                    1 + annualRate / rdFrequency,
                    rdFrequency * remainingYears
                );
            }
        }


        // FIXED DEPOSIT

        else if (p.api === 'fd') {

            var years = term;
            var principal = amount;
            var fdFrequency = getFrequency(p);

            total = principal;

            var interestType = normalize(getValue(p, 'interestType'));

            if (interestType === 'simple') {

                var simpleInterest = principal * annualRate * years;

                maturity = principal + simpleInterest;

            } else if (interestType === 'compound') {

                maturity = principal * Math.pow(
                    1 + annualRate / fdFrequency,
                    fdFrequency * years
                );

            } else {
                maturity = '';
            }
        }


        // MIS DEPOSIT

        else if (p.api === 'misd') {

            var misRate = getNumber(p, 'interestRate');
            var termMonths = term;

            total = amount * termMonths;

            interest = total * (misRate / 100) * (termMonths / 12);

            maturity = total + interest;
        }


        setValue(p, 'totalDeposit', total);
        setValue(p, 'maturityAmount', maturity);

        if (p.api === 'misd') {
            setValue(p, 'interest', interest);
        }
    }


    // ==========================================
    // BUILD JSON DATA
    // ==========================================

    function buildData(p) {

        var data = {};
        var missingFields = [];

        $.each(p.fields, function (key, pair) {

            var inputId = pair[1];
            var $input = $('#' + inputId);

            if (!$input.length) {
                missingFields.push(key + ' -> #' + inputId);
                return;
            }

            var value = $.trim($input.val() || '');

            if (key === 'flexi') {

                if ($input.is('select')) {
                    data[pair[0]] = normalize(value) === 'yes';
                } else {
                    data[pair[0]] = $input.is(':checked');
                }

                return;
            }

            if (key === 'term' || key === 'grace') {

                data[pair[0]] = value === ''
                    ? null
                    : parseInt(value, 10);

                return;
            }

            if ([
                'minimumAmount',
                'interestRate',
                'commNew',
                'commRenew',
                'latefine',
                'totalDeposit',
                'maturityAmount',
                'interest'
            ].indexOf(key) !== -1) {

                data[pair[0]] = value === ''
                    ? null
                    : parseFloat(value);

                return;
            }

            data[pair[0]] = value === '' ? null : value;

        });

        data.status = $('#' + p.statusId).is(':checked')
            ? 'Active'
            : 'Inactive';

        if (missingFields.length > 0) {
            console.error('MISSING HTML INPUT IDs:', missingFields);
        }

        console.log('FINAL JSON PAYLOAD:', data);

        return data;
    }


    // ==========================================
    // VALIDATE FORM
    // ==========================================

    function validateForm(p) {

        var requiredFields = [
            'planName',
            'minimumAmount',
            'interestRate',
            'termMode',
            'term'
        ];

        if (p.api === 'fd') {
            requiredFields.push('interestType');
        }

        if (p.api === 'misd') {
            requiredFields.push('compoundInterval');
        }

        for (var i = 0; i < requiredFields.length; i++) {

            var key = requiredFields[i];
            var $input = getInput(p, key);

            if (!$input.length || $.trim($input.val() || '') === '') {

                alert('Please fill ' + key + '.');

                if ($input.length) {
                    $input.focus();
                }

                return false;
            }
        }

        if (
            getNumber(p, 'minimumAmount') <= 0 ||
            getNumber(p, 'term') <= 0
        ) {
            alert('Amount and term must be greater than zero.');
            return false;
        }

        if (
            getValue(p, 'totalDeposit') === '' ||
            getValue(p, 'maturityAmount') === ''
        ) {
            alert('Total Deposit or Maturity Amount is not calculated. Check the input fields and calculation settings.');
            return false;
        }

        return true;
    }


    // ==========================================
    // RENDER TABLE HEADER
    // ==========================================

    function renderTableHeader(p) {

        var $body = $('#' + p.body);
        var $table = $body.closest('table');

        if (!$table.length) {
            console.error('Table not found for:', p.api);
            return;
        }

        var $thead = $table.children('thead');

        if (!$thead.length) {
            $thead = $('<thead>').prependTo($table);
        }

        var $tr = $('<tr>');

        $.each(p.columns, function (index, key) {

            var heading = HEADINGS[key] || key.toUpperCase();

            $tr.append(
                $('<th>').text(heading)
            );
        });

        $tr.append(
            $('<th>').text('ACTION')
        );

        $thead.empty().append($tr);
    }


    // ==========================================
    // FORM RESET
    // ==========================================

    function resetForm(p) {

        if (p.$form.length && p.$form[0]) {
            p.$form[0].reset();
        }

        p.$form.find('.has-error').removeClass('has-error');

        p.editId = null;

        p.$submit.text('Save');

        p.$cancel.hide();

        if (p.api === 'misd') {
            $('#misdmISROI').val(
                $('#misdmISInterestRate').val()
            );
        }

        calculate(p);
    }


    // ==========================================
    // EDIT MODE
    // ==========================================

    function editRow(p, row) {

        $.each(p.fields, function (key, pair) {

            var value = row[pair[0]];
            var $input = $('#' + pair[1]);

            if (!$input.length) {
                return;
            }

            if (key === 'flexi') {

                var isFlexi =
                    value === true ||
                    value === 1 ||
                    normalize(value) === 'true' ||
                    normalize(value) === '1' ||
                    normalize(value) === 'yes';

                if ($input.is('select')) {
                    $input.val(isFlexi ? 'YES' : 'NO');
                } else {
                    $input.prop('checked', isFlexi);
                }

            } else {

                $input.val(value == null ? '' : value);
            }
        });

        $('#' + p.statusId).prop(
            'checked',
            normalize(row.status) !== 'inactive'
        );

        if (p.api === 'misd') {
            $('#misdmISROI').val(
                $('#misdmISInterestRate').val()
            );
        }

        p.editId = row.id;

        p.$submit.text('Update');

        p.$cancel.show();

        calculate(p);

        if (p.$form[0]) {
            p.$form[0].scrollIntoView({
                behavior: 'smooth',
                block: 'start'
            });
        }
    }


    // ==========================================
    // DELETE PLAN
    // ==========================================

    function deleteRow(p, row) {

        if (!confirm('Are you sure you want to delete this plan?')) {
            return;
        }

        $.ajax({
            url: p.url + '/' + row.id,
            type: 'DELETE'
        })

        .done(function () {

            if (p.editId === row.id) {
                resetForm(p);
            }

            loadRows(p);

            alert('Plan deleted successfully.');
        })

        .fail(function (xhr) {

            console.error('Delete error:', xhr.responseText);

            alert('Delete failed. HTTP ' + xhr.status);
        });
    }


    // ==========================================
    // LOAD TABLE DATA
    // ==========================================

    function loadRows(p) {

        var $body = $('#' + p.body);

        $.ajax({
            url: p.url,
            type: 'GET',
            dataType: 'json'
        })

        .done(function (list) {

            $body.empty();

            if (!Array.isArray(list) || list.length === 0) {

                $body.append(
                    $('<tr>').append(
                        $('<td>')
                            .attr('colspan', p.columns.length + 1)
                            .text('No plans available')
                    )
                );

                return;
            }

            $.each(list, function (index, row) {

                var $tr = $('<tr>');

                $.each(p.columns, function (i, key) {

                    var value = row[key];

                    if (key === 'flexi') {
                        value = value ? 'Yes' : 'No';
                    }

                    if (
                        key === 'totalDeposit' ||
                        key === 'maturityAmount' ||
                        key === 'interest'
                    ) {
                        value = value == null
                            ? ''
                            : Number(value).toFixed(2);
                    }

                    $tr.append(
                        $('<td>').text(value == null ? '' : value)
                    );
                });


                // ======================================
                // PREMIUM EDIT ICON BUTTON
                // ======================================

                var $edit = $('<button>', {
                    type: 'button',
                    class: 'action-icon-btn edit-icon-btn',
                    title: 'Edit Plan',
                    'aria-label': 'Edit Plan'
                }).append(
                    $('<i>', {
						class: 'fa fa-pencil'
                    })
                ).on('click', function () {

                    editRow(p, row);
                });


                // ======================================
                // PREMIUM DELETE ICON BUTTON
                // ======================================

                var $delete = $('<button>', {
                    type: 'button',
                    class: 'action-icon-btn delete-icon-btn',
                    title: 'Delete Plan',
                    'aria-label': 'Delete Plan'
                }).append(
                    $('<i>', {
                        class: 'fa fa-trash'
                    })
                ).on('click', function () {

                    deleteRow(p, row);
                });


                // ======================================
                // HORIZONTAL ACTION CELL
                // ======================================

                var $action = $('<td>', {
                    class: 'action-cell'
                }).css({
                    'white-space': 'nowrap',
                    'text-align': 'center',
                    'vertical-align': 'middle'
                });

                var $buttonGroup = $('<div>').css({
                    'display': 'flex',
                    'flex-direction': 'row',
                    'align-items': 'center',
                    'justify-content': 'center',
                    'gap': '8px',
                    'white-space': 'nowrap'
                });

                $buttonGroup.append($edit, $delete);

                $action.append($buttonGroup);

                $tr.append($action);

                $body.append($tr);
            });
        })

        .fail(function (xhr) {

            console.error('Load error:', xhr.responseText);

            $body.empty().append(
                $('<tr>').append(
                    $('<td>')
                        .attr('colspan', p.columns.length + 1)
                        .text('Unable to load plans. HTTP ' + xhr.status)
                )
            );
        });
    }


    // ==========================================
    // INITIALIZE ALL FOUR PLANS
    // ==========================================

    $.each(PLANS, function (key, p) {

        p.$form = $('#' + p.section).find('form').first();

        if (!p.$form.length) {

            console.error('Form not found:', p.section);

            return;
        }

        p.editId = null;

        p.$submit = p.$form.find('button[type="submit"]').first();

        p.$cancel = $('<button>', {
            type: 'button',
            class: 'btn btn-default',
            text: 'Cancel'
        }).css({
            'margin-left': '6px',
            'display': 'none'
        });

        p.$submit.after(p.$cancel);


        renderTableHeader(p);


        // CALCULATE WHEN INPUT CHANGES

        p.$form.on('input change', function () {
            calculate(p);
        });


        // SYNCHRONIZE MISD ROI INPUTS

        if (p.api === 'misd') {

            $('#misdmISInterestRate').on('input change', function () {

                $('#misdmISROI').val($(this).val());

                calculate(p);
            });

            $('#misdmISROI').on('input change', function () {

                $('#misdmISInterestRate').val($(this).val());

                calculate(p);
            });
        }


        // CANCEL EDIT

        p.$cancel.on('click', function () {
            resetForm(p);
        });


        // SAVE / UPDATE

        p.$form.on('submit', function (e) {

            e.preventDefault();

            calculate(p);

            if (!validateForm(p)) {
                return;
            }

            var data = buildData(p);

            console.log(
                'Sending ' + p.api + ' data:',
                JSON.stringify(data, null, 2)
            );

            var editing =
                p.editId !== null &&
                p.editId !== undefined;

            var requestUrl = editing
                ? p.url + '/' + p.editId
                : p.url;

            var $buttons = p.$form.find('button');

            $buttons.prop('disabled', true);

            $.ajax({

                url: requestUrl,

                type: editing ? 'PUT' : 'POST',

                contentType: 'application/json',

                dataType: 'json',

                data: JSON.stringify(data)
            })

            .done(function (response) {

                console.log('Backend response:', response);

                resetForm(p);

                loadRows(p);

                alert(
                    editing
                        ? 'Plan updated successfully.'
                        : 'Plan saved successfully.'
                );
            })

            .fail(function (xhr) {

                console.error(
                    'Save/update error:',
                    xhr.responseText
                );

                alert(
                    'Request failed. HTTP ' +
                    xhr.status +
                    '. Check browser console and server console.'
                );
            })

            .always(function () {

                $buttons.prop('disabled', false);
            });
        });


        // INITIAL LOAD

        calculate(p);

        loadRows(p);
    });


    console.log(
        'DD, RD, FD and MISD policy JavaScript initialized.'
    );

});
	