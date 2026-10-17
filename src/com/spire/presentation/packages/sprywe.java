package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;

public class sprywe implements Cloneable {
   public int spr_u2122_;
   public double spr_u2021_;
   public sprgf spr_u2022_;
   public int spr_u00AE_;
   public double spr_u00A9_;
   public int spr_u2019_;
   public double spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_ = 100;
   public int spr_u2026_;
   public int spr_u203C_;
   public double spr_u201D_;
   public int spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (!(object instanceof sprywe)) {
         return false;
      }

      sprywe sprywe = (sprywe)object;
      if (this.spr_u2031_ != sprywe.spr_u2031_) {
         return false;
      }

      if (this.spr_u00AE_ != sprywe.spr_u00AE_) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u201D_) != Double.doubleToLongBits(sprywe.spr_u201D_)) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u2021_) != Double.doubleToLongBits(sprywe.spr_u2021_)) {
         return false;
      }

      if (this.spr_u2122_ != sprywe.spr_u2122_) {
         return false;
      }

      if (this.spr_u2026_ != sprywe.spr_u2026_) {
         return false;
      }

      if (this.spr_u203C_ != sprywe.spr_u203C_) {
         return false;
      }

      if (this.spr_u2018_ != sprywe.spr_u2018_) {
         return false;
      }

      if (this.spr_u2019_ != sprywe.spr_u2019_) {
         return false;
      }

      if (this.spr_u2022_ == null) {
         if (sprywe.spr_u2022_ != null) {
            return false;
         }
      } else if (!this.spr_u2022_.spr_u2589_/* $VF was: spr▉ */().equals(sprywe.spr_u2022_.spr_u2589_/* $VF was: spr▉ */())) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u00A9_) != Double.doubleToLongBits(sprywe.spr_u00A9_)) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u00B6_) != Double.doubleToLongBits(sprywe.spr_u00B6_)) {
         return false;
      } else {
         return this.spr_u201C_ != sprywe.spr_u201C_ ? false : this.spr_u2020_ == sprywe.spr_u2020_;
      }
   }

   public sprywe(int i, int j, int k, int l, int i1, int j1, double d0, double d1, double d2, sprgf sprgf) {
      this.spr_u2122_ = 6;
      this.spr_u00AE_ = i;
      this.spr_u201C_ = j;
      this.spr_u203C_ = k;
      this.spr_u2018_ = l;
      this.spr_u2019_ = i1;
      this.spr_u2031_ = j1;
      this.spr_u201D_ = d0;
      this.spr_u00A9_ = d1;
      this.spr_u2022_ = sprgf;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public sprywe(InputStream inputstream) throws IOException {
      this.spr_u2122_ = 6;
      DataInputStream datainputstream;
      this.spr_u00AE_ = (datainputstream = new DataInputStream(inputstream)).readInt();
      this.spr_u201C_ = datainputstream.readInt();
      this.spr_u2026_ = datainputstream.readInt();
      this.spr_u203C_ = datainputstream.readInt();
      this.spr_u2018_ = datainputstream.readInt();
      this.spr_u2019_ = datainputstream.readInt();
      this.spr_u2031_ = datainputstream.readInt();
      this.spr_u201D_ = datainputstream.readDouble();
      this.spr_u00A9_ = datainputstream.readDouble();
      this.spr_u2020_ = datainputstream.readInt();
      this.spr_u2122_ = datainputstream.readInt();
      String s = datainputstream.readUTF();
      sprywe sprywe;
      if ("SHA-512".equals(s)) {
         sprywe = this;
         this.spr_u2022_ = new sprocl();
      } else {
         if ("SHA-256".equals(s)) {
            this.spr_u2022_ = new sprohl();
         }

         sprywe = this;
      }

      sprywe.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      dataoutputstream.writeInt(this.spr_u00AE_);
      dataoutputstream.writeInt(this.spr_u201C_);
      dataoutputstream.writeInt(this.spr_u2026_);
      dataoutputstream.writeInt(this.spr_u203C_);
      dataoutputstream.writeInt(this.spr_u2018_);
      dataoutputstream.writeInt(this.spr_u2019_);
      dataoutputstream.writeInt(this.spr_u2031_);
      dataoutputstream.writeDouble(this.spr_u201D_);
      dataoutputstream.writeDouble(this.spr_u00A9_);
      dataoutputstream.writeInt(this.spr_u2020_);
      dataoutputstream.writeInt(this.spr_u2122_);
      dataoutputstream.writeUTF(this.spr_u2022_.spr_u2589_/* $VF was: spr▉ */());
   }

   @Override
   public String toString() {
      DecimalFormat decimalformat = new DecimalFormat(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u000fy\u0011"));
      StringBuilder stringbuilder = new StringBuilder(
         new StringBuilder()
            .insert(0, sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eh:o<u(s8Q<s<l8u8s.)\u0013<"))
            .append(this.spr_u00AE_)
            .append(spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00018\u001c"))
            .append(this.spr_u201C_)
            .toString()
      );
      stringbuilder.append(
         sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u001f<")
            + this.spr_u2031_
            + spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("iC,U(\u001c")
            + decimalformat.format(this.spr_u201D_)
            + sprhcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("!3n/l\u001fn(o9<")
            + decimalformat.format(this.spr_u00A9_)
            + spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001!@:I\bM.\u001c")
            + this.spr_u2022_
            + ")"
      );
      return stringbuilder.toString();
   }

   public sprywe spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      return new sprywe(this.spr_u00AE_, this.spr_u201C_, this.spr_u2026_, this.spr_u2031_, this.spr_u201D_, this.spr_u00A9_, this.spr_u2022_);
   }

   public sprywe(int i, int j, int k, int l, double d0, double d1, sprgf sprgf) {
      this.spr_u2122_ = 6;
      this.spr_u00AE_ = i;
      this.spr_u201C_ = j;
      this.spr_u2026_ = k;
      this.spr_u2031_ = l;
      this.spr_u201D_ = d0;
      this.spr_u00A9_ = d1;
      this.spr_u2022_ = sprgf;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 3;
      int l1 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int i2 = 5 << 4 ^ 2 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u2031_;
      i = 31 * i + this.spr_u00AE_;
      long j = Double.doubleToLongBits(this.spr_u201D_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u2021_);
      i = 31 * i + (int)(j ^ j >>> 32);
      i = 31 * i + this.spr_u2122_;
      i = 31 * i + this.spr_u2026_;
      i = 31 * i + this.spr_u203C_;
      i = 31 * i + this.spr_u2018_;
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + (this.spr_u2022_ == null ? 0 : this.spr_u2022_.spr_u2589_/* $VF was: spr▉ */().hashCode());
      j = Double.doubleToLongBits(this.spr_u00A9_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u00B6_);
      i = 31 * i + (int)(j ^ j >>> 32);
      i = 31 * i + this.spr_u201C_;
      return 31 * i + this.spr_u2020_;
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sprywe sprywe2 = this;
           this.spr_u2021_ = sprywe2.spr_u201D_ * this.spr_u201D_;
           sprywe2.spr_u00B6_ = sprywe2.spr_u00A9_ * this.spr_u00A9_;
       }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprywe recoveredValue0 = ((com.spire.presentation.packages.sprywe)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
