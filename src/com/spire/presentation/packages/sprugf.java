package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

public class sprugf implements Cloneable {
   public int spr_u224B_;
   public int spr_uFE34_;
   public int spr_u2042_;
   public int spr_u2030_;
   public int spr_uFE3C_;
   public int spr_u2023_;
   public byte[] spr_u2013_;
   public int spr_uFEFF__u2014_;
   public int spr_u00AC_;
   public int spr_uFE3B_;
   public int spr_u203B_;
   public boolean spr_u00A7_;
   public int spr_u2046_;
   public int spr_u2122_;
   public int spr_u2021_;
   public int spr_u2022_;
   public int spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public boolean spr_u2020_;
   public int spr_u2026_;
   public sprgf spr_u203C_;
   public boolean spr_u201D_;
   public int spr_u2031_;

   public sprugf(int i, int j, int k, int l, int i1, int j1, int k1, int l1, boolean i2, byte[] abyte, boolean j2, boolean k2, sprgf sprgf) {
      this.spr_u201C_ = i;
      this.spr_u00AE_ = j;
      this.spr_u2023_ = k;
      this.spr_u2019_ = i1;
      this.spr_u2031_ = l;
      this.spr_u2026_ = j1;
      this.spr_u203B_ = k1;
      this.spr_u00A9_ = l1;
      this.spr_u00A7_ = (boolean)i2;
      this.spr_u2013_ = abyte;
      this.spr_u2020_ = (boolean)j2;
      this.spr_u201D_ = (boolean)k2;
      this.spr_u224B_ = 0;
      this.spr_u203C_ = sprgf;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (this.getClass() != object.getClass()) {
         return false;
      }

      sprugf sprugf = (sprugf)object;
      if (this.spr_u201C_ != sprugf.spr_u201C_) {
         return false;
      }

      if (this.spr_u2022_ != sprugf.spr_u2022_) {
         return false;
      }

      if (this.spr_uFEFF__u2014_ != sprugf.spr_uFEFF__u2014_) {
         return false;
      }

      if (this.spr_u2026_ != sprugf.spr_u2026_) {
         return false;
      }

      if (this.spr_u2019_ != sprugf.spr_u2019_) {
         return false;
      }

      if (this.spr_u2023_ != sprugf.spr_u2023_) {
         return false;
      }

      if (this.spr_u2021_ != sprugf.spr_u2021_) {
         return false;
      }

      if (this.spr_u2042_ != sprugf.spr_u2042_) {
         return false;
      }

      if (this.spr_u00B6_ != sprugf.spr_u00B6_) {
         return false;
      }

      if (this.spr_u2046_ != sprugf.spr_u2046_) {
         return false;
      }

      if (this.spr_u2031_ != sprugf.spr_u2031_) {
         return false;
      }

      if (this.spr_uFE34_ != sprugf.spr_uFE34_) {
         return false;
      }

      if (this.spr_uFE3C_ != sprugf.spr_uFE3C_) {
         return false;
      }

      if (this.spr_u2030_ != sprugf.spr_u2030_) {
         return false;
      }

      if (this.spr_uFE3B_ != sprugf.spr_uFE3B_) {
         return false;
      }

      if (this.spr_u201D_ != sprugf.spr_u201D_) {
         return false;
      }

      if (this.spr_u203C_ == null) {
         if (sprugf.spr_u203C_ != null) {
            return false;
         }
      } else if (!this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */().equals(sprugf.spr_u203C_.spr_u2589_/* $VF was: spr▉ */())) {
         return false;
      }

      if (this.spr_u00A7_ != sprugf.spr_u00A7_) {
         return false;
      } else if (this.spr_u2122_ != sprugf.spr_u2122_) {
         return false;
      } else if (this.spr_u2018_ != sprugf.spr_u2018_) {
         return false;
      } else if (this.spr_u00A9_ != sprugf.spr_u00A9_) {
         return false;
      } else if (this.spr_u203B_ != sprugf.spr_u203B_) {
         return false;
      } else if (!Arrays.equals(this.spr_u2013_, sprugf.spr_u2013_)) {
         return false;
      } else if (this.spr_u00AC_ != sprugf.spr_u00AC_) {
         return false;
      } else if (this.spr_u224B_ != sprugf.spr_u224B_) {
         return false;
      } else {
         return this.spr_u00AE_ != sprugf.spr_u00AE_ ? false : this.spr_u2020_ == sprugf.spr_u2020_;
      }
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder(
         new StringBuilder()
            .insert(0, sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00015')=+02+5\u0014:6:)>0>6(l\u0015y"))
            .append(this.spr_u201C_)
            .append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("VeK"))
            .append(this.spr_u00AE_)
            .toString()
      );
      StringBuilder stringbuilder1;
      if (this.spr_u224B_ == 0) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("{44(\"\u0010\"4>y\b\r\u0016\u0014\u0017\u0001{ =y") + this.spr_u2023_);
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(
            new StringBuilder()
               .insert(0, sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0006{\u001am\"m\u0006qKD$[2A5@Vp\u0010%K"))
               .append(this.spr_u2021_)
               .append(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("d?\"iy"))
               .append(this.spr_u2042_)
               .append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vp\u0010'K"))
               .append(this.spr_u00B6_)
               .toString()
         );
      }

      stringbuilder1.append(
         new StringBuilder()
            .insert(0, sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("d?)ky"))
            .append(this.spr_u2031_)
            .append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0012vK"))
            .append(this.spr_u2019_)
            .append(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("d8y"))
            .append(this.spr_u2026_)
            .append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vy\u001fz5u\u001ax\u0005FK"))
            .append(this.spr_u203B_)
            .append(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("{)2*\u0018%7((\t:70y"))
            .append(this.spr_u00A9_)
            .append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u001eu\u0005|%q\u0013pK"))
            .append(this.spr_u00A7_)
            .append(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("d3%(,\u001a(<y"))
            .append(this.spr_u203C_)
            .append(sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("V{\u001fpK"))
            .append(Arrays.toString(this.spr_u2013_))
            .append(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("{7+%)7>y"))
            .append(this.spr_u2020_)
            .append(")")
            .toString()
      );
      return stringbuilder.toString();
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u201C_;
      i = 31 * i + this.spr_u2022_;
      i = 31 * i + this.spr_uFEFF__u2014_;
      i = 31 * i + this.spr_u2026_;
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + this.spr_u2023_;
      i = 31 * i + this.spr_u2021_;
      i = 31 * i + this.spr_u2042_;
      i = 31 * i + this.spr_u00B6_;
      i = 31 * i + this.spr_u2046_;
      i = 31 * i + this.spr_u2031_;
      i = 31 * i + this.spr_uFE34_;
      i = 31 * i + this.spr_uFE3C_;
      i = 31 * i + this.spr_u2030_;
      i = 31 * i + this.spr_uFE3B_;
      i = 31 * i + (this.spr_u201D_ ? 1231 : 1237);
      i = 31 * i + (this.spr_u203C_ == null ? 0 : this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */().hashCode());
      i = 31 * i + (this.spr_u00A7_ ? 1231 : 1237);
      i = 31 * i + this.spr_u2122_;
      i = 31 * i + this.spr_u2018_;
      i = 31 * i + this.spr_u00A9_;
      i = 31 * i + this.spr_u203B_;
      i = 31 * i + Arrays.hashCode(this.spr_u2013_);
      i = 31 * i + this.spr_u00AC_;
      i = 31 * i + this.spr_u224B_;
      i = 31 * i + this.spr_u00AE_;
      return 31 * i + (this.spr_u2020_ ? 1231 : 1237);
   }

   public int spr_u2021__u203B_/* $VF was: spr‡※ */() {
      return this.spr_u2018_;
   }

   public sprugf(int i, int j, int k, int l, int i1, int j1, int k1, int l1, int i2, int j2, boolean k2, byte[] abyte, boolean l2, boolean i3, sprgf sprgf) {
      this.spr_u201C_ = i;
      this.spr_u00AE_ = j;
      this.spr_u2021_ = k;
      this.spr_u2042_ = l;
      this.spr_u00B6_ = i1;
      this.spr_u2019_ = k1;
      this.spr_u2031_ = j1;
      this.spr_u2026_ = l1;
      this.spr_u203B_ = i2;
      this.spr_u00A9_ = j2;
      this.spr_u00A7_ = (boolean)k2;
      this.spr_u2013_ = abyte;
      this.spr_u2020_ = (boolean)l2;
      this.spr_u201D_ = (boolean)i3;
      this.spr_u224B_ = 1;
      this.spr_u203C_ = sprgf;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public sprugf spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      return this.spr_u224B_ == 0
         ? new sprugf(
            this.spr_u201C_,
            this.spr_u00AE_,
            this.spr_u2023_,
            this.spr_u2031_,
            this.spr_u2019_,
            this.spr_u2026_,
            this.spr_u203B_,
            this.spr_u00A9_,
            this.spr_u00A7_,
            this.spr_u2013_,
            this.spr_u2020_,
            this.spr_u201D_,
            sprkkk.spr_u258C__u2446_/* $VF was: spr▌⑆ */(this.spr_u203C_)
         )
         : new sprugf(
            this.spr_u201C_,
            this.spr_u00AE_,
            this.spr_u2021_,
            this.spr_u2042_,
            this.spr_u00B6_,
            this.spr_u2031_,
            this.spr_u2019_,
            this.spr_u2026_,
            this.spr_u203B_,
            this.spr_u00A9_,
            this.spr_u00A7_,
            this.spr_u2013_,
            this.spr_u2020_,
            this.spr_u201D_,
            sprkkk.spr_u258C__u2446_/* $VF was: spr▌⑆ */(this.spr_u203C_)
         );
   }

   public sprugf(InputStream inputstream) throws IOException {
      DataInputStream datainputstream;
      this.spr_u201C_ = (datainputstream = new DataInputStream(inputstream)).readInt();
      this.spr_u00AE_ = datainputstream.readInt();
      this.spr_u2023_ = datainputstream.readInt();
      this.spr_u2021_ = datainputstream.readInt();
      this.spr_u2042_ = datainputstream.readInt();
      this.spr_u00B6_ = datainputstream.readInt();
      this.spr_u2019_ = datainputstream.readInt();
      this.spr_u2031_ = datainputstream.readInt();
      this.spr_u2026_ = datainputstream.readInt();
      this.spr_u203B_ = datainputstream.readInt();
      this.spr_u00A9_ = datainputstream.readInt();
      this.spr_u00A7_ = datainputstream.readBoolean();
      byte[] abyte = new byte[3];
      boolean flag = true;
      this.spr_u2013_ = abyte;
      datainputstream.read(this.spr_u2013_);
      this.spr_u2020_ = datainputstream.readBoolean();
      this.spr_u201D_ = datainputstream.readBoolean();
      this.spr_u224B_ = datainputstream.read();
      String s = datainputstream.readUTF();
      sprugf sprugf;
      if ("SHA-512".equals(s)) {
         sprugf = this;
         this.spr_u203C_ = new sprocl();
      } else {
         if ("SHA-256".equals(s)) {
            this.spr_u203C_ = new sprohl();
         }

         sprugf = this;
      }

      sprugf.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      dataoutputstream.writeInt(this.spr_u201C_);
      dataoutputstream.writeInt(this.spr_u00AE_);
      dataoutputstream.writeInt(this.spr_u2023_);
      dataoutputstream.writeInt(this.spr_u2021_);
      dataoutputstream.writeInt(this.spr_u2042_);
      dataoutputstream.writeInt(this.spr_u00B6_);
      dataoutputstream.writeInt(this.spr_u2019_);
      dataoutputstream.writeInt(this.spr_u2031_);
      dataoutputstream.writeInt(this.spr_u2026_);
      dataoutputstream.writeInt(this.spr_u203B_);
      dataoutputstream.writeInt(this.spr_u00A9_);
      dataoutputstream.writeBoolean(this.spr_u00A7_);
      dataoutputstream.write(this.spr_u2013_);
      dataoutputstream.writeBoolean(this.spr_u2020_);
      dataoutputstream.writeBoolean(this.spr_u201D_);
      dataoutputstream.write(this.spr_u224B_);
      dataoutputstream.writeUTF(this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */());
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sprugf sprugf2 = this;
           sprugf sprugf3 = this;
           sprugf3.spr_uFE34_ = sprugf3.spr_u2023_;
           sprugf3.spr_uFE3C_ = sprugf3.spr_u2021_;
           sprugf3.spr_u2030_ = sprugf3.spr_u2042_;
           sprugf3.spr_uFE3B_ = sprugf3.spr_u00B6_;
           this.spr_u2046_ = this.spr_u201C_ / 3;
           this.spr_u2122_ = 1;
           this.spr_u2018_ = sprugf2.spr_u201C_ * 3 / 2 / 8 - this.spr_u2122_ - this.spr_u2019_ / 8 - 1;
           sprugf2.spr_u2022_ = (sprugf2.spr_u201C_ * 3 / 2 + 7) / 8 * 8 + 1;
           sprugf2.spr_uFEFF__u2014_ = sprugf2.spr_u201C_ - 1;
           sprugf2.spr_u00AC_ = sprugf2.spr_u2019_;
       }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprugf recoveredValue0 = ((com.spire.presentation.packages.sprugf)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
