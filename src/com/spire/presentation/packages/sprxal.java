package com.spire.presentation.packages;

public class sprxal implements sprmr {
   private int spr_u201C_;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private boolean spr_u203C_;
   private sprmr spr_u201D_;
   private int spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append(sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */(">!a\u000b\u007f>V>R(S")).toString();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      return this.spr_u203C_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   public sprxal(sprmr sprmr) {
      this.spr_u201D_ = sprmr;
      this.spr_u201C_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte2 = new byte[this.spr_u201C_];
      boolean flag2 = true;
      this.spr_u2020_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u201C_];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[this.spr_u201C_];
      boolean flag = true;
      this.spr_u2018_ = abyte;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
   }

   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u203C_ = (boolean)i;
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = 0;
      System.arraycopy(this.spr_u2020_, 0, this.spr_u2026_, 0, this.spr_u2026_.length);
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }


private /* synthetic */ int spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprddl, IllegalStateException {
        sprxal sprxal2;
        if (arg1 + this.spr_u201C_ > arg0.length) {
            throw new sprddl(spreah.spr_u2156__u201C_("\u001e2\u0007)\u0003|\u0015)\u0011:\u0012.W(\u00183W/\u001f3\u0005("));
        }
        if (arg3 + this.spr_u201C_ > arg2.length) {
            throw new sprwjl(sprdfq.spr_u2156__u201C_("~\u001be\u001ed\u001a1\fd\bw\u000bcNe\u0001~Nb\u0006~\u001ce"));
        }
        sprxal sprxal3 = this;
        if (sprxal3.spr_u2031_ > sprxal3.spr_u201C_) {
            byte by;
            sprxal sprxal4 = this;
            sprxal4.spr_u2026_[this.spr_u201C_ - 2] = by = arg0[arg1];
            sprxal sprxal5 = this;
            arg2[arg3] = sprxal5.spr_u257E__uFE3C_(by, sprxal5.spr_u201C_ - 2);
            by = arg0[arg1 + 1];
            sprxal sprxal6 = this;
            sprxal6.spr_u2026_[sprxal6.spr_u201C_ - 1] = by;
            sprxal sprxal7 = this;
            arg2[arg3 + 1] = sprxal7.spr_u257E__uFE3C_(by, sprxal7.spr_u201C_ - 1);
            sprxal4.spr_u201D_.spr_u2543_(this.spr_u2026_, 0, this.spr_u2018_, 0);
            int n = 2;
            int n2 = n;
            while (n2 < this.spr_u201C_) {
                this.spr_u2026_[n - 2] = by = arg0[arg1 + n];
                int n3 = arg3 + n;
                byte by2 = this.spr_u257E__uFE3C_(by, n - 2);
                arg2[n3] = by2;
                n2 = ++n;
            }
        } else {
            if (this.spr_u2031_ == 0) {
                sprxal sprxal8 = this;
                sprxal8.spr_u201D_.spr_u2543_(sprxal8.spr_u2026_, 0, this.spr_u2018_, 0);
                int n = 0;
                int n4 = n;
                while (true) {
                    if (n4 >= this.spr_u201C_) {
                        sprxal sprxal9 = this;
                        sprxal2 = sprxal9;
                        sprxal9.spr_u2031_ += this.spr_u201C_;
                        return sprxal2.spr_u201C_;
                    }
                    int n5 = n;
                    this.spr_u2026_[n5] = arg0[arg1 + n5];
                    int n6 = arg3 + n;
                    byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
                    arg2[n6] = by;
                    n4 = ++n;
                }
            }
            sprxal sprxal10 = this;
            if (sprxal10.spr_u2031_ == sprxal10.spr_u201C_) {
                sprxal sprxal11 = this;
                sprxal11.spr_u201D_.spr_u2543_(sprxal11.spr_u2026_, 0, this.spr_u2018_, 0);
                byte by = arg0[arg1];
                byte by3 = arg0[arg1 + 1];
                int n = arg3;
                arg2[n] = this.spr_u257E__uFE3C_(by, 0);
                sprxal sprxal12 = this;
                arg2[n + 1] = sprxal12.spr_u257E__uFE3C_(by3, 1);
                sprxal sprxal13 = this;
                System.arraycopy(sprxal13.spr_u2026_, 2, this.spr_u2026_, 0, this.spr_u201C_ - 2);
                sprxal sprxal14 = this;
                sprxal13.spr_u2026_[sprxal14.spr_u201C_ - 2] = by;
                sprxal14.spr_u2026_[this.spr_u201C_ - 1] = by3;
                sprxal12.spr_u201D_.spr_u2543_(this.spr_u2026_, 0, this.spr_u2018_, 0);
                int n7 = 2;
                int n8 = n7;
                while (n8 < this.spr_u201C_) {
                    byte by4;
                    this.spr_u2026_[n7 - 2] = by4 = arg0[arg1 + n7];
                    int n9 = arg3 + n7;
                    byte by5 = this.spr_u257E__uFE3C_(by4, n7 - 2);
                    arg2[n9] = by5;
                    n8 = ++n7;
                }
                this.spr_u2031_ += this.spr_u201C_;
            }
        }
        sprxal2 = this;
        return sprxal2.spr_u201C_;
    }

private /* synthetic */ int spr_u2501__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws sprddl, IllegalStateException {
        sprxal sprxal2;
        if (arg1 + this.spr_u201C_ > arg0.length) {
            throw new sprddl(spreah.spr_u2156__u201C_("\u001e2\u0007)\u0003|\u0015)\u0011:\u0012.W(\u00183W/\u001f3\u0005("));
        }
        if (arg3 + this.spr_u201C_ > arg2.length) {
            throw new sprwjl(sprdfq.spr_u2156__u201C_("~\u001be\u001ed\u001a1\fd\bw\u000bcNe\u0001~Nb\u0006~\u001ce"));
        }
        sprxal sprxal3 = this;
        if (sprxal3.spr_u2031_ > sprxal3.spr_u201C_) {
            sprxal sprxal4 = this;
            sprxal sprxal5 = this;
            sprxal4.spr_u2026_[sprxal4.spr_u201C_ - 2] = arg2[arg3] = sprxal5.spr_u257E__uFE3C_(arg0[arg1], sprxal5.spr_u201C_ - 2);
            sprxal sprxal6 = this;
            sprxal sprxal7 = this;
            byte by = sprxal7.spr_u257E__uFE3C_(arg0[arg1 + 1], sprxal7.spr_u201C_ - 1);
            arg2[arg3 + 1] = by;
            sprxal6.spr_u2026_[sprxal6.spr_u201C_ - 1] = by;
            sprxal sprxal8 = this;
            sprxal8.spr_u201D_.spr_u2543_(sprxal8.spr_u2026_, 0, this.spr_u2018_, 0);
            int n = 2;
            int n2 = n;
            while (n2 < this.spr_u201C_) {
                int n3 = n - 2;
                byte by2 = this.spr_u257E__uFE3C_(arg0[arg1 + n], n - 2);
                arg2[arg3 + n] = by2;
                this.spr_u2026_[n3] = by2;
                n2 = ++n;
            }
        } else {
            if (this.spr_u2031_ == 0) {
                sprxal sprxal9 = this;
                sprxal9.spr_u201D_.spr_u2543_(sprxal9.spr_u2026_, 0, this.spr_u2018_, 0);
                int n = 0;
                int n4 = n;
                while (true) {
                    if (n4 >= this.spr_u201C_) {
                        sprxal sprxal10 = this;
                        sprxal2 = sprxal10;
                        sprxal10.spr_u2031_ += this.spr_u201C_;
                        return sprxal2.spr_u201C_;
                    }
                    int n5 = n;
                    byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n);
                    arg2[arg3 + n5] = by;
                    this.spr_u2026_[n5] = by;
                    n4 = ++n;
                }
            }
            sprxal sprxal11 = this;
            if (sprxal11.spr_u2031_ == sprxal11.spr_u201C_) {
                sprxal sprxal12 = this;
                sprxal12.spr_u201D_.spr_u2543_(sprxal12.spr_u2026_, 0, this.spr_u2018_, 0);
                sprxal sprxal13 = this;
                arg2[arg3] = this.spr_u257E__uFE3C_(arg0[arg1], 0);
                arg2[arg3 + 1] = this.spr_u257E__uFE3C_(arg0[arg1 + 1], 1);
                System.arraycopy(sprxal13.spr_u2026_, 2, this.spr_u2026_, 0, this.spr_u201C_ - 2);
                sprxal sprxal14 = this;
                System.arraycopy(arg2, arg3, sprxal14.spr_u2026_, sprxal14.spr_u201C_ - 2, 2);
                sprxal13.spr_u201D_.spr_u2543_(this.spr_u2026_, 0, this.spr_u2018_, 0);
                int n = 2;
                int n6 = n;
                while (n6 < this.spr_u201C_) {
                    int n7 = n - 2;
                    byte by = this.spr_u257E__uFE3C_(arg0[arg1 + n], n - 2);
                    arg2[arg3 + n] = by;
                    this.spr_u2026_[n7] = by;
                    n6 = ++n;
                }
                this.spr_u2031_ += this.spr_u201C_;
            }
        }
        sprxal2 = this;
        return sprxal2.spr_u201C_;
    }



    private /* synthetic */ byte spr_u257E__uFE3C_(byte arg0, int arg1) {
        return (byte)(this.spr_u2018_[arg1] ^ arg0);
    }
}
