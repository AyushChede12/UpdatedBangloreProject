<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta http-equiv="X-UA-Compatible" content="IE=edge" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Login | EQFI NIDHI</title>
  <link rel="preconnect" href="https://fonts.googleapis.com" />
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet" />
  <style>
    *, *::before, *::after {
      box-sizing: border-box;
    }

    html, body {
      margin: 0;
      padding: 0;
      min-height: 100vh;
      font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
      color: #17343b;
      background: linear-gradient(135deg, #eef9fb 0%, #dcf2f5 50%, #cdeaf0 100%);
      overflow-x: hidden;
    }

    /* Soft ambient background curves */
    .login-stage {
      min-height: 100vh;
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 24px 16px;
      position: relative;
      overflow: hidden;
    }

    .login-stage::before {
      content: "";
      position: absolute;
      width: 560px;
      height: 560px;
      border-radius: 50%;
      background: radial-gradient(circle, rgba(169, 224, 232, 0.45) 0%, rgba(169, 224, 232, 0) 70%);
      top: -160px;
      left: -140px;
      pointer-events: none;
    }

    .login-stage::after {
      content: "";
      position: absolute;
      width: 620px;
      height: 620px;
      border-radius: 50%;
      background: radial-gradient(circle, rgba(145, 214, 224, 0.45) 0%, rgba(145, 214, 224, 0) 72%);
      bottom: -200px;
      right: -150px;
      pointer-events: none;
    }

    /* Split Card Container */
    .login-shell {
      position: relative;
      z-index: 2;
      width: 100%;
      max-width: 880px;
      background: #ffffff;
      border-radius: 22px;
      box-shadow: 0 28px 65px rgba(10, 82, 92, 0.16);
      display: grid;
      grid-template-columns: 46% 54%;
      overflow: hidden;
      animation: cardFadeIn 0.45s ease-out;
    }

    @keyframes cardFadeIn {
      from { opacity: 0; transform: translateY(14px); }
      to { opacity: 1; transform: translateY(0); }
    }

    /* ==================== LEFT TEAL HERO PANEL ==================== */
    .login-hero {
      background: linear-gradient(158deg, #0b7a88 0%, #096673 56%, #06505b 100%);
      padding: 36px 32px 22px;
      color: #ffffff;
      position: relative;
      display: flex;
      flex-direction: column;
      justify-content: space-between;
      overflow: hidden;
    }

    .hero-dots {
      position: absolute;
      top: 24px;
      right: 24px;
      display: grid;
      grid-template-columns: repeat(4, 4px);
      gap: 7px;
      opacity: 0.22;
      pointer-events: none;
    }

    .hero-dots span {
      width: 4px;
      height: 4px;
      border-radius: 50%;
      background: #ffffff;
      display: block;
    }

    .hero-wave-bg {
      position: absolute;
      inset: 0;
      pointer-events: none;
      z-index: 0;
    }

    .hero-brand {
      position: relative;
      z-index: 2;
      display: flex;
      align-items: center;
      gap: 14px;
      margin-bottom: 28px;
    }

    .hero-logo-circle {
      width: 60px;
      height: 60px;
      border-radius: 50%;
      background: #ffffff;
      display: flex;
      align-items: center;
      justify-content: center;
      box-shadow: 0 8px 20px rgba(4, 38, 44, 0.28);
      flex-shrink: 0;
    }

    .hero-brand-name {
      font-size: 20px;
      font-weight: 800;
      letter-spacing: 0.3px;
      margin: 0 0 3px;
      color: #ffffff;
    }

    .hero-brand-tag {
      font-size: 11.5px;
      font-weight: 500;
      color: rgba(220, 245, 248, 0.85);
      margin: 0;
    }

    .hero-welcome {
      position: relative;
      z-index: 2;
      margin-bottom: 16px;
    }

    .hero-welcome h1 {
      font-size: 27px;
      font-weight: 800;
      margin: 0 0 10px;
      letter-spacing: -0.3px;
      color: #ffffff;
    }

    .hero-welcome p {
      font-size: 13.5px;
      line-height: 1.55;
      color: rgba(226, 246, 249, 0.88);
      margin: 0;
      max-width: 280px;
    }

    .hero-illustration {
      position: relative;
      z-index: 2;
      margin: 8px -12px -12px;
      display: flex;
      justify-content: center;
    }

    .hero-illustration svg {
      width: 100%;
      max-width: 340px;
      height: auto;
      display: block;
    }

    /* ==================== RIGHT WHITE LOGIN PANEL ==================== */
    .login-form-panel {
      background: #ffffff;
      padding: 40px 44px 34px;
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
    }

    .login-avatar {
      width: 68px;
      height: 68px;
      border-radius: 50%;
      background: #c6eef2;
      display: flex;
      align-items: center;
      justify-content: center;
      margin-bottom: 14px;
      box-shadow: 0 6px 16px rgba(11, 122, 136, 0.12);
    }

    .login-title {
      font-size: 26px;
      font-weight: 800;
      color: #17343b;
      margin: 0 0 4px;
    }

    .login-sub {
      font-size: 13px;
      color: #6b848a;
      margin: 0 0 12px;
    }

    .login-divider-dot {
      width: 100%;
      max-width: 140px;
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 8px;
      margin-bottom: 22px;
    }

    .login-divider-dot::before,
    .login-divider-dot::after {
      content: "";
      flex: 1;
      height: 1px;
      background: #e1ecef;
    }

    .login-divider-dot span {
      width: 6px;
      height: 6px;
      border-radius: 50%;
      background: #0b7a88;
      display: block;
    }

    .login-form {
      width: 100%;
      max-width: 340px;
    }

    .input-box {
      position: relative;
      margin-bottom: 14px;
    }

    .input-icon-left {
      position: absolute;
      left: 14px;
      top: 50%;
      transform: translateY(-50%);
      color: #0b7a88;
      display: flex;
      align-items: center;
      pointer-events: none;
    }

    .login-input {
      width: 100%;
      height: 45px;
      padding: 10px 42px 10px 42px;
      border: 1px solid #d4e2e5;
      border-radius: 10px;
      font-family: inherit;
      font-size: 13.5px;
      font-weight: 500;
      color: #17343b;
      background: #ffffff;
      outline: none;
      transition: border-color 0.2s ease, box-shadow 0.2s ease;
    }

    .login-input::placeholder {
      color: #93a7ac;
      font-weight: 400;
    }

    .login-input:focus {
      border-color: #0b7a88;
      box-shadow: 0 0 0 3px rgba(11, 122, 136, 0.14);
    }

    .toggle-pass-btn {
      position: absolute;
      right: 12px;
      top: 50%;
      transform: translateY(-50%);
      border: none;
      background: transparent;
      color: #799399;
      cursor: pointer;
      padding: 4px;
      display: flex;
      align-items: center;
      justify-content: center;
    }

    .toggle-pass-btn:hover {
      color: #0b7a88;
    }

    .login-options {
      display: flex;
      align-items: center;
      justify-content: space-between;
      margin: 4px 0 18px;
      font-size: 12.5px;
    }

    .remember-label {
      display: inline-flex;
      align-items: center;
      gap: 7px;
      color: #365158;
      font-weight: 600;
      cursor: pointer;
      user-select: none;
    }

    .remember-label input {
      width: 16px;
      height: 16px;
      accent-color: #0b7a88;
      cursor: pointer;
      border-radius: 4px;
    }

    .forgot-link {
      color: #0b7a88;
      font-weight: 600;
      text-decoration: none;
      cursor: pointer;
    }

    .forgot-link:hover {
      text-decoration: underline;
    }

    .login-error-msg {
      background: #fff2f0;
      border: 1px solid #ffccc7;
      color: #cf1322;
      border-radius: 9px;
      padding: 8px 12px;
      font-size: 12.5px;
      font-weight: 600;
      margin-bottom: 14px;
      text-align: center;
    }

    .login-info-msg {
      background: #eef9fb;
      border: 1px solid #bfe6ec;
      color: #096673;
      border-radius: 9px;
      padding: 8px 12px;
      font-size: 12px;
      font-weight: 600;
      margin-bottom: 14px;
      text-align: center;
      display: none;
    }

    .login-submit-btn {
      width: 100%;
      height: 46px;
      border: none;
      border-radius: 10px;
      background: linear-gradient(90deg, #0b7a88 0%, #086370 100%);
      color: #ffffff;
      font-family: inherit;
      font-size: 15px;
      font-weight: 700;
      cursor: pointer;
      display: inline-flex;
      align-items: center;
      justify-content: center;
      gap: 9px;
      box-shadow: 0 10px 22px rgba(8, 99, 112, 0.25);
      transition: transform 0.18s ease, box-shadow 0.18s ease, opacity 0.18s ease;
    }

    .login-submit-btn:hover {
      transform: translateY(-1px);
      box-shadow: 0 14px 26px rgba(8, 99, 112, 0.32);
    }

    .login-submit-btn:active {
      transform: translateY(0);
    }

    .login-or-divider {
      width: 100%;
      max-width: 340px;
      display: flex;
      align-items: center;
      gap: 12px;
      margin: 20px 0 12px;
      font-size: 12px;
      font-weight: 600;
      color: #7d9297;
    }

    .login-or-divider::before,
    .login-or-divider::after {
      content: "";
      flex: 1;
      height: 1px;
      background: #e7eff1;
    }

    .login-help-note {
      font-size: 12px;
      color: #6b848a;
      margin: 0;
      text-align: center;
    }

    /* Responsive */
    @media (max-width: 780px) {
      .login-shell {
        grid-template-columns: 1fr;
        max-width: 440px;
      }
      .login-hero {
        padding: 28px 24px 18px;
      }
      .hero-illustration {
        display: none;
      }
      .login-form-panel {
        padding: 32px 26px;
      }
    }
  </style>
</head>
<body>
  <div class="login-stage">
    <div class="login-shell">

      <!-- LEFT TEAL BRAND & ILLUSTRATION PANEL -->
      <section class="login-hero">
        <div class="hero-dots" aria-hidden="true">
          <span></span><span></span><span></span><span></span>
          <span></span><span></span><span></span><span></span>
          <span></span><span></span><span></span><span></span>
          <span></span><span></span><span></span><span></span>
        </div>

        <svg class="hero-wave-bg" viewBox="0 0 420 500" preserveAspectRatio="none" aria-hidden="true">
          <path d="M0 320 C120 270, 260 390, 420 310 L420 500 L0 500 Z" fill="#148a98" opacity="0.45" />
          <path d="M0 430 C130 395, 290 455, 420 420 L420 500 L0 500 Z" fill="#b9e6ec" opacity="0.92" />
          <path d="M0 460 C150 435, 310 475, 420 448 L420 500 L0 500 Z" fill="#dff4f7" />
        </svg>

        <div>
          <div class="hero-brand">
            <div class="hero-logo-circle">
              <svg viewBox="0 0 64 64" width="38" height="38" aria-hidden="true">
                <rect x="12" y="34" width="8" height="16" rx="2" fill="#78b72a" />
                <rect x="24" y="25" width="8" height="25" rx="2" fill="#78b72a" />
                <rect x="36" y="18" width="8" height="32" rx="2" fill="#0b7a88" />
                <rect x="48" y="27" width="8" height="23" rx="2" fill="#ee7627" />
                <path d="M12 29 C22 24, 32 16, 44 10" fill="none" stroke="#0b7a88" stroke-width="3.5" stroke-linecap="round" />
                <path d="M38 9 L46 9 L45 17" fill="none" stroke="#0b7a88" stroke-width="3" stroke-linecap="round" stroke-linejoin="round" />
              </svg>
            </div>
            <div>
              <h2 class="hero-brand-name">EQFI NIDHI</h2>
              <p class="hero-brand-tag">Sahajikta Se Samriddhi Tak</p>
            </div>
          </div>

          <div class="hero-welcome">
            <h1>Welcome Back!</h1>
            <p>Login to access your dashboard and manage your data efficiently.</p>
          </div>
        </div>

        <!-- Laptop + Growth Chart + Plant Illustration -->
        <div class="hero-illustration" aria-hidden="true">
          <svg viewBox="0 0 360 220" fill="none">
            <!-- Soft Desk Shadow -->
            <ellipse cx="160" cy="186" rx="115" ry="12" fill="#053d46" opacity="0.32" />
            <!-- Laptop Screen Lid -->
            <path d="M74 44 C74 39, 78 35, 83 35 L215 24 C220 24, 224 28, 224 33 L228 148 L78 156 Z" fill="#184e59" stroke="#9ad7de" stroke-width="2.5" />
            <!-- Laptop Inner Screen -->
            <path d="M84 44 L214 34 L218 140 L87 147 Z" fill="#f3fbfc" />
            <!-- Ascending Bars inside Screen -->
            <rect x="103" y="114" width="13" height="22" rx="2" fill="#2a94a0" />
            <rect x="124" y="102" width="13" height="33" rx="2" fill="#1f8692" />
            <rect x="145" y="88" width="13" height="46" rx="2" fill="#157a86" />
            <rect x="166" y="74" width="13" height="59" rx="2" fill="#0d6e7a" />
            <rect x="187" y="59" width="13" height="73" rx="2" fill="#095e69" />
            <!-- Upward Arrow on Screen -->
            <path d="M98 111 C132 100, 166 77, 198 46" stroke="#0c7885" stroke-width="4.5" stroke-linecap="round" />
            <path d="M187 44 L201 44 L200 58" stroke="#0c7885" stroke-width="4" stroke-linecap="round" stroke-linejoin="round" />
            <!-- Laptop Base Keyboard -->
            <path d="M78 156 L228 148 L266 176 L46 184 Z" fill="#d9f0f4" stroke="#8ecbd4" stroke-width="1.5" />
            <path d="M46 184 L266 176 L266 182 C266 184, 262 186, 256 186 L54 192 C48 192, 46 189, 46 184 Z" fill="#77b8c2" />
            <path d="M90 162 L222 155 L234 166 L80 172 Z" fill="#9bcdd5" opacity="0.65" />
            <!-- Potted Plant -->
            <ellipse cx="305" cy="183" rx="26" ry="6" fill="#053d46" opacity="0.26" />
            <path d="M286 136 L324 136 L317 178 C316 182, 294 182, 293 178 Z" fill="#eef8f9" stroke="#b8dee3" stroke-width="1.5" />
            <path d="M304 136 C304 114, 294 98, 282 88" stroke="#2c7a4b" stroke-width="2.5" stroke-linecap="round" />
            <path d="M305 136 C306 108, 314 90, 326 78" stroke="#2c7a4b" stroke-width="2.5" stroke-linecap="round" />
            <path d="M304 136 C304 115, 304 95, 304 70" stroke="#2c7a4b" stroke-width="2.5" stroke-linecap="round" />
            <path d="M298 112 C278 106, 268 88, 276 74 C290 78, 300 94, 298 112 Z" fill="#52b462" />
            <path d="M305 104 C294 84, 296 62, 308 52 C318 66, 316 88, 305 104 Z" fill="#6bc56e" />
            <path d="M309 116 C318 98, 336 86, 344 96 C340 112, 324 120, 309 116 Z" fill="#3c9e54" />
          </svg>
        </div>
      </section>

      <!-- RIGHT WHITE LOGIN FORM PANEL -->
      <section class="login-form-panel">
        <div class="login-avatar" aria-hidden="true">
          <svg width="36" height="36" viewBox="0 0 24 24" fill="#0b6774">
            <path d="M12 12a4.5 4.5 0 1 0-4.5-4.5A4.5 4.5 0 0 0 12 12zm0 2c-4.14 0-7.5 2.02-7.5 4.5V20h15v-1.5c0-2.48-3.36-4.5-7.5-4.5z" />
          </svg>
        </div>

        <h2 class="login-title">Login</h2>
        <p class="login-sub">Enter your credentials to continue</p>
        <div class="login-divider-dot"><span></span></div>

        <form method="post" action="loginValidate" class="login-form" id="loginForm">
          <!-- Username / User ID -->
          <div class="input-box">
            <span class="input-icon-left" aria-hidden="true">
              <svg width="17" height="17" viewBox="0 0 24 24" fill="currentColor">
                <path d="M12 12a4.5 4.5 0 1 0-4.5-4.5A4.5 4.5 0 0 0 12 12zm0 2c-4.14 0-7.5 2.02-7.5 4.5V20h15v-1.5c0-2.48-3.36-4.5-7.5-4.5z" />
              </svg>
            </span>
            <input type="text" class="login-input" name="userId" id="userId" placeholder="Username / Email" autocomplete="username" required />
          </div>

          <!-- Password -->
          <div class="input-box">
            <span class="input-icon-left" aria-hidden="true">
              <svg width="17" height="17" viewBox="0 0 24 24" fill="currentColor">
                <path d="M17 9h-1V7a4 4 0 0 0-8 0v2H7a2 2 0 0 0-2 2v8a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2v-8a2 2 0 0 0-2-2zm-7-2a2 2 0 1 1 4 0v2h-4V7zm3 8.73V17h-2v-1.27a1.75 1.75 0 1 1 2 0z" />
              </svg>
            </span>
            <input type="password" class="login-input" name="password" id="password" placeholder="Password" autocomplete="current-password" required />
            <button type="button" class="toggle-pass-btn" id="togglePassBtn" aria-label="Show or hide password" title="Show/Hide Password">
              <svg id="eyeIcon" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                <path d="M17.94 17.94A10.07 10.07 0 0 1 12 20c-7 0-11-8-11-8a18.45 18.45 0 0 1 5.06-5.94" />
                <path d="M9.9 4.24A9.12 9.12 0 0 1 12 4c7 0 11 8 11 8a18.5 18.5 0 0 1-2.16 3.19" />
                <line x1="1" y1="1" x2="23" y2="23" />
              </svg>
            </button>
          </div>

          <!-- Remember Me & Forgot Password -->
          <div class="login-options">
            <label class="remember-label">
              <input type="checkbox" id="rememberMe" />
              <span>Remember Me</span>
            </label>
            <a href="javascript:void(0)" class="forgot-link" id="forgotPassLink">Forgot Password?</a>
          </div>

          <!-- Backend Error Message -->
          <%
          String msg = (String) request.getAttribute("msg");
          if (msg != null && !msg.trim().isEmpty()) {
          %>
          <div class="login-error-msg"><%=msg%></div>
          <%
          }
          %>

          <div class="login-info-msg" id="forgotNotice">
            Please contact your branch administrator to reset your password.
          </div>

          <button type="submit" class="login-submit-btn">
            <svg width="17" height="17" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M15 3h4a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2h-4" />
              <polyline points="10 17 15 12 10 7" />
              <line x1="15" y1="12" x2="3" y2="12" />
            </svg>
            <span>Login</span>
          </button>
        </form>

        <div class="login-or-divider"><span>OR</span></div>
        <p class="login-help-note">Contact Administrator if you face any issues.</p>
      </section>

    </div>
  </div>

  <script>
    (function () {
      var passInput = document.getElementById('password');
      var toggleBtn = document.getElementById('togglePassBtn');
      var eyeIcon = document.getElementById('eyeIcon');
      var userInput = document.getElementById('userId');
      var rememberBox = document.getElementById('rememberMe');
      var loginForm = document.getElementById('loginForm');
      var forgotLink = document.getElementById('forgotPassLink');
      var forgotNotice = document.getElementById('forgotNotice');

      try {
        var savedUser = localStorage.getItem('eqfi_remember_user');
        if (savedUser && userInput && rememberBox) {
          userInput.value = savedUser;
          rememberBox.checked = true;
        }
      } catch (e) {}

      if (toggleBtn && passInput && eyeIcon) {
        toggleBtn.addEventListener('click', function () {
          var isPwd = passInput.type === 'password';
          passInput.type = isPwd ? 'text' : 'password';
          if (isPwd) {
            eyeIcon.innerHTML = '<path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"></path><circle cx="12" cy="12" r="3"></circle>';
          } else {
            eyeIcon.innerHTML = '<path d="M17.94 17.94A10.07 10.07 0 0 1 12 20c-7 0-11-8-11-8a18.45 18.45 0 0 1 5.06-5.94"></path><path d="M9.9 4.24A9.12 9.12 0 0 1 12 4c7 0 11 8 11 8a18.5 18.5 0 0 1-2.16 3.19"></path><line x1="1" y1="1" x2="23" y2="23"></line>';
          }
        });
      }

      if (loginForm && userInput && rememberBox) {
        loginForm.addEventListener('submit', function () {
          try {
            if (rememberBox.checked && userInput.value.trim()) {
              localStorage.setItem('eqfi_remember_user', userInput.value.trim());
            } else {
              localStorage.removeItem('eqfi_remember_user');
            }
          } catch (e) {}
        });
      }

      if (forgotLink && forgotNotice) {
        forgotLink.addEventListener('click', function () {
          forgotNotice.style.display = forgotNotice.style.display === 'block' ? 'none' : 'block';
        });
      }
    })();
  </script>
</body>
</html>
