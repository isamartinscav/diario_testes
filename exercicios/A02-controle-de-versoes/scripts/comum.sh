# trecho comum incluído no início de cada script (não é um kata)
export GIT_AUTHOR_NAME="Isabelle Martins Cavalcante" GIT_AUTHOR_EMAIL="isabelle@example.com"
export GIT_COMMITTER_NAME="Isabelle Martins Cavalcante" GIT_COMMITTER_EMAIL="isabelle@example.com"
export GIT_AUTHOR_DATE="2026-09-16T12:00:00-03:00" GIT_COMMITTER_DATE="2026-09-16T12:00:00-03:00"
BASE="$(cd "$(dirname "$0")/.." && pwd)"
preparar() { rm -rf "$BASE/repos/$1"; mkdir -p "$BASE/repos/$1"; cd "$BASE/repos/$1"; git init -q -b master; }
