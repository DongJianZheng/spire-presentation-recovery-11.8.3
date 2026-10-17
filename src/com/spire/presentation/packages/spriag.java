package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

public class spriag extends sprgbg {
   public spriag() {
      try {
         DataInputStream datainputstream;
         DataInputStream datainputstream1 = datainputstream = new DataInputStream(
            new GZIPInputStream(
               sprgbg.class
                  .getResourceAsStream(sprfoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018F\u0003D\u0017eE\u0007\u0016@\u001a\u0007\u0004[\u001bY\u0011[\u0000@\u0011Z"))
            )
         );
         this.spr_u2046_ = spr_u2023__u224B_/* $VF was: spr‣≋ */(datainputstream);
         this.spr_u2020_ = spr_u2023__u224B_/* $VF was: spr‣≋ */(datainputstream);
         this.spr_u00A9_ = spr_u2023__u224B_/* $VF was: spr‣≋ */(datainputstream);
         this.spr_u203C_ = spr_u2023__u224B_/* $VF was: spr‣≋ */(datainputstream);
         this.spr_u2031_ = spr_u2023__u224B_/* $VF was: spr‣≋ */(datainputstream);
         this.spr_u00A7_ = spr_u2023__u224B_/* $VF was: spr‣≋ */(datainputstream);
         this.spr_u2026_ = spr_u2023__u224B_/* $VF was: spr‣≋ */(datainputstream);
         this.spr_u2021_ = spr_u2023__u224B_/* $VF was: spr‣≋ */(datainputstream1);
      } catch (IOException ioexception) {
         throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(
            new StringBuilder()
               .insert(0, sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("4= 1-6a'.s-< 7a\u0003(0/:\"s1!.#$!5:$ {s"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      this.spr_u2022_ = new sprsxf(20, 128, 4, this.spr_u2046_);
      this.spr_u00AE_ = new sprsxf(21, 128, 4, this.spr_u00A9_);
      this.spr_u2122_ = new sprsxf(0, 1, 4, this.spr_u2020_);
      this.spr_u00B6_ = new sprsxf(4, 129, 5, this.spr_u203C_);
      this.spr_u2018_ = new sprsxf(4, 129, 5, this.spr_u2026_);
      this.spr_u2019_ = new sprsxf(5, 129, 5, this.spr_u2031_);
      this.spr_u201C_ = new sprsxf(1, 129, 5, this.spr_u00A7_);
      this.spr_u201D_ = new sprsxf(4, 1, 5, this.spr_u2021_);
   }
}
