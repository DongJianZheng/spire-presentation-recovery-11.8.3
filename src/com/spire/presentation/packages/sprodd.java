package com.spire.presentation.packages;

public class sprodd implements sprff {
   private sprff spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private boolean spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2018_ = 0;
      System.arraycopy(this.spr_u2031_, 0, this.spr_u2026_, 0, this.spr_u2026_.length);
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprodd(sprff sprff) {
      this.spr_u201C_ = sprff;
      this.spr_u2020_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte2 = new byte[this.spr_u2020_];
      boolean flag2 = true;
      this.spr_u2031_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u2020_];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u201C_.spr_u2589_/* $VF was: spr▉ */())
         .append(sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("{H$b:W\u0013W\u0017A\u0016"))
         .toString();
   }

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      return this.spr_u203C_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u203C_ = (boolean)i;
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201C_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201C_.spr_u257C_/* $VF was: spr╼ */();
   }


private /* synthetic */ int spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprjkd, IllegalStateException {
        sprodd sprodd2;
        if (arg1 + this.spr_u2020_ > arg0.length) {
            throw new sprjkd(sprqtha.spr_u2156__u201C_("n:w!ste!a2b&' h;''o;u "));
        }
        if (arg3 + this.spr_u2020_ > arg2.length) {
            throw new sprjkd(spreds.spr_u2156__u201C_("E\u0005^\u0000_\u0004\n\u0012_\u0016L\u0015XP^\u001fEPY\u0018E\u0002^"));
        }
        sprodd sprodd3 = this;
        if (sprodd3.spr_u2018_ > sprodd3.spr_u2020_) {
            byte by;
            sprodd sprodd4 = this;
            sprodd4.spr_u2026_[this.spr_u2020_ - 2] = by = arg0[arg1];
            sprodd sprodd5 = this;
            arg2[arg3] = sprodd5.spr_u257E__uFE3C_(by, sprodd5.spr_u2020_ - 2);
            by = arg0[arg1 + 1];
            sprodd sprodd6 = this;
            sprodd6.spr_u2026_[sprodd6.spr_u2020_ - 1] = by;
            sprodd sprodd7 = this;
            arg2[arg3 + 1] = sprodd7.spr_u257E__uFE3C_(by, sprodd7.spr_u2020_ - 1);
            sprodd4.spr_u201C_.spr_u2543_(this.spr_u2026_, 0, this.spr_u201D_, 0);
            int n = 2;
            int n2 = n;
            while (n2 < this.spr_u2020_) {
                this.spr_u2026_[n - 2] = by = arg0[arg1 + n];
                int n3 = arg3 + n;
                byte by2 = this.spr_u257E__uFE3C_(by, n - 2);
                arg2[n3] = by2;
                n2 = ++n;
            }
        } else {
            if (this.spr_u2018_ == 0) {
                sprodd sprodd8 = this;
                sprodd8.spr_u201C_.spr_u2543_(sprodd8.spr_u2026_, 0, this.spr_u201D_, 0);
                int n = 0;
                int n4 = n;
                while (true) {
                    if (n4 >= this.spr_u2020_) {
                        sprodd sprodd9 = this;
                        sprodd2 = sprodd9;
                        sprodd9.spr_u2018_ += this.spr_u2020_;
                        return sprodd2.spr_u2020_;
                    }
                    int n5 = n;
                    this.spr_u2026_[n5] = arg0[arg1 + n5];
                    int n6 = n;
                    byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n6);
                    arg2[n6] = by;
                    n4 = ++n;
                }
            }
            sprodd sprodd10 = this;
            if (sprodd10.spr_u2018_ == sprodd10.spr_u2020_) {
                sprodd sprodd11 = this;
                sprodd11.spr_u201C_.spr_u2543_(sprodd11.spr_u2026_, 0, this.spr_u201D_, 0);
                byte by = arg0[arg1];
                byte by3 = arg0[arg1 + 1];
                int n = arg3;
                arg2[n] = this.spr_u257E__uFE3C_(by, 0);
                sprodd sprodd12 = this;
                arg2[n + 1] = sprodd12.spr_u257E__uFE3C_(by3, 1);
                sprodd sprodd13 = this;
                System.arraycopy(sprodd13.spr_u2026_, 2, this.spr_u2026_, 0, this.spr_u2020_ - 2);
                sprodd sprodd14 = this;
                sprodd13.spr_u2026_[sprodd14.spr_u2020_ - 2] = by;
                sprodd14.spr_u2026_[this.spr_u2020_ - 1] = by3;
                sprodd12.spr_u201C_.spr_u2543_(this.spr_u2026_, 0, this.spr_u201D_, 0);
                int n7 = 2;
                int n8 = n7;
                while (n8 < this.spr_u2020_) {
                    byte by4;
                    this.spr_u2026_[n7 - 2] = by4 = arg0[arg1 + n7];
                    int n9 = arg3 + n7;
                    byte by5 = this.spr_u257E__uFE3C_(by4, n7 - 2);
                    arg2[n9] = by5;
                    n8 = ++n7;
                }
                this.spr_u2018_ += this.spr_u2020_;
            }
        }
        sprodd2 = this;
        return sprodd2.spr_u2020_;
    }

private /* synthetic */ int spr_u2501__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprjkd, IllegalStateException {
        sprodd sprodd2;
        if (arg1 + this.spr_u2020_ > arg0.length) {
            throw new sprjkd(spreds.spr_u2156__u201C_("\u0019D\u0000_\u0004\n\u0012_\u0016L\u0015XP^\u001fEPY\u0018E\u0002^"));
        }
        if (arg3 + this.spr_u2020_ > arg2.length) {
            throw new sprjkd(sprqtha.spr_u2156__u201C_(";r w!ste!a2b&' h;''o;u "));
        }
        sprodd sprodd3 = this;
        if (sprodd3.spr_u2018_ > sprodd3.spr_u2020_) {
            sprodd sprodd4 = this;
            sprodd sprodd5 = this;
            sprodd4.spr_u2026_[sprodd4.spr_u2020_ - 2] = arg2[arg3] = sprodd5.spr_u257E__uFE3C_(arg0[arg1], sprodd5.spr_u2020_ - 2);
            sprodd sprodd6 = this;
            sprodd sprodd7 = this;
            byte by = sprodd7.spr_u257E__uFE3C_(arg0[arg1 + 1], sprodd7.spr_u2020_ - 1);
            arg2[arg3 + 1] = by;
            sprodd6.spr_u2026_[sprodd6.spr_u2020_ - 1] = by;
            sprodd sprodd8 = this;
            sprodd8.spr_u201C_.spr_u2543_(sprodd8.spr_u2026_, 0, this.spr_u201D_, 0);
            int n = 2;
            int n2 = n;
            while (n2 < this.spr_u2020_) {
                int n3 = n - 2;
                byte by2 = this.spr_u257E__uFE3C_(arg0[arg1 + n], n - 2);
                arg2[arg3 + n] = by2;
                this.spr_u2026_[n3] = by2;
                n2 = ++n;
            }
        } else {
            if (this.spr_u2018_ == 0) {
                sprodd sprodd9 = this;
                sprodd9.spr_u201C_.spr_u2543_(sprodd9.spr_u2026_, 0, this.spr_u201D_, 0);
                int n = 0;
                int n4 = n;
                while (true) {
                    if (n4 >= this.spr_u2020_) {
                        sprodd sprodd10 = this;
                        sprodd2 = sprodd10;
                        sprodd10.spr_u2018_ += this.spr_u2020_;
                        return sprodd2.spr_u2020_;
                    }
                    int n5 = n;
                    byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
                    arg2[arg3 + n5] = by;
                    this.spr_u2026_[n5] = by;
                    n4 = ++n;
                }
            }
            sprodd sprodd11 = this;
            if (sprodd11.spr_u2018_ == sprodd11.spr_u2020_) {
                sprodd sprodd12 = this;
                sprodd12.spr_u201C_.spr_u2543_(sprodd12.spr_u2026_, 0, this.spr_u201D_, 0);
                sprodd sprodd13 = this;
                arg2[arg3] = this.spr_u257E__uFE3C_(arg0[arg1], 0);
                arg2[arg3 + 1] = this.spr_u257E__uFE3C_(arg0[arg1 + 1], 1);
                System.arraycopy(sprodd13.spr_u2026_, 2, this.spr_u2026_, 0, this.spr_u2020_ - 2);
                sprodd sprodd14 = this;
                System.arraycopy(arg2, arg3, sprodd14.spr_u2026_, sprodd14.spr_u2020_ - 2, 2);
                sprodd13.spr_u201C_.spr_u2543_(this.spr_u2026_, 0, this.spr_u201D_, 0);
                int n = 2;
                int n6 = n;
                while (n6 < this.spr_u2020_) {
                    int n7 = n - 2;
                    byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n - 2);
                    arg2[arg3 + n] = by;
                    this.spr_u2026_[n7] = by;
                    n6 = ++n;
                }
                this.spr_u2018_ += this.spr_u2020_;
            }
        }
        sprodd2 = this;
        return sprodd2.spr_u2020_;
    }



    private /* synthetic */ byte spr_u257E__uFE3C_(byte arg0, int arg1) {
        return (byte)(this.spr_u201D_[arg1] ^ arg0);
    }
}
