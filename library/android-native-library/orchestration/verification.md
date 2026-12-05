# Verification gates
1. Validate tokens, contracts, file ownership and dependency order.
2. Compile target app, run unit and integration checks, then render on an emulator/device if available. Do not treat compilation as visual proof.
3. Inspect representative screenshots at 320/360/393/600/840 dp, short/tall windows, font scale 1/1.3/2, RTL, long strings, light/dark where supported, IME and cutout insets. No clipping, overlapping controls or inaccessible targets.
4. Verify motion disabled and backgrounded lifecycle; measure frames and allocations on named devices before claiming speed.
5. Validate shader compilation, GPU feature availability, synchronization and resource disposal. Keep a fallback. Record commands, device, actual results, missing checks and evidence links.
