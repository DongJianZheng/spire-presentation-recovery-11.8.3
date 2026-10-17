package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

public abstract class sprgtc implements sproc {
   public sprsc spr_u203C_;
   public int spr_u201D_;
   public Vector spr_u2031_;

   @Override
   public void spr_u2585_/* $VF was: spr▅ */() throws IOException {
      if (this.spr_u2581__uFEFF__u2014_/* $VF was: spr▁﻿— */()) {
         throw new spryad((short)10);
      }
   }

   @Override
   public byte[] spr_u25A1__uFEFF__u2014_/* $VF was: spr□﻿— */() throws IOException {
      if (this.spr_u2581__uFEFF__u2014_/* $VF was: spr▁﻿— */()) {
         throw new spryad((short)80);
      } else {
         return null;
      }
   }

   @Override
   public void spr_u2591_/* $VF was: spr░ */(sprbbd sprbbd) throws IOException {
      if (this.spr_u2031_ == null) {
      }
   }

   @Override
   public void spr_u252C_/* $VF was: spr┬ */() throws IOException {
   }

   @Override
   public void spr_u3027_(sprsj sprsj) throws IOException {
      this.spr_u2591_/* $VF was: spr░ */(sprsj.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */());
   }

   @Override
   public void spr_u2534__uFEFF__u2014_/* $VF was: spr┴﻿— */(InputStream inputstream) throws IOException {
      if (!this.spr_u2581__uFEFF__u2014_/* $VF was: spr▁﻿— */()) {
         throw new spryad((short)10);
      }
   }

   @Override
   public boolean spr_u2581__uFEFF__u2014_/* $VF was: spr▁﻿— */() {
      return false;
   }

   @Override
   public void spr_u2594_/* $VF was: spr▔ */(InputStream inputstream) throws IOException {
      throw new spryad((short)80);
   }

   @Override
   public void spr_u2447__uFEFF__u2014_/* $VF was: spr⑇﻿— */(sprbbd sprbbd) throws IOException {
   }

   @Override
   public void spr_u252F_/* $VF was: spr┯ */(sprsc sprsc) {
      sprpxc sprpxc;
      if (sprzsc.spr_u2444__u2023_/* $VF was: spr⑄‣ */(sprpxc = (this.spr_u203C_ = sprsc).spr_u2593_/* $VF was: spr▓ */())) {
         if (this.spr_u2031_ == null) {
            switch (this.spr_u201D_) {
               case 1:
               case 5:
               case 9:
               case 15:
               case 18:
               case 19:
               case 23:

                  this.spr_u2031_ = sprzsc.spr_u258A__u2023_/* $VF was: spr▊‣ */();
                  return;
               case 2:
               case 4:
               case 6:
               case 8:
               case 10:
               case 11:
               case 12:
               case 20:
               default:
                  throw new IllegalStateException(sprbki.spr_u2156__u201C_/* $VF was: spr⅖“ */("v(p3s6l4w#gfh#zff>`.b(d##'o!l4j2k+"));
               case 3:
               case 7:
               case 22:
                  this.spr_u2031_ = sprzsc.spr_u2534__u2023_/* $VF was: spr┴‣ */();
                  return;
               case 13:
               case 14:
               case 21:
               case 24:
                  return;
               case 16:
               case 17:
                  this.spr_u2031_ = sprzsc.spr_u2578__u2023_/* $VF was: spr╸‣ */();
                  return;
            }
         }
      } else if (this.spr_u2031_ != null) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"0!5>7% 5\u001a\",6+01$74\u001a0)6*#,%-<6q+>1q$=)>24!q#>7q"))
               .append(sprpxc)
               .toString()
         );
      }
   }

   public sprgtc(int i, Vector vector) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = vector;
   }
}
