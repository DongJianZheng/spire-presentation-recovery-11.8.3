package com.spire.presentation.packages;


import com.spire.presentation.packages.sprayca;
import com.spire.presentation.packages.sprdjfa;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprjdfa;
import com.spire.presentation.packages.sprkfz;
import com.spire.presentation.packages.sprraia;
public final class sprlifa {
   public int spr_u2021_;
   public sprdjfa spr_u2022_;
   private int spr_u00AE_ = 6;
   public int spr_u00A9_;
   public int spr_u2019_;
   public long spr_u00B6_;
   public byte[] spr_u201C_;
   public int spr_u2018_ = 15;
   public long spr_u2020_;
   public int spr_u2026_;
   public byte[] spr_u203C_;
   private long spr_u201D_;
   public int spr_u2031_;

   public long spr_u2504__u2503_/* $VF was: spr┄┃ */() {
      return this.spr_u201D_;
   }

   public sprlifa() {
      this.spr_u2019_ = 0;
      if (this.spr_u2582__u2503_/* $VF was: spr▂┃ */() != 0) {
         throw new spreica(sprkfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bD5[*N+X7Y\u001dS;N(_1D6\u0011xh9E6D,\u000b1E1_1J4B\"NxM7YxO=M4J,Nv"));
      }
   }

   public int spr_u2157__u2536_/* $VF was: spr⅗┶ */(boolean i) {
      if (this.spr_u2022_ == null) {
         throw new spreica(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("O9a&~3\u007f%c$I.o3|\"e9bl,\u0018cvH3j:m\"iv_\"m\"iw"));
      } else {
         return this.spr_u2022_.spr_u2157__u2536_/* $VF was: spr⅗┶ */((boolean)i);
      }
   }

   public int spr_u222B__u2504_/* $VF was: spr∫┄ */() {
      if (this.spr_u2022_ == null) {
         throw new spreica(sprkfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h7F(Y=X+D*n H=[,B7Eb\u000b\u0016Dxo=M4J,Nxx,J,Ny"));
      }

      int i = this.spr_u2022_.spr_u2502__u00AE_/* $VF was: spr│® */();
      this.spr_u2022_ = null;
      return i;
   }

   public void spr_u258D__u2018__uFEFF__u2014_/* $VF was: spr▍‘﻿— */(int i) {
      this.spr_u00AE_ = i;
   }

   public void spr_u250B__u2504_/* $VF was: spr┋┄ */() {
      int i = this.spr_u2022_.spr_u224C_;
      if (this.spr_u2022_.spr_u224C_ > this.spr_u00A9_) {
         i = this.spr_u00A9_;
      }

      if (i != 0) {
         if (this.spr_u2022_.spr_u2510_.length > this.spr_u2022_.spr_u06E9_
            && this.spr_u201C_.length > this.spr_u2026_
            && this.spr_u2022_.spr_u2510_.length >= this.spr_u2022_.spr_u06E9_ + i
            && this.spr_u201C_.length >= this.spr_u2026_ + i) {
            System.arraycopy(this.spr_u2022_.spr_u2510_, this.spr_u2022_.spr_u06E9_, this.spr_u201C_, this.spr_u2026_, i);
            this.spr_u2026_ += i;
            this.spr_u2022_.spr_u06E9_ += i;
            this.spr_u2020_ += i;
            this.spr_u00A9_ -= i;
            this.spr_u2022_.spr_u224C_ -= i;
            if (this.spr_u2022_.spr_u224C_ == 0) {
               this.spr_u2022_.spr_u06E9_ = 0;
            }
         } else {
            String s = sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "O9a&~3\u007f%c$I.o3|\"e9bl,\u001fb m:e2,\u0005x7x3\"v$&i8h?b1\"\u001ai8k\"dkwfqz,&i8h?b1O9y8xkwgq\u007f"
            );
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2022_.spr_u2510_.length);
            aobject[1] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2022_.spr_u224C_);
            throw new spreica(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }
      }
   }

   public int spr_u2538__u2158_/* $VF was: spr┸⅘ */(byte[] abyte, int i, int j) {
      int k = this.spr_u2031_;
      if (this.spr_u2031_ > j) {
         k = j;
      }

      if (k == 0) {
         return 0;
      }

      this.spr_u2031_ -= k;
      if (this.spr_u2022_.spr_u2587__u2505_/* $VF was: spr▇┅ */()) {
         this.spr_u233A__u2018__uFEFF__u2014_/* $VF was: spr⌺‘﻿— */(
            sprjdfa.spr_u222C__u2505_/* $VF was: spr∬┅ */(this.spr_u2504__u2503_/* $VF was: spr┄┃ */() & 4294967295L, this.spr_u203C_, this.spr_u2021_, k) & 4294967295L
         );
      }

      System.arraycopy(this.spr_u203C_, this.spr_u2021_, abyte, i, k);
      this.spr_u2021_ += k;
      this.spr_u00B6_ += k;
      return k;
   }

   public int spr_u215F__u2503_/* $VF was: spr⅟┃ */(int i) {
      this.spr_u258D__u2018__uFEFF__u2014_/* $VF was: spr▍‘﻿— */(i);
      return this.spr_u2514__u2503_/* $VF was: spr└┃ */(true);
   }

   public void spr_u233A__u2018__uFEFF__u2014_/* $VF was: spr⌺‘﻿— */(long i) {
      this.spr_u201D_ = i;
   }

   public void spr_u2516__u2503_/* $VF was: spr┖┃ */() {
      if (this.spr_u2022_ == null) {
         throw new spreica(sprkfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("h7F(Y=X+D*n H=[,B7Eb\u000b\u0016Dxo=M4J,Nxx,J,Ny"));
      }

      this.spr_u2022_.spr_u2504_/* $VF was: spr┄ */();
   }

   public int spr_u252A__u2018__uFEFF__u2014_/* $VF was: spr┪‘﻿— */() {
      return this.spr_u00AE_;
   }

   public int spr_u251A__u2503_/* $VF was: spr┚┃ */(int i, boolean j) {
      this.spr_u258D__u2018__uFEFF__u2014_/* $VF was: spr▍‘﻿— */(i);
      return this.spr_u2514__u2503_/* $VF was: spr└┃ */((boolean)j);
   }

   private /* synthetic */ int spr_u2514__u2503_(boolean arg0) {
        this.spr_u2022_ = new sprdjfa();
        this.spr_u2022_.spr_u2595__u2505_(arg0);
        sprlifa sprlifa2 = this;
        return this.spr_u2022_.spr_u222E__u2018__uFEFF__u2014_(sprlifa2, sprlifa2.spr_u252A__u2018__uFEFF__u2014_());
    }

   private int spr_u2582__u2503_() {
      int recoveredValue0 = this.spr_u2514__u2503_((boolean)(true));
      return recoveredValue0;
   }
}
