# reference: clean decompile of uni-jdbc-2.161.2.jar

JD-GUI output of the stock vendor jar (originally `C:\unijdbc-src`). **Never compiled, never edited.**

- To patch a class, copy it from here into `../src` (same package path). See `../README.md`.
- `git diff --no-index driver/reference driver/src` shows every Sterling change.
- `UniJDBCDateFormatter` does not exist here: it is a class we added.
