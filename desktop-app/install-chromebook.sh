#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
echo "Installing Familiar desktop dependencies..."
if ! command -v npm >/dev/null 2>&1; then
  echo "Node.js/npm is missing. Install it in Chromebook Linux first, then run this script again."
  exit 1
fi
npm install
mkdir -p "$HOME/.local/share/applications" "$HOME/.local/bin"
cat > "$HOME/.local/bin/familiar" <<EOF
#!/usr/bin/env bash
cd "$HOME/Familiar/desktop-app"
npm start
EOF
chmod +x "$HOME/.local/bin/familiar"
cat > "$HOME/.local/share/applications/familiar.desktop" <<EOF
[Desktop Entry]
Name=Familiar
Comment=Your customizable desktop
Exec=$HOME/.local/bin/familiar
Terminal=false
Type=Application
Categories=Utility;
EOF
chmod +x "$HOME/.local/share/applications/familiar.desktop"
echo "Familiar is installed. Find it in your Chromebook Linux apps, or run: familiar"
