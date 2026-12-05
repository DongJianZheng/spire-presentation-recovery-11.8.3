# Spire Presentation 11.8.3 — source reconstruction

This repository contains the authorized Java compatibility/migration reconstruction of `spire.presentation-11.8.3.jar`. The original business JAR is a read-only test oracle and is not required to compile or run the source build.

The source build contains 25,668 Java inputs, including embedded JNA source and one build-only enum adapter. Packaging restores JVM member names, types, flags, signatures, exception declarations, enum names/order and explicitly guarded bridge references. It removes 29 inventoried compile wrappers and excludes the build-only adapter. The resulting runtime has 25,757 classes and 72 non-class resources. No original business class bytes or dependency JARs are substituted into the build.

## Build

Use Python 3.9+, the validated OpenJDK 26.0.2 compiler and a JDK 17 system image. The latter supplies the API surface for the reconstructed JDK-internal image/security calls. The output targets Java 25 classfile version 69; OpenJDK 26.0.2 is the validated runtime. The bytecode guards deliberately reject a compiler that changes the inventoried bridge/enum class bytes.

```sh
python3 tools/build-source.py \
  --java-home /path/to/jdk-26 \
  --api-java-home /path/to/jdk-17 \
  --output build/source
```

The output directory must be fresh. The script verifies canonical input hashes, compiles all sources with an empty dependency classpath, prunes guarded compile wrappers, replays compressed metadata, copies resources and required license notices, then creates `spire.presentation-11.8.3-source.jar`. Build logs and manifests remain under the output directory. `JAVA_HOME` and `RECOVERY_API_JAVA_HOME` may replace the corresponding arguments.

Some reconstructed paths use JDK-internal APIs. Supply these exports when running the converter or acceptance probes:

```sh
JAVA_FLAGS="--add-exports=java.base/sun.security.x509=ALL-UNNAMED \
--add-exports=java.base/sun.security.util=ALL-UNNAMED \
--add-exports=java.base/sun.text=ALL-UNNAMED \
--add-exports=java.desktop/com.sun.imageio.plugins.png=ALL-UNNAMED \
--add-exports=java.desktop/com.sun.imageio.plugins.jpeg=ALL-UNNAMED \
--add-exports=java.desktop/com.sun.imageio.plugins.common=ALL-UNNAMED \
--add-exports=java.desktop/sun.awt.image=ALL-UNNAMED"
"$JAVA_HOME/bin/javac" -d build/launcher tools/PptxSourceConvert.java
"$JAVA_HOME/bin/java" $JAVA_FLAGS -cp build/source/spire.presentation-11.8.3-source.jar:build/launcher \
  PptxSourceConvert input.pptx output.pdf output.html
```

`PptxSourceConvert` writes an exact copy of the input PPTX beside each conversion output. For example, `output.pdf` produces `output.pdf.editable.pptx`, and `output.html` produces `output.html.editable.pptx`. Library callers can use `Presentation.saveToFileWithEditableSource(path, format, sourcePptxPath)` for the same paired export; it returns the companion path. Pass the current source PPTX so the companion preserves the original editable objects and appearance. The regular `saveToFile` methods keep their existing single-output behavior.

The classpath separator above is for macOS/Linux. Licensing, quotas, evaluation watermarks and access controls retain their existing behavior.

## Format acceptance

The complete existing matrix comprises 34 routes: 24 `FileFormat` routes, two dedicated SVG/SVGZ APIs, six JDK image encoders, and MP4/WMV. It covers PPT/PPS/DPS/DPT, PPTX/PPSX 2007–2019, POTX, PPTM, ODP, PDF, XPS, OFD, HTML, TIFF, dedicated SVG/SVGZ, PNG/JPEG/BMP/GIF/TIFF/WBMP and video.

Two original API behaviors matter: enum slot 22 and `Markdown` save a PPTX ZIP fallback. Actual SVG/SVGZ output uses the dedicated APIs. The reconstruction preserves those behaviors; it does not claim a new Markdown exporter. Video was validated in a pinned Linux image with FFmpeg and a fixed font set.

The acceptance report records fixture content, independent renderers, page/frame counts and exact RGB/RGBA comparisons. “100% visual” refers to every executed route/page/frame in that matrix, with zero pixel tolerance. It does not prove equivalence for arbitrary presentations, fonts, platforms or untested API combinations.

See [acceptance report](reports/acceptance-2026-10-17.md), [acceptance probes](tests/acceptance/README.md) and [licenses](licenses/).

## Known compatibility boundaries

- The original `sprzal` FPE class fails JVM verification on JDK 8, 17 and 26. With explicit user authorization, four malformed round methods were repaired against the pinned Bouncy Castle r1rv78 algorithms and standard vectors. This is a standards repair, not equivalence to an invalid original class. The required [BC license](licenses/BC-LICENSE.html) is included.
- The PNG writer uses a composition adapter because the original inheritance from the JDK PNG writer is incompatible with newer JDKs. Output checks and the inheritance difference are recorded separately.
- Full internal ABI equivalence is incomplete. The audit records 812 missing internal/synthetic members, 941 extra source-support members and the PNG inheritance difference. Enclosing/nest/annotation metadata and behavior of all unknown inputs are not established by the visual matrix.
- Compilation, class loading and tested output compatibility are separate gates. The repository does not claim complete recovery of every private method or universal strict source completeness.

## Conversion service

See [service deployment and API](service/README.md) for authenticated asynchronous PDF/HTML conversion and callbacks.
