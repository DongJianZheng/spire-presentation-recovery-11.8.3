These probes require JDK 26 and a freshly built source runtime. They do not put the original JAR on the source runtime classpath.

- `RichCreate.java` builds three pages with grouped/rotated CJK/Greek text, gradient, transparent PNG, a table and a chart. Pass an existing output directory.
- `AllFormatProbe.java` exports that fixture. Arguments: format index (or `SVG_API`, `SVGZ_API`, `IMAGE_PNG`, `IMAGE_JPEG`, `IMAGE_BMP`, `IMAGE_GIF`, `IMAGE_TIFF`, `IMAGE_WBMP`), output filename, input presentation. MP4/WMV require the pinned Linux/native environment documented in the acceptance report.
- `FpeStandardVectors.java`: arguments `data/fpe-standard.tsv`, rebuilt classes directory, resources directory. Checks 44 known-answer directions, 8,064 roundtrip/byte-wide scenarios and 26 invalid inputs using JCE AES.
- `FpeLegacyVectors.java`: same arguments with `data/fpe-legacy.tsv`. Checks four legacy NIST FF3 directions.

FPE vectors derive from NIST examples and Bouncy Castle r1rv78 SP80038G tests. See `licenses/BC-LICENSE.html`. These checks establish a standards repair of the original invalid `sprzal` class; they cannot establish behavioral equivalence to a class rejected by JVM verification.

Run metadata tooling regression checks with:

```sh
JAVA_HOME=/path/to/jdk-26 python3 -m unittest discover -s tests -p test_build_tools.py
```

The independent visual matrix uses LibreOffice, PDFium, MuPDF, OFDRW, Chrome and FFmpeg as QA tools only. No renderer dependency JARs or host fonts are part of the source runtime or repository deliverable. Pixel comparison checks all RGB/RGBA channels with zero tolerance. Reports describe exact fixture and renderer boundaries.
