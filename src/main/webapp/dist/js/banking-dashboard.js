(function () {
  'use strict';

  var BASE_STATE = {
    year: '2024',
    month: 'Jan',
    region: 'All',
    status: 'All',
    category: 'All'
  };

  var state = {
    year: BASE_STATE.year,
    month: BASE_STATE.month,
    region: BASE_STATE.region,
    status: BASE_STATE.status,
    category: BASE_STATE.category
  };

  var MONTH_FACTORS = {
    Jan: 1.00, Feb: 0.94, Mar: 1.08, Apr: 1.03,
    May: 1.11, Jun: 0.98, Jul: 1.05, Aug: 1.02,
    Sep: 1.09, Oct: 1.14, Nov: 1.12, Dec: 1.18
  };

  var YEAR_FACTORS = { '2024': 1.00, '2025': 1.07, '2026': 1.14 };
  var REGION_FACTORS = { All: 1.00, Central: 1.06, East: 1.04, North: 1.01, South: 0.95, West: 0.98 };
  var CATEGORY_FACTORS = { All: 1.00, Customer: 0.96, Savings: 1.04, Policy: 1.09, Loan: 1.12, Gold: 0.92 };

  function showTooltip(evt, text) {
    var tip = document.getElementById('biSvgTooltip');
    if (!tip) return;
    tip.textContent = text;
    tip.style.display = 'block';
    tip.style.left = (evt.clientX + 12) + 'px';
    tip.style.top = (evt.clientY - 28) + 'px';
  }

  function hideTooltip() {
    var tip = document.getElementById('biSvgTooltip');
    if (tip) tip.style.display = 'none';
  }

  function getMultiplier() {
    return (MONTH_FACTORS[state.month] || 1) *
           (YEAR_FACTORS[state.year] || 1) *
           (REGION_FACTORS[state.region] || 1) *
           (CATEGORY_FACTORS[state.category] || 1);
  }

  /* 1. Horizontal Lime Bar Chart: Target Met % by Branch */
  function renderRegionBars(mult) {
    var svg = document.getElementById('biRegionBarsSvg');
    if (!svg) return;

    var items = [
      { name: 'West', pct: Math.min(99, +(53.5 * (0.94 + mult * 0.06)).toFixed(1)) },
      { name: 'South', pct: Math.min(99, +(53.1 * (0.93 + mult * 0.07)).toFixed(1)) },
      { name: 'North', pct: Math.min(99, +(58.8 * (0.95 + mult * 0.05)).toFixed(1)) },
      { name: 'East', pct: Math.min(99, +(61.3 * (0.96 + mult * 0.04)).toFixed(1)) }
    ];

    var W = 220, H = 310;
    var left = 46, right = 14, top = 12, barH = 44, gap = 28;
    var maxBarW = W - left - right;

    var html =
      '<defs>' +
      '  <linearGradient id="biLimeGrad" x1="0" y1="0" x2="1" y2="0">' +
      '    <stop offset="0%" stop-color="#a8cf2d" />' +
      '    <stop offset="100%" stop-color="#79a81b" />' +
      '  </linearGradient>' +
      '</defs>';

    items.forEach(function (it, idx) {
      var y = top + idx * (barH + gap);
      var w = Math.max(30, (it.pct / 100) * maxBarW);
      var activeHighlight = (state.region === 'All' || state.region === it.name) ? '1' : '0.35';
      html +=
        '<g class="bi-hover-el" data-tip="' + it.name + ' Branch: ' + it.pct + '% Target Met" style="opacity:' + activeHighlight + ';cursor:pointer;">' +
        '  <text x="' + (left - 8) + '" y="' + (y + barH / 2 + 4) + '" text-anchor="end" fill="#2c5961" font-size="11" font-weight="600">' + it.name + '</text>' +
        '  <rect x="' + left + '" y="' + y + '" width="' + maxBarW + '" height="' + barH + '" rx="4" fill="#f1f8f9" />' +
        '  <rect x="' + left + '" y="' + y + '" width="' + w.toFixed(1) + '" height="' + barH + '" rx="4" fill="url(#biLimeGrad)" />' +
        '  <text x="' + (left + w + 8).toFixed(1) + '" y="' + (y + barH / 2 + 4) + '" fill="#0e3a43" font-size="11.5" font-weight="800">' + it.pct + '%</text>' +
        '</g>';
    });

    svg.setAttribute('viewBox', '0 0 ' + W + ' ' + H);
    svg.innerHTML = html;
  }

  /* 2. Donut Chart: Count by Target Status */
  function renderStatusDonut(mult) {
    var svg = document.getElementById('biDonutSvg');
    if (!svg) return;

    var total = Math.round(500 * mult);
    var metRatio = state.status === 'Not Met' ? 0.25 : (state.status === 'Met' ? 0.78 : Math.min(0.76, Math.max(0.38, 0.54 * (0.95 + mult * 0.05))));
    var metCount = Math.round(total * metRatio);
    var notMetCount = Math.max(0, total - metCount);
    var metPct = Math.round((metCount / Math.max(1, total)) * 100);
    var notMetPct = 100 - metPct;

    var cx = 135, cy = 92, r = 52;
    var circ = 2 * Math.PI * r;
    var metLen = circ * (metPct / 100);
    var notMetLen = circ - metLen;

    svg.setAttribute('viewBox', '0 0 270 185');
    svg.innerHTML =
      '<circle cx="' + cx + '" cy="' + cy + '" r="' + r + '" fill="none" stroke="#f0f6f7" stroke-width="18" />' +
      '<circle class="bi-hover-el" data-tip="Met: ' + metCount + ' (' + metPct + '%)" cx="' + cx + '" cy="' + cy + '" r="' + r + '" fill="none" stroke="#8bc32b" stroke-width="18" stroke-dasharray="' + metLen.toFixed(2) + ' ' + circ.toFixed(2) + '" transform="rotate(-90 ' + cx + ' ' + cy + ')" style="cursor:pointer" />' +
      '<circle class="bi-hover-el" data-tip="Not Met: ' + notMetCount + ' (' + notMetPct + '%)" cx="' + cx + '" cy="' + cy + '" r="' + r + '" fill="none" stroke="#ee7627" stroke-width="18" stroke-dasharray="' + notMetLen.toFixed(2) + ' ' + circ.toFixed(2) + '" stroke-dashoffset="-' + metLen.toFixed(2) + '" transform="rotate(-90 ' + cx + ' ' + cy + ')" style="cursor:pointer" />' +
      '<text x="' + cx + '" y="' + (cy + 8) + '" text-anchor="middle" fill="#0e3a43" font-size="25" font-weight="800">' + total + '</text>' +
      '<text x="38" y="88" text-anchor="middle" fill="#133c45" font-size="10.5" font-weight="700">Not Met,</text>' +
      '<text x="38" y="102" text-anchor="middle" fill="#ee7627" font-size="10.5" font-weight="800">' + notMetCount + ', ' + notMetPct + '%</text>' +
      '<text x="230" y="102" text-anchor="middle" fill="#133c45" font-size="10.5" font-weight="700">Met, ' + metCount + ',</text>' +
      '<text x="230" y="116" text-anchor="middle" fill="#77a61b" font-size="10.5" font-weight="800">' + metPct + '%</text>';
  }

  /* 3. Grouped Vertical Bar Chart: Disbursement Vs Target by Branch */
  function renderGroupedBars(mult) {
    var svg = document.getElementById('biGroupedBarsSvg');
    if (!svg) return;

    var branches = [
      { name: 'Central', actual: +(2.7 * mult).toFixed(1), target: +(2.8 * (0.97 + mult * 0.03)).toFixed(1) },
      { name: 'East', actual: +(2.3 * mult).toFixed(1), target: +(2.2 * (0.98 + mult * 0.02)).toFixed(1) },
      { name: 'North', actual: +(2.7 * mult).toFixed(1), target: +(2.7 * (0.96 + mult * 0.04)).toFixed(1) },
      { name: 'South', actual: +(2.3 * mult).toFixed(1), target: +(2.3 * (0.97 + mult * 0.03)).toFixed(1) },
      { name: 'West', actual: +(2.5 * mult).toFixed(1), target: +(2.5 * (0.95 + mult * 0.05)).toFixed(1) }
    ];

    var W = 440, H = 185;
    var padL = 44, padR = 12, padT = 16, padB = 28;
    var plotW = W - padL - padR;
    var plotH = H - padT - padB;
    var maxVal = Math.max(3.5, Math.ceil(3.2 * mult));

    var html = '';
    for (var g = 0; g <= 5; g++) {
      var val = (maxVal / 5) * g;
      var gy = padT + plotH * (1 - val / maxVal);
      html += '<line x1="' + padL + '" y1="' + gy.toFixed(1) + '" x2="' + (W - padR) + '" y2="' + gy.toFixed(1) + '" stroke="#eaf3f5" stroke-width="1" />';
      html += '<text x="' + (padL - 6) + '" y="' + (gy + 3.5).toFixed(1) + '" text-anchor="end" fill="#5e878f" font-size="9.5">' + val.toFixed(1) + 'M</text>';
    }

    var groupW = plotW / branches.length;
    branches.forEach(function (b, i) {
      var gx = padL + i * groupW + groupW * 0.16;
      var bw = groupW * 0.30;
      var h1 = (b.actual / maxVal) * plotH;
      var h2 = (b.target / maxVal) * plotH;
      var y1 = padT + plotH - h1;
      var y2 = padT + plotH - h2;
      var opacity = (state.region === 'All' || state.region === b.name) ? '1' : '0.35';

      html +=
        '<g style="opacity:' + opacity + '">' +
        '  <rect class="bi-hover-el" data-tip="' + b.name + ' Actual: ' + b.actual + 'M" x="' + gx.toFixed(1) + '" y="' + y1.toFixed(1) + '" width="' + bw.toFixed(1) + '" height="' + h1.toFixed(1) + '" rx="3" fill="#167380" style="cursor:pointer" />' +
        '  <rect class="bi-hover-el" data-tip="' + b.name + ' Target: ' + b.target + 'M" x="' + (gx + bw + 3).toFixed(1) + '" y="' + y2.toFixed(1) + '" width="' + bw.toFixed(1) + '" height="' + h2.toFixed(1) + '" rx="3" fill="#77c4cc" style="cursor:pointer" />' +
        '  <text x="' + (gx + bw / 2).toFixed(1) + '" y="' + (y1 - 4).toFixed(1) + '" text-anchor="middle" fill="#0e3a43" font-size="8.5" font-weight="700">' + b.actual + 'M</text>' +
        '  <text x="' + (gx + bw + 3 + bw / 2).toFixed(1) + '" y="' + (y2 - 4).toFixed(1) + '" text-anchor="middle" fill="#357681" font-size="8.5" font-weight="700">' + b.target + 'M</text>' +
        '  <text x="' + (gx + bw + 1.5).toFixed(1) + '" y="' + (H - 8) + '" text-anchor="middle" fill="#2c5961" font-size="10.5" font-weight="700">' + b.name + '</text>' +
        '</g>';
    });

    svg.setAttribute('viewBox', '0 0 ' + W + ' ' + H);
    svg.innerHTML = html;
  }

  /* 4. Smooth Teal Spline Line Chart: Variance by Portfolio Category */
  function renderVarianceLine(mult) {
    var svg = document.getElementById('biVarianceLineSvg');
    if (!svg) return;

    var ptsData = [
      { name: 'Customer', val: Math.round(-39446 * (2 - mult)) },
      { name: 'Savings', val: Math.round(33800 * mult) },
      { name: 'Policy', val: Math.round(55800 * mult) },
      { name: 'Loan', val: Math.round(58100 * mult) },
      { name: 'Gold', val: Math.round(15000 * mult) }
    ];

    var W = 690, H = 165;
    var padL = 68, padR = 36, padT = 20, padB = 30;
    var plotW = W - padL - padR;
    var plotH = H - padT - padB;
    var minY = -60000, maxY = 85000;

    function mapY(v) {
      return padT + plotH * (1 - (v - minY) / (maxY - minY));
    }

    var gridVals = [-60000, -40000, -20000, 0, 20000, 40000, 60000, 80000];
    var html = '';
    gridVals.forEach(function (gv) {
      var gy = mapY(gv);
      var lbl = gv === 0 ? '0' : (gv / 1000).toFixed(0) + 'K';
      html += '<line x1="' + padL + '" y1="' + gy.toFixed(1) + '" x2="' + (W - padR) + '" y2="' + gy.toFixed(1) + '" stroke="' + (gv === 0 ? '#c3dde2' : '#eef6f7') + '" stroke-width="' + (gv === 0 ? '1.3' : '1') + '" />';
      html += '<text x="' + (padL - 8) + '" y="' + (gy + 3.5).toFixed(1) + '" text-anchor="end" fill="#5e878f" font-size="9.5">' + lbl + '</text>';
    });

    var coords = ptsData.map(function (p, idx) {
      return {
        x: padL + (plotW * idx) / (ptsData.length - 1),
        y: mapY(Math.max(minY, Math.min(maxY, p.val))),
        name: p.name,
        val: p.val
      };
    });

    var pathD = 'M ' + coords[0].x.toFixed(1) + ' ' + coords[0].y.toFixed(1);
    for (var i = 0; i < coords.length - 1; i++) {
      var p0 = coords[i === 0 ? 0 : i - 1];
      var p1 = coords[i];
      var p2 = coords[i + 1];
      var p3 = coords[i + 2 < coords.length ? i + 2 : i + 1];
      var cp1x = p1.x + (p2.x - p0.x) / 6;
      var cp1y = p1.y + (p2.y - p0.y) / 6;
      var cp2x = p2.x - (p3.x - p1.x) / 6;
      var cp2y = p2.y - (p3.y - p1.y) / 6;
      pathD += ' C ' + cp1x.toFixed(1) + ' ' + cp1y.toFixed(1) + ', ' + cp2x.toFixed(1) + ' ' + cp2y.toFixed(1) + ', ' + p2.x.toFixed(1) + ' ' + p2.y.toFixed(1);
    }

    var areaD = pathD + ' L ' + coords[coords.length - 1].x.toFixed(1) + ' ' + mapY(0).toFixed(1) +
                ' L ' + coords[0].x.toFixed(1) + ' ' + mapY(0).toFixed(1) + ' Z';

    html += '<defs><linearGradient id="biAreaTeal" x1="0" y1="0" x2="0" y2="1"><stop offset="0%" stop-color="#6faab2" stop-opacity="0.24"/><stop offset="100%" stop-color="#6faab2" stop-opacity="0.02"/></linearGradient></defs>';
    html += '<path d="' + areaD + '" fill="url(#biAreaTeal)" />';
    html += '<path d="' + pathD + '" fill="none" stroke="#5b9ba4" stroke-width="2.6" stroke-linecap="round" />';

    coords.forEach(function (c, idx) {
      var valText = Math.abs(c.val) >= 1000 ? (c.val / 1000).toFixed(1) + 'K' : c.val;
      var active = (state.category === 'All' || state.category === c.name);
      var lblAnchor = idx === 0 ? 'start' : (idx === coords.length - 1 ? 'end' : 'middle');
      var lblX = idx === 0 ? c.x + 6 : (idx === coords.length - 1 ? c.x - 4 : c.x);
      html +=
        '<g class="bi-hover-el" data-tip="' + c.name + ' Variance: ' + valText + '" style="cursor:pointer;opacity:' + (active ? '1' : '0.4') + '">' +
        '  <circle cx="' + c.x.toFixed(1) + '" cy="' + c.y.toFixed(1) + '" r="4.5" fill="#167380" stroke="#ffffff" stroke-width="2" />' +
        '  <text x="' + lblX.toFixed(1) + '" y="' + (c.y - 9).toFixed(1) + '" text-anchor="' + lblAnchor + '" fill="#0e3a43" font-size="10" font-weight="800">' + valText + '</text>' +
        '  <text x="' + c.x.toFixed(1) + '" y="' + (H - 8) + '" text-anchor="middle" fill="#2c5961" font-size="10.5" font-weight="700">' + c.name + '</text>' +
        '</g>';
    });

    svg.setAttribute('viewBox', '0 0 ' + W + ' ' + H);
    svg.innerHTML = html;
  }

  function bindHoverTooltips() {
    document.querySelectorAll('.bi-hover-el').forEach(function (el) {
      el.addEventListener('mousemove', function (e) {
        showTooltip(e, this.getAttribute('data-tip'));
      });
      el.addEventListener('mouseleave', hideTooltip);
    });
  }

  function renderAll() {
    var mult = getMultiplier();
    var achEl = document.getElementById('biAchPct');
    if (achEl) {
      achEl.textContent = (101.0 * (0.92 + mult * 0.08)).toFixed(1) + '%';
    }
    renderRegionBars(mult);
    renderStatusDonut(mult);
    renderGroupedBars(mult);
    renderVarianceLine(mult);
    bindHoverTooltips();
  }

  document.addEventListener('DOMContentLoaded', function () {
    renderAll();

    document.querySelectorAll('.bi-pill[data-slicer]').forEach(function (btn) {
      btn.addEventListener('click', function () {
        var key = this.getAttribute('data-slicer');
        var val = this.getAttribute('data-value');

        if (key === 'month') {
          document.querySelectorAll('.bi-pill[data-slicer="month"]').forEach(function (b) {
            b.classList.remove('is-month-active');
          });
          this.classList.add('is-month-active');
          state.month = val;
        } else {
          var alreadyActive = this.classList.contains('is-active');
          document.querySelectorAll('.bi-pill[data-slicer="' + key + '"]').forEach(function (b) {
            b.classList.remove('is-active');
          });
          if (alreadyActive && key !== 'year') {
            state[key] = 'All';
          } else {
            this.classList.add('is-active');
            state[key] = val;
          }
        }
        renderAll();
      });
    });

    document.querySelectorAll('.bi-slicer-clear[data-clear]').forEach(function (btn) {
      btn.addEventListener('click', function () {
        var key = this.getAttribute('data-clear');
        state[key] = BASE_STATE[key] || 'All';
        if (key === 'month') {
          document.querySelectorAll('.bi-pill[data-slicer="month"]').forEach(function (b) {
            b.classList.toggle('is-month-active', b.getAttribute('data-value') === state.month);
          });
        } else if (key === 'year') {
          document.querySelectorAll('.bi-pill[data-slicer="year"]').forEach(function (b) {
            b.classList.toggle('is-active', b.getAttribute('data-value') === state.year);
          });
        } else {
          document.querySelectorAll('.bi-pill[data-slicer="' + key + '"]').forEach(function (b) {
            b.classList.remove('is-active');
          });
        }
        renderAll();
      });
    });
  });
})();
