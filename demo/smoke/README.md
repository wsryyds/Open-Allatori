# Smoke test fixture

`TEST.jar` is a small class-file fixture. `sd.xml` runs the normal Allatori
pipeline with renaming, string encryption, control-flow obfuscation and member
reordering enabled.

Run:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File openallatori\scripts\verify.ps1
```

or with Gradle:

```text
gradlew check
```

Both paths must produce `obf.jar` and `obfuscation-log.xml`.
