package com.spire.presentation.packages;

public class sprhqk extends sprcvk implements sprfv {
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private sprmr spr_u2031_ = null;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u2020_, 0, this.spr_u201D_, 0, this.spr_u2020_.length);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2018_, (byte)0);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public static sprfv spr_u253E__u2447_/* $VF was: spr┾⑇ */(sprmr sprmr) {
      return new sprhqk(sprmr);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      boolean flag = this.spr_u2026_;
      this.spr_u2026_ = (boolean)i;
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length != this.spr_u203C_) {
            throw new IllegalArgumentException(sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("a.a4a!d){!|)g.(6m#|/z`e5{4(\"m`|(m`{!e%(,m.o4``i3(\"d/k+(3a:m"));
         }

         System.arraycopy(abyte, 0, this.spr_u2020_, 0, abyte.length);
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprkpk.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
            return;
         }

         if (flag != i) {
            throw new IllegalArgumentException(
               sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "A\u000eL\u0001M\u001b\u0002\fJ\u000eL\bGOG\u0001A\u001d[\u001fV\u0006L\b\u0002\u001cV\u000eV\n\u0002\u0018K\u001bJ\u0000W\u001b\u0002\u001fP\u0000T\u0006F\u0006L\b\u0002\u0004G\u0016\f"
               )
            );
         }
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprbj != null) {
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
            return;
         }

         if (flag != i) {
            throw new IllegalArgumentException(sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("k!f.g4(#`!f'm`m.k2q0|)f'(3|!|%(7a4`/}4(0z/~)l)f'(+m9&"));
         }
      }
   }

   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */()).append(sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("oK\u0002K")).toString();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      return this.spr_u2026_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   public sprhqk(sprmr sprmr) {
      this.spr_u2031_ = sprmr;
      this.spr_u203C_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte2 = new byte[this.spr_u203C_];
      boolean flag2 = true;
      this.spr_u2020_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u203C_];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2018_ = abyte;
   }


private /* synthetic */ int spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprddl, IllegalStateException {
        int n;
        if (arg1 + this.spr_u203C_ > arg0.length) {
            throw new sprddl(sprraz.spr_u2156__u201C_("\u0006L\u001fW\u001b\u0002\rW\tD\nPOV\u0000MOQ\u0007M\u001dV"));
        }
        System.arraycopy(arg0, arg1, this.spr_u2018_, 0, this.spr_u203C_);
        int n2 = this.spr_u2031_.spr_u2543_(arg0, arg1, arg2, arg3);
        int n3 = n = 0;
        while (n3 < this.spr_u203C_) {
            int n4 = arg3 + n;
            byte by = (byte)(arg2[n4] ^ this.spr_u201D_[n]);
            arg2[n4] = by;
            n3 = ++n;
        }
        sprhqk sprhqk2 = this;
        byte[] byArray = sprhqk2.spr_u201D_;
        sprhqk2.spr_u201D_ = sprhqk2.spr_u2018_;
        sprhqk2.spr_u2018_ = byArray;
        return n2;
    }

private /* synthetic */ int spr_u2501__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprddl, IllegalStateException {
        int n;
        if (arg1 + this.spr_u203C_ > arg0.length) {
            throw new sprddl(sprraz.spr_u2156__u201C_("\u0006L\u001fW\u001b\u0002\rW\tD\nPOV\u0000MOQ\u0007M\u001dV"));
        }
        int n2 = n = 0;
        while (n2 < this.spr_u203C_) {
            int n3 = n;
            byte by = (byte)(this.spr_u201D_[n3] ^ arg0[arg1 + n]);
            this.spr_u201D_[n3] = by;
            n2 = ++n;
        }
        sprhqk sprhqk2 = this;
        n = sprhqk2.spr_u2031_.spr_u2543_(sprhqk2.spr_u201D_, 0, arg2, arg3);
        System.arraycopy(arg2, arg3, this.spr_u201D_, 0, this.spr_u201D_.length);
        return n;
    }
}
