package com.spire.presentation.packages;

public class sprpuk implements sprmr {
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   private sprmr spr_u2018_;
   private byte[] spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2026_
         ? new StringBuilder().insert(0, this.spr_u2018_.spr_u2589_/* $VF was: spr▉ */()).append(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018vpvt`uQ^R_oa")).toString()
         : new StringBuilder().insert(0, this.spr_u2018_.spr_u2589_/* $VF was: spr▉ */()).append(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0017]\u0017Y\u0001X")).toString();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      if (this.spr_u2026_) {
         return this.spr_u203C_ ? this.spr_u2339__uFE3C_/* $VF was: spr⌹︼ */(abyte, i, abyte1, j) : this.spr_u2590__uFE3B_/* $VF was: spr▐︻ */(abyte, i, abyte1, j);
      } else {
         return this.spr_u203C_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }
   }

   public sprpuk(sprmr sprmr, boolean i) {
      this.spr_u2018_ = sprmr;
      this.spr_u2026_ = (boolean)i;
      this.spr_u201D_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte3 = new byte[this.spr_u201D_];
      boolean flag3 = true;
      this.spr_u00B6_ = abyte3;
      byte[] abyte2 = new byte[this.spr_u201D_];
      boolean flag2 = true;
      this.spr_u201C_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u201D_];
      boolean flag1 = true;
      this.spr_u2020_ = abyte1;
      byte[] abyte = new byte[this.spr_u201D_];
      boolean flag = true;
      this.spr_u2019_ = abyte;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = this.spr_u2031_ = 0; j != this.spr_u201C_.length; j = ++i) {
         if (this.spr_u2026_) {
            this.spr_u201C_[i] = 0;
         } else {
            this.spr_u201C_[i] = this.spr_u00B6_[i];
         }
      }

      this.spr_u2018_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u203C_ = (boolean)i;
      if (!(sprbj instanceof sprkpk)) {
         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2018_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      } else {
         sprkpk sprkpk;
         byte[] abyte;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u00B6_.length) {
            System.arraycopy(abyte, 0, this.spr_u00B6_, this.spr_u00B6_.length - abyte.length, abyte.length);

            int j;
            for (int k = j = 0; k < this.spr_u00B6_.length - abyte.length; k = j) {
               this.spr_u00B6_[j++] = 0;
            }
         } else {
            System.arraycopy(abyte, 0, this.spr_u00B6_, 0, this.spr_u00B6_.length);
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2018_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
      }
   }


private /* synthetic */ int spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprddl, IllegalStateException {
        if (arg1 + this.spr_u201D_ > arg0.length) {
            throw new sprddl(sprywh.spr_u2156__u201C_(".t7o3:%o!|\"hgn(ugi/u5n"));
        }
        if (arg3 + this.spr_u201D_ > arg2.length) {
            throw new sprwjl(sprrgo.spr_u2156__u201C_("XSCVBR\u0017DB@QCE\u0006CIX\u0006DNXTC"));
        }
        sprpuk sprpuk2 = this;
        sprpuk2.spr_u2018_.spr_u2543_(sprpuk2.spr_u201C_, 0, this.spr_u2020_, 0);
        int n = 0;
        int n2 = n;
        while (n2 < this.spr_u201D_) {
            int n3 = arg3 + n;
            byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
            arg2[n3] = by;
            n2 = ++n;
        }
        int n4 = n = 0;
        while (n4 < this.spr_u201D_) {
            int n5 = n++;
            this.spr_u201C_[n5] = arg0[arg1 + n5];
            n4 = n;
        }
        return this.spr_u201D_;
    }

private /* synthetic */ int spr_u2501__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprddl, IllegalStateException {
        if (arg1 + this.spr_u201D_ > arg0.length) {
            throw new sprddl(sprrgo.spr_u2156__u201C_("OYVBR\u0017DB@QCE\u0006CIX\u0006DNXTC"));
        }
        if (arg3 + this.spr_u201D_ > arg2.length) {
            throw new sprwjl(sprywh.spr_u2156__u201C_("u2n7o3:%o!|\"hgn(ugi/u5n"));
        }
        sprpuk sprpuk2 = this;
        sprpuk2.spr_u2018_.spr_u2543_(sprpuk2.spr_u201C_, 0, this.spr_u2020_, 0);
        int n = 0;
        int n2 = n;
        while (n2 < this.spr_u201D_) {
            int n3 = arg3 + n;
            byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
            arg2[n3] = by;
            n2 = ++n;
        }
        int n4 = n = 0;
        while (n4 < this.spr_u201D_) {
            int n5 = n++;
            this.spr_u201C_[n5] = arg2[arg3 + n5];
            n4 = n;
        }
        return this.spr_u201D_;
    }



    private /* synthetic */ int spr_u2339__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprddl, IllegalStateException {
        if (arg1 + this.spr_u201D_ > arg0.length) {
            throw new sprddl(sprrgo.spr_u2156__u201C_("OYVBR\u0017DB@QCE\u0006CIX\u0006DNXTC"));
        }
        if (this.spr_u2031_ == 0) {
            if (arg3 + 2 * this.spr_u201D_ + 2 > arg2.length) {
                throw new sprwjl(sprywh.spr_u2156__u201C_("u2n7o3:%o!|\"hgn(ugi/u5n"));
            }
            sprpuk sprpuk2 = this;
            sprpuk2.spr_u2018_.spr_u2543_(sprpuk2.spr_u201C_, 0, this.spr_u2020_, 0);
            int n = 0;
            int n2 = n;
            while (n2 < this.spr_u201D_) {
                int n3 = arg3 + n;
                sprpuk sprpuk3 = this;
                byte by = sprpuk3.spr_u257E__uFE3C_(sprpuk3.spr_u00B6_[n], n);
                arg2[n3] = by;
                n2 = ++n;
            }
            System.arraycopy(arg2, arg3, this.spr_u201C_, 0, this.spr_u201D_);
            sprpuk sprpuk4 = this;
            sprpuk4.spr_u2018_.spr_u2543_(sprpuk4.spr_u201C_, 0, this.spr_u2020_, 0);
            int n4 = arg3;
            sprpuk sprpuk5 = this;
            arg2[arg3 + this.spr_u201D_] = sprpuk5.spr_u257E__uFE3C_(this.spr_u00B6_[sprpuk5.spr_u201D_ - 2], 0);
            sprpuk sprpuk6 = this;
            arg2[n4 + this.spr_u201D_ + 1] = sprpuk6.spr_u257E__uFE3C_(this.spr_u00B6_[sprpuk6.spr_u201D_ - 1], 1);
            sprpuk sprpuk7 = this;
            System.arraycopy(arg2, n4 + 2, sprpuk7.spr_u201C_, 0, this.spr_u201D_);
            sprpuk7.spr_u2018_.spr_u2543_(this.spr_u201C_, 0, this.spr_u2020_, 0);
            n = 0;
            int n5 = n;
            while (n5 < this.spr_u201D_) {
                int n6 = arg3 + this.spr_u201D_ + 2 + n;
                byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
                arg2[n6] = by;
                n5 = ++n;
            }
            System.arraycopy(arg2, arg3 + this.spr_u201D_ + 2, this.spr_u201C_, 0, this.spr_u201D_);
            this.spr_u2031_ += 2 * this.spr_u201D_ + 2;
            return 2 * this.spr_u201D_ + 2;
        }
        sprpuk sprpuk8 = this;
        if (sprpuk8.spr_u2031_ >= sprpuk8.spr_u201D_ + 2) {
            if (arg3 + this.spr_u201D_ > arg2.length) {
                throw new sprwjl(sprrgo.spr_u2156__u201C_("XSCVBR\u0017DB@QCE\u0006CIX\u0006DNXTC"));
            }
            sprpuk sprpuk9 = this;
            sprpuk9.spr_u2018_.spr_u2543_(sprpuk9.spr_u201C_, 0, this.spr_u2020_, 0);
            int n = 0;
            int n7 = n;
            while (n7 < this.spr_u201D_) {
                int n8 = arg3 + n;
                byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
                arg2[n8] = by;
                n7 = ++n;
            }
            System.arraycopy(arg2, arg3, this.spr_u201C_, 0, this.spr_u201D_);
        }
        return this.spr_u201D_;
    }


    private /* synthetic */ byte spr_u257E__uFE3C_(byte arg0, int arg1) {
        return (byte)(this.spr_u2020_[arg1] ^ arg0);
    }


    private /* synthetic */ int spr_u2590__uFE3B_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprddl, IllegalStateException {
        if (arg1 + this.spr_u201D_ > arg0.length) {
            throw new sprddl(sprywh.spr_u2156__u201C_(".t7o3:%o!|\"hgn(ugi/u5n"));
        }
        if (arg3 + this.spr_u201D_ > arg2.length) {
            throw new sprwjl(sprrgo.spr_u2156__u201C_("XSCVBR\u0017DB@QCE\u0006CIX\u0006DNXTC"));
        }
        if (this.spr_u2031_ == 0) {
            int n;
            int n2 = n = 0;
            while (n2 < this.spr_u201D_) {
                int n3 = n++;
                this.spr_u201C_[n3] = arg0[arg1 + n3];
                n2 = n;
            }
            sprpuk sprpuk2 = this;
            sprpuk2.spr_u2018_.spr_u2543_(sprpuk2.spr_u201C_, 0, this.spr_u2020_, 0);
            this.spr_u2031_ += this.spr_u201D_;
            return 0;
        }
        sprpuk sprpuk3 = this;
        if (sprpuk3.spr_u2031_ == sprpuk3.spr_u201D_) {
            sprpuk sprpuk4 = this;
            System.arraycopy(arg0, arg1, sprpuk4.spr_u2019_, 0, this.spr_u201D_);
            sprpuk sprpuk5 = this;
            System.arraycopy(sprpuk5.spr_u201C_, 2, this.spr_u201C_, 0, this.spr_u201D_ - 2);
            sprpuk5.spr_u201C_[this.spr_u201D_ - 2] = this.spr_u2019_[0];
            sprpuk4.spr_u201C_[this.spr_u201D_ - 1] = this.spr_u2019_[1];
            sprpuk5.spr_u2018_.spr_u2543_(this.spr_u201C_, 0, this.spr_u2020_, 0);
            int n = 0;
            int n4 = n;
            while (n4 < this.spr_u201D_ - 2) {
                int n5 = arg3 + n;
                sprpuk sprpuk6 = this;
                byte by = sprpuk6.spr_u257E__uFE3C_(sprpuk6.spr_u2019_[n + 2], n);
                arg2[n5] = by;
                n4 = ++n;
            }
            sprpuk sprpuk7 = this;
            sprpuk sprpuk8 = this;
            System.arraycopy(sprpuk7.spr_u2019_, 2, sprpuk8.spr_u201C_, 0, this.spr_u201D_ - 2);
            sprpuk8.spr_u2031_ += 2;
            return sprpuk7.spr_u201D_ - 2;
        }
        sprpuk sprpuk9 = this;
        if (sprpuk9.spr_u2031_ >= sprpuk9.spr_u201D_ + 2) {
            System.arraycopy(arg0, arg1, this.spr_u2019_, 0, this.spr_u201D_);
            sprpuk sprpuk10 = this;
            arg2[arg3 + 0] = sprpuk10.spr_u257E__uFE3C_(this.spr_u2019_[0], sprpuk10.spr_u201D_ - 2);
            sprpuk sprpuk11 = this;
            arg2[arg3 + 1] = sprpuk11.spr_u257E__uFE3C_(this.spr_u2019_[1], sprpuk11.spr_u201D_ - 1);
            sprpuk sprpuk12 = this;
            System.arraycopy(this.spr_u2019_, 0, sprpuk12.spr_u201C_, this.spr_u201D_ - 2, 2);
            sprpuk12.spr_u2018_.spr_u2543_(this.spr_u201C_, 0, this.spr_u2020_, 0);
            int n = 0;
            int n6 = n;
            while (n6 < this.spr_u201D_ - 2) {
                int n7 = arg3 + n + 2;
                sprpuk sprpuk13 = this;
                byte by = sprpuk13.spr_u257E__uFE3C_(sprpuk13.spr_u2019_[n + 2], n);
                arg2[n7] = by;
                n6 = ++n;
            }
            System.arraycopy(this.spr_u2019_, 2, this.spr_u201C_, 0, this.spr_u201D_ - 2);
        }
        return this.spr_u201D_;
    }
}
