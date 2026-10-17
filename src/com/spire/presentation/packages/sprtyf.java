package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

public class sprtyf extends sprgbg {
   public sprtyf() {
      try {
         DataInputStream datainputstream;
         DataInputStream datainputstream1 = datainputstream = new DataInputStream(
            new GZIPInputStream(sprgbg.class.getResourceAsStream(sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("]_F]R|\u0002\u001eSY_\u001eAB^@TBEYTC")))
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
                  sprppx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "S\u001dG\u0011J\u0016\u0006\u0007ISJ\u001cG\u0017\u0006#O\u0010H\u001aESV\u0001I\u0003C\u0001R\u001aC\u0000\u001cS"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      this.spr_u2022_ = new sprsxf(30, 192, 6, this.spr_u2046_);
      this.spr_u00AE_ = new sprsxf(31, 192, 6, this.spr_u00A9_);
      this.spr_u2122_ = new sprsxf(30, 1, 6, this.spr_u2020_);
      this.spr_u00B6_ = new sprsxf(4, 192, 6, this.spr_u203C_);
      this.spr_u2018_ = new sprsxf(4, 192, 6, this.spr_u2026_);
      this.spr_u2019_ = new sprsxf(5, 192, 6, this.spr_u2031_);
      this.spr_u201C_ = new sprsxf(1, 192, 6, this.spr_u00A7_);
      this.spr_u201D_ = new sprsxf(4, 1, 6, this.spr_u2021_);
   }
}
