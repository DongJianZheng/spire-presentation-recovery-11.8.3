package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

public class sprrzf extends sprgbg {
   public sprrzf() {
      try {
         DataInputStream datainputstream;
         DataInputStream datainputstream1 = datainputstream = new DataInputStream(
            new GZIPInputStream(sprgbg.class.getResourceAsStream(sprxkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("`%{'o\u00069dn#bd|8c:i8x#i9")))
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
               .insert(
                  0,
                  spryur.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00022\u0016>\u001b9W(\u0018|\u001b3\u00168W\f\u001e?\u00195\u0014|\u0007.\u0018,\u0012.\u00035\u0012/M|")
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      this.spr_u2022_ = new sprsxf(38, 256, 8, this.spr_u2046_);
      this.spr_u00AE_ = new sprsxf(39, 256, 8, this.spr_u00A9_);
      this.spr_u2122_ = new sprsxf(38, 1, 8, this.spr_u2020_);
      this.spr_u00B6_ = new sprsxf(4, 255, 8, this.spr_u203C_);
      this.spr_u2018_ = new sprsxf(4, 255, 8, this.spr_u2026_);
      this.spr_u2019_ = new sprsxf(5, 255, 8, this.spr_u2031_);
      this.spr_u201C_ = new sprsxf(1, 255, 8, this.spr_u00A7_);
      this.spr_u201D_ = new sprsxf(4, 1, 8, this.spr_u2021_);
   }
}
