package com.spire.presentation.packages;

public class sprikd implements sprff {
   private sprff spr_u2019_;
   private boolean spr_u00B6_;
   private boolean spr_u201C_;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2019_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u00B6_
         ? new StringBuilder().insert(0, this.spr_u2019_.spr_u2589_/* $VF was: spr▉ */()).append(sprcmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZV2V6@7q\u001cr\u001dO#")).toString()
         : new StringBuilder().insert(0, this.spr_u2019_.spr_u2589_/* $VF was: spr▉ */()).append(sprkzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("c]\u000b]\u000fK\u000e")).toString();
   }

   public sprikd(sprff sprff, boolean i) {
      this.spr_u2019_ = sprff;
      this.spr_u00B6_ = (boolean)i;
      this.spr_u2026_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte3 = new byte[this.spr_u2026_];
      boolean flag3 = true;
      this.spr_u2018_ = abyte3;
      byte[] abyte2 = new byte[this.spr_u2026_];
      boolean flag2 = true;
      this.spr_u2031_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u2026_];
      boolean flag1 = true;
      this.spr_u203C_ = abyte1;
      byte[] abyte = new byte[this.spr_u2026_];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = this.spr_u201D_ = 0; j != this.spr_u2031_.length; j = ++i) {
         if (this.spr_u00B6_) {
            this.spr_u2031_[i] = 0;
         } else {
            this.spr_u2031_[i] = this.spr_u2018_[i];
         }
      }

      this.spr_u2019_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u201C_ = (boolean)i;
      if (!(sprt instanceof sprnjd)) {
         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2019_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
      } else {
         sprnjd sprnjd;
         byte[] abyte;
         if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2018_.length) {
            System.arraycopy(abyte, 0, this.spr_u2018_, this.spr_u2018_.length - abyte.length, abyte.length);

            int j;
            for (int k = j = 0; k < this.spr_u2018_.length - abyte.length; k = j) {
               this.spr_u2018_[j++] = 0;
            }
         } else {
            System.arraycopy(abyte, 0, this.spr_u2018_, 0, this.spr_u2018_.length);
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2019_.spr_u2510_/* $VF was: spr┐ */(true, sprnjd.spr_u25D1_/* $VF was: spr◑ */());
      }
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2019_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      if (this.spr_u00B6_) {
         return this.spr_u201C_ ? this.spr_u2339__uFE3C_/* $VF was: spr⌹︼ */(abyte, i, abyte1, j) : this.spr_u2590__uFE3B_/* $VF was: spr▐︻ */(abyte, i, abyte1, j);
      } else {
         return this.spr_u201C_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }
   }


private /* synthetic */ int spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprjkd, IllegalStateException {
        if (arg1 + this.spr_u2026_ > arg0.length) {
            throw new sprjkd(sprcmfa.spr_u2156__u201C_("o\u001bv\u0000rUd\u0000`\u0013c\u0007&\u0001i\u001a&\u0006n\u001at\u0001"));
        }
        if (arg3 + this.spr_u2026_ > arg2.length) {
            throw new sprjkd(sprkzn.spr_u2156__u201C_("#x8}9ylo9k*h>-8b#-?e#\u007f8"));
        }
        sprikd sprikd2 = this;
        sprikd2.spr_u2019_.spr_u2543_(sprikd2.spr_u2031_, 0, this.spr_u203C_, 0);
        int n = 0;
        int n2 = n;
        while (n2 < this.spr_u2026_) {
            int n3 = arg3 + n;
            byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
            arg2[n3] = by;
            n2 = ++n;
        }
        int n4 = n = 0;
        while (n4 < this.spr_u2026_) {
            int n5 = n++;
            this.spr_u2031_[n5] = arg0[arg1 + n5];
            n4 = n;
        }
        return this.spr_u2026_;
    }

private /* synthetic */ int spr_u2501__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprjkd, IllegalStateException {
        if (arg1 + this.spr_u2026_ > arg0.length) {
            throw new sprjkd(sprcmfa.spr_u2156__u201C_("o\u001bv\u0000rUd\u0000`\u0013c\u0007&\u0001i\u001a&\u0006n\u001at\u0001"));
        }
        if (arg3 + this.spr_u2026_ > arg2.length) {
            throw new sprjkd(sprkzn.spr_u2156__u201C_("#x8}9ylo9k*h>-8b#-?e#\u007f8"));
        }
        sprikd sprikd2 = this;
        sprikd2.spr_u2019_.spr_u2543_(sprikd2.spr_u2031_, 0, this.spr_u203C_, 0);
        int n = 0;
        int n2 = n;
        while (n2 < this.spr_u2026_) {
            int n3 = arg3 + n;
            byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
            arg2[n3] = by;
            n2 = ++n;
        }
        int n4 = n = 0;
        while (n4 < this.spr_u2026_) {
            int n5 = n++;
            this.spr_u2031_[n5] = arg2[arg3 + n5];
            n4 = n;
        }
        return this.spr_u2026_;
    }



    private /* synthetic */ int spr_u2590__uFE3B_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprjkd, IllegalStateException {
        if (arg1 + this.spr_u2026_ > arg0.length) {
            throw new sprjkd(sprcmfa.spr_u2156__u201C_("o\u001bv\u0000rUd\u0000`\u0013c\u0007&\u0001i\u001a&\u0006n\u001at\u0001"));
        }
        if (arg3 + this.spr_u2026_ > arg2.length) {
            throw new sprjkd(sprkzn.spr_u2156__u201C_("#x8}9ylo9k*h>-8b#-?e#\u007f8"));
        }
        if (this.spr_u201D_ == 0) {
            int n;
            int n2 = n = 0;
            while (n2 < this.spr_u2026_) {
                int n3 = n++;
                this.spr_u2031_[n3] = arg0[arg1 + n3];
                n2 = n;
            }
            sprikd sprikd2 = this;
            sprikd2.spr_u2019_.spr_u2543_(sprikd2.spr_u2031_, 0, this.spr_u203C_, 0);
            this.spr_u201D_ += this.spr_u2026_;
            return 0;
        }
        sprikd sprikd3 = this;
        if (sprikd3.spr_u201D_ == sprikd3.spr_u2026_) {
            sprikd sprikd4 = this;
            System.arraycopy(arg0, arg1, sprikd4.spr_u2020_, 0, this.spr_u2026_);
            sprikd sprikd5 = this;
            System.arraycopy(sprikd5.spr_u2031_, 2, this.spr_u2031_, 0, this.spr_u2026_ - 2);
            sprikd5.spr_u2031_[this.spr_u2026_ - 2] = this.spr_u2020_[0];
            sprikd4.spr_u2031_[this.spr_u2026_ - 1] = this.spr_u2020_[1];
            sprikd5.spr_u2019_.spr_u2543_(this.spr_u2031_, 0, this.spr_u203C_, 0);
            int n = 0;
            int n4 = n;
            while (n4 < this.spr_u2026_ - 2) {
                int n5 = arg3 + n;
                sprikd sprikd6 = this;
                byte by = sprikd6.spr_u257E__uFE3C_(sprikd6.spr_u2020_[n + 2], n);
                arg2[n5] = by;
                n4 = ++n;
            }
            sprikd sprikd7 = this;
            sprikd sprikd8 = this;
            System.arraycopy(sprikd7.spr_u2020_, 2, sprikd8.spr_u2031_, 0, this.spr_u2026_ - 2);
            sprikd8.spr_u201D_ += 2;
            return sprikd7.spr_u2026_ - 2;
        }
        sprikd sprikd9 = this;
        if (sprikd9.spr_u201D_ >= sprikd9.spr_u2026_ + 2) {
            System.arraycopy(arg0, arg1, this.spr_u2020_, 0, this.spr_u2026_);
            sprikd sprikd10 = this;
            arg2[arg3 + 0] = sprikd10.spr_u257E__uFE3C_(this.spr_u2020_[0], sprikd10.spr_u2026_ - 2);
            sprikd sprikd11 = this;
            arg2[arg3 + 1] = sprikd11.spr_u257E__uFE3C_(this.spr_u2020_[1], sprikd11.spr_u2026_ - 1);
            sprikd sprikd12 = this;
            System.arraycopy(this.spr_u2020_, 0, sprikd12.spr_u2031_, this.spr_u2026_ - 2, 2);
            sprikd12.spr_u2019_.spr_u2543_(this.spr_u2031_, 0, this.spr_u203C_, 0);
            int n = 0;
            int n6 = n;
            while (n6 < this.spr_u2026_ - 2) {
                int n7 = arg3 + n + 2;
                sprikd sprikd13 = this;
                byte by = sprikd13.spr_u257E__uFE3C_(sprikd13.spr_u2020_[n + 2], n);
                arg2[n7] = by;
                n6 = ++n;
            }
            System.arraycopy(this.spr_u2020_, 2, this.spr_u2031_, 0, this.spr_u2026_ - 2);
        }
        return this.spr_u2026_;
    }


    private /* synthetic */ byte spr_u257E__uFE3C_(byte arg0, int arg1) {
        return (byte)(this.spr_u203C_[arg1] ^ arg0);
    }


    private /* synthetic */ int spr_u2339__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprjkd, IllegalStateException {
        if (arg1 + this.spr_u2026_ > arg0.length) {
            throw new sprjkd(sprcmfa.spr_u2156__u201C_("o\u001bv\u0000rUd\u0000`\u0013c\u0007&\u0001i\u001a&\u0006n\u001at\u0001"));
        }
        if (this.spr_u201D_ == 0) {
            if (arg3 + 2 * this.spr_u2026_ + 2 > arg2.length) {
                throw new sprjkd(sprkzn.spr_u2156__u201C_("#x8}9ylo9k*h>-8b#-?e#\u007f8"));
            }
            sprikd sprikd2 = this;
            sprikd2.spr_u2019_.spr_u2543_(sprikd2.spr_u2031_, 0, this.spr_u203C_, 0);
            int n = 0;
            int n2 = n;
            while (n2 < this.spr_u2026_) {
                int n3 = arg3 + n;
                sprikd sprikd3 = this;
                byte by = sprikd3.spr_u257E__uFE3C_(sprikd3.spr_u2018_[n], n);
                arg2[n3] = by;
                n2 = ++n;
            }
            System.arraycopy(arg2, arg3, this.spr_u2031_, 0, this.spr_u2026_);
            sprikd sprikd4 = this;
            sprikd4.spr_u2019_.spr_u2543_(sprikd4.spr_u2031_, 0, this.spr_u203C_, 0);
            int n4 = arg3;
            sprikd sprikd5 = this;
            arg2[arg3 + this.spr_u2026_] = sprikd5.spr_u257E__uFE3C_(this.spr_u2018_[sprikd5.spr_u2026_ - 2], 0);
            sprikd sprikd6 = this;
            arg2[n4 + this.spr_u2026_ + 1] = sprikd6.spr_u257E__uFE3C_(this.spr_u2018_[sprikd6.spr_u2026_ - 1], 1);
            sprikd sprikd7 = this;
            System.arraycopy(arg2, n4 + 2, sprikd7.spr_u2031_, 0, this.spr_u2026_);
            sprikd7.spr_u2019_.spr_u2543_(this.spr_u2031_, 0, this.spr_u203C_, 0);
            n = 0;
            int n5 = n;
            while (n5 < this.spr_u2026_) {
                int n6 = arg3 + this.spr_u2026_ + 2 + n;
                byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
                arg2[n6] = by;
                n5 = ++n;
            }
            System.arraycopy(arg2, arg3 + this.spr_u2026_ + 2, this.spr_u2031_, 0, this.spr_u2026_);
            this.spr_u201D_ += 2 * this.spr_u2026_ + 2;
            return 2 * this.spr_u2026_ + 2;
        }
        sprikd sprikd8 = this;
        if (sprikd8.spr_u201D_ >= sprikd8.spr_u2026_ + 2) {
            if (arg3 + this.spr_u2026_ > arg2.length) {
                throw new sprjkd(sprcmfa.spr_u2156__u201C_("\u001as\u0001v\u0000rUd\u0000`\u0013c\u0007&\u0001i\u001a&\u0006n\u001at\u0001"));
            }
            sprikd sprikd9 = this;
            sprikd9.spr_u2019_.spr_u2543_(sprikd9.spr_u2031_, 0, this.spr_u203C_, 0);
            int n = 0;
            int n7 = n;
            while (n7 < this.spr_u2026_) {
                int n8 = arg3 + n;
                byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
                arg2[n8] = by;
                n7 = ++n;
            }
            System.arraycopy(arg2, arg3, this.spr_u2031_, 0, this.spr_u2026_);
        }
        return this.spr_u2026_;
    }
}
