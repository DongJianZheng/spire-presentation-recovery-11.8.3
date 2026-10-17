package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;

public class sprnbb implements Cloneable {
   public int spr_u2122_;
   public int spr_u2021_;
   public int spr_u2022_ = 100;
   public int spr_u00AE_;
   public int spr_u00A9_;
   public int spr_u2019_;
   public int spr_u00B6_;
   public double spr_u201C_;
   public double spr_u2018_;
   public int spr_u2020_;
   public sprlc spr_u2026_;
   public int spr_u203C_;
   public double spr_u201D_;
   public double spr_u2031_;

   public sprnbb(int i, int j, int k, int l, int i1, int j1, double d0, double d1, double d2, sprlc sprlc) {
      this.spr_u2021_ = 6;
      this.spr_u00B6_ = i;
      this.spr_u2122_ = j;
      this.spr_u00AE_ = k;
      this.spr_u00A9_ = l;
      this.spr_u203C_ = i1;
      this.spr_u2019_ = j1;
      this.spr_u2018_ = d0;
      this.spr_u2031_ = d1;
      this.spr_u2026_ = sprlc;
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

      if (!(object instanceof sprnbb)) {
         return false;
      }

      sprnbb sprnbb = (sprnbb)object;
      if (this.spr_u2019_ != sprnbb.spr_u2019_) {
         return false;
      }

      if (this.spr_u00B6_ != sprnbb.spr_u00B6_) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u2018_) != Double.doubleToLongBits(sprnbb.spr_u2018_)) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u201C_) != Double.doubleToLongBits(sprnbb.spr_u201C_)) {
         return false;
      }

      if (this.spr_u2021_ != sprnbb.spr_u2021_) {
         return false;
      }

      if (this.spr_u2020_ != sprnbb.spr_u2020_) {
         return false;
      }

      if (this.spr_u00AE_ != sprnbb.spr_u00AE_) {
         return false;
      }

      if (this.spr_u00A9_ != sprnbb.spr_u00A9_) {
         return false;
      }

      if (this.spr_u203C_ != sprnbb.spr_u203C_) {
         return false;
      }

      if (this.spr_u2026_ == null) {
         if (sprnbb.spr_u2026_ != null) {
            return false;
         }
      } else if (!this.spr_u2026_.spr_u2589_/* $VF was: spr▉ */().equals(sprnbb.spr_u2026_.spr_u2589_/* $VF was: spr▉ */())) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u2031_) != Double.doubleToLongBits(sprnbb.spr_u2031_)) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u201D_) != Double.doubleToLongBits(sprnbb.spr_u201D_)) {
         return false;
      } else {
         return this.spr_u2122_ != sprnbb.spr_u2122_ ? false : this.spr_u2022_ == sprnbb.spr_u2022_;
      }
   }

   @Override
   public String toString() {
      DecimalFormat decimalformat = new DecimalFormat(sprjjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016O\u0016Q"));
      StringBuilder stringbuilder = new StringBuilder(
         new StringBuilder()
            .insert(0, sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0014;\u0013=\t)\u000f9-=\u000f=\u00109\t9\u000f/U\u0012@"))
            .append(this.spr_u00B6_)
            .append(sprjjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("AW\\"))
            .append(this.spr_u2122_)
            .toString()
      );
      stringbuilder.append(
         sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001e@")
            + this.spr_u2019_
            + sprjjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u0003C\u0015G\\")
            + decimalformat.format(this.spr_u2018_)
            + sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("]2\u0012.\u0010\u001e\u0012)\u00138@")
            + decimalformat.format(this.spr_u2031_)
            + sprjjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("AN\u0000U\tg\rA\\")
            + this.spr_u2026_
            + ")"
      );
      return stringbuilder.toString();
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      dataoutputstream.writeInt(this.spr_u00B6_);
      dataoutputstream.writeInt(this.spr_u2122_);
      dataoutputstream.writeInt(this.spr_u2020_);
      dataoutputstream.writeInt(this.spr_u00AE_);
      dataoutputstream.writeInt(this.spr_u00A9_);
      dataoutputstream.writeInt(this.spr_u203C_);
      dataoutputstream.writeInt(this.spr_u2019_);
      dataoutputstream.writeDouble(this.spr_u2018_);
      dataoutputstream.writeDouble(this.spr_u2031_);
      dataoutputstream.writeInt(this.spr_u2022_);
      dataoutputstream.writeInt(this.spr_u2021_);
      dataoutputstream.writeUTF(this.spr_u2026_.spr_u2589_/* $VF was: spr▉ */());
   }

   public sprnbb(InputStream inputstream) throws IOException {
      this.spr_u2021_ = 6;
      DataInputStream datainputstream;
      this.spr_u00B6_ = (datainputstream = new DataInputStream(inputstream)).readInt();
      this.spr_u2122_ = datainputstream.readInt();
      this.spr_u2020_ = datainputstream.readInt();
      this.spr_u00AE_ = datainputstream.readInt();
      this.spr_u00A9_ = datainputstream.readInt();
      this.spr_u203C_ = datainputstream.readInt();
      this.spr_u2019_ = datainputstream.readInt();
      this.spr_u2018_ = datainputstream.readDouble();
      this.spr_u2031_ = datainputstream.readDouble();
      this.spr_u2022_ = datainputstream.readInt();
      this.spr_u2021_ = datainputstream.readInt();
      String s = datainputstream.readUTF();
      sprnbb sprnbb;
      if ("SHA-512".equals(s)) {
         sprnbb = this;
         this.spr_u2026_ = new sprvhd();
      } else {
         if ("SHA-256".equals(s)) {
            this.spr_u2026_ = new sprtfd();
         }

         sprnbb = this;
      }

      sprnbb.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public sprnbb spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      return new sprnbb(this.spr_u00B6_, this.spr_u2122_, this.spr_u2020_, this.spr_u2019_, this.spr_u2018_, this.spr_u2031_, this.spr_u2026_);
   }

   public sprnbb(int i, int j, int k, int l, double d0, double d1, sprlc sprlc) {
      this.spr_u2021_ = 6;
      this.spr_u00B6_ = i;
      this.spr_u2122_ = j;
      this.spr_u2020_ = k;
      this.spr_u2019_ = l;
      this.spr_u2018_ = d0;
      this.spr_u2031_ = d1;
      this.spr_u2026_ = sprlc;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + this.spr_u00B6_;
      long j = Double.doubleToLongBits(this.spr_u2018_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u201C_);
      i = 31 * i + (int)(j ^ j >>> 32);
      i = 31 * i + this.spr_u2021_;
      i = 31 * i + this.spr_u2020_;
      i = 31 * i + this.spr_u00AE_;
      i = 31 * i + this.spr_u00A9_;
      i = 31 * i + this.spr_u203C_;
      i = 31 * i + (this.spr_u2026_ == null ? 0 : this.spr_u2026_.spr_u2589_/* $VF was: spr▉ */().hashCode());
      j = Double.doubleToLongBits(this.spr_u2031_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u201D_);
      i = 31 * i + (int)(j ^ j >>> 32);
      i = 31 * i + this.spr_u2122_;
      return 31 * i + this.spr_u2022_;
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sprnbb sprnbb2 = this;
           this.spr_u201C_ = sprnbb2.spr_u2018_ * this.spr_u2018_;
           sprnbb2.spr_u201D_ = sprnbb2.spr_u2031_ * this.spr_u2031_;
       }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprnbb recoveredValue0 = ((com.spire.presentation.packages.sprnbb)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
