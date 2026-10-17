package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprojk extends InputStream {
   public final java.io.InputStream spr_u203C_;
   public final java.lang.Long spr_u201D_;
   public final sprfpk spr_u2031_;

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.spr_u203C_.read()) > -1) {
         sprfpk.spr_u254B__u2446_/* $VF was: spr╋⑆ */(this.spr_u2031_);
         if (this.spr_u201D_ != null && sprfpk.spr_uFE3C__u2446_/* $VF was: spr︼⑆ */(this.spr_u2031_) >= this.spr_u201D_) {
            throw new IOException(
               new StringBuilder().insert(0, sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u007f<r#h;xoO*|+=\u0003t\"t;=*e,x*y*yu=")).append(this.spr_u201D_).toString()
            );
         }
      }

      return i;
   }

   @Override
   public void close() throws IOException {
      if (sprfpk.spr_u2103__u2444_/* $VF was: spr℃⑄ */(this.spr_u2031_) != null && sprfpk.spr_u2103__u2444_/* $VF was: spr℃⑄ */(this.spr_u2031_) - 1L > sprfpk.spr_uFE3C__u2446_/* $VF was: spr︼⑆ */(this.spr_u2031_)
         )
       {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("elD}Wu\u0016{ZwE}R8T}PwD}\u0016t_u_l\u0016~CtZa\u0016jSyR4\u0016JSyR\"\u0016"))
               .append(sprfpk.spr_uFE3C__u2446_/* $VF was: spr︼⑆ */(this.spr_u2031_))
               .append(sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o^ s;x!i\u0003x!z;uu="))
               .append(sprfpk.spr_u2103__u2444_/* $VF was: spr℃⑄ */(this.spr_u2031_))
               .toString()
         );
      }

      if (this.spr_u203C_.available() > 0) {
         throw new IOException(
            sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("elD}Wu\u0016{ZwE}R8AqBp\u0016}NlDy\u0016{YvB}Xl\u0016qX8FqF}\u0016l^yB8S`U}S|E8UwXlSvB8Z}X\u007fBp\u0018")
         );
      }

      this.spr_u203C_.close();
   }

   public sprojk(sprfpk sprfpk, InputStream inputstream, Long olong) {
      this.spr_u2031_ = sprfpk;
      this.spr_u203C_ = inputstream;
      this.spr_u201D_ = olong;
   }
}
