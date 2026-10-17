package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;

public class sproaf extends sprgye implements Cloneable {
   public int spr_u224C_;
   public double spr_u232D_;
   public static final sproaf spr_u222E_ = new sproaf(439, 2048, 9, 8, 5, 1, 1, 0.165, 490.0, 280.0, false, true, 0, new sprohl());
   public static final int spr_u232C_ = 1;
   public static final sproaf spr_u224B_ = new sproaf(157, 256, 5, 5, 8, 1, 1, 0.38, 200.0, 80.0, false, false, 0, new sprohl());
   public static final sproaf spr_uFE34_ = new sproaf(743, 2048, 11, 11, 15, 1, 1, 0.127, 560.0, 360.0, true, false, 0, new sprocl());
   public double spr_u2042_;
   public static final sproaf spr_u2030_ = new sproaf(157, 256, 29, 1, 1, 0.38, 200.0, 80.0, false, false, 0, new sprohl());
   public int spr_uFE3C_;
   public int spr_u2023_;
   public int spr_u2013_;
   public static final sproaf spr_uFEFF__u2014_ = new sproaf(743, 2048, 248, 1, 1, 0.127, 560.0, 360.0, true, false, 0, new sprocl());
   public double spr_u00AC_;
   public int spr_uFE3B_ = 100;
   public int spr_u203B_;
   public int spr_u00A7_;
   public double spr_u2046_;
   public static final sproaf spr_u2122_ = new sproaf(439, 2048, 146, 1, 1, 0.165, 490.0, 280.0, false, true, 0, new sprohl());
   public int spr_u2021_;
   public static final int spr_u2022_ = 1;
   public double spr_u00AE_;
   public static final int spr_u00A9_ = 0;
   public int spr_u2019_;
   public double spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_ = 6;
   public boolean spr_u2020_;
   public int spr_u2026_;
   public sprgf spr_u203C_;
   public static final int spr_u201D_ = 0;
   public boolean spr_u2031_;

   public sproaf(int i, int j, int k, int l, int i1, int j1, int k1, double d0, double d1, double d2, boolean l1, boolean i2, int j2, sprgf sprgf) {
      super(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), i);
      this.spr_u00A7_ = i;
      this.spr_u224C_ = j;
      this.spr_uFE3C_ = k;
      this.spr_u2019_ = l;
      this.spr_u2021_ = i1;
      this.spr_u201C_ = j1;
      this.spr_u2013_ = k1;
      this.spr_u2042_ = d0;
      this.spr_u00B6_ = d1;
      this.spr_u232D_ = d2;
      this.spr_u2031_ = (boolean)l1;
      this.spr_u2020_ = (boolean)i2;
      this.spr_u2023_ = j2;
      this.spr_u203C_ = sprgf;
      this.spr_u2026_ = 1;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u201C_;
      i = 31 * i + this.spr_u00A7_;
      i = 31 * i + this.spr_u2013_;
      long j = Double.doubleToLongBits(this.spr_u2042_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u00AC_);
      i = 31 * i + (int)(j ^ j >>> 32);
      i = 31 * i + this.spr_u2018_;
      i = 31 * i + this.spr_u203B_;
      i = 31 * i + this.spr_uFE3C_;
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + this.spr_u2021_;
      i = 31 * i + (this.spr_u203C_ == null ? 0 : this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */().hashCode());
      i = 31 * i + this.spr_u2023_;
      j = Double.doubleToLongBits(this.spr_u232D_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u2046_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u00B6_);
      i = 31 * i + (int)(j ^ j >>> 32);
      j = Double.doubleToLongBits(this.spr_u00AE_);
      i = 31 * i + (int)(j ^ j >>> 32);
      i = 31 * i + this.spr_u2026_;
      i = 31 * i + (this.spr_u2031_ ? 1231 : 1237);
      i = 31 * i + this.spr_u224C_;
      i = 31 * i + this.spr_uFE3B_;
      return 31 * i + (this.spr_u2020_ ? 1231 : 1237);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (!(object instanceof sproaf)) {
         return false;
      }

      sproaf sproaf = (sproaf)object;
      if (this.spr_u201C_ != sproaf.spr_u201C_) {
         return false;
      }

      if (this.spr_u00A7_ != sproaf.spr_u00A7_) {
         return false;
      }

      if (this.spr_u2013_ != sproaf.spr_u2013_) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u2042_) != Double.doubleToLongBits(sproaf.spr_u2042_)) {
         return false;
      }

      if (Double.doubleToLongBits(this.spr_u00AC_) != Double.doubleToLongBits(sproaf.spr_u00AC_)) {
         return false;
      }

      if (this.spr_u2018_ != sproaf.spr_u2018_) {
         return false;
      }

      if (this.spr_u203B_ != sproaf.spr_u203B_) {
         return false;
      }

      if (this.spr_uFE3C_ != sproaf.spr_uFE3C_) {
         return false;
      }

      if (this.spr_u2019_ != sproaf.spr_u2019_) {
         return false;
      }

      if (this.spr_u2021_ != sproaf.spr_u2021_) {
         return false;
      }

      if (this.spr_u203C_ == null) {
         if (sproaf.spr_u203C_ != null) {
            return false;
         }
      } else if (!this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */().equals(sproaf.spr_u203C_.spr_u2589_/* $VF was: spr▉ */())) {
         return false;
      }

      if (this.spr_u2023_ != sproaf.spr_u2023_) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u232D_) != Double.doubleToLongBits(sproaf.spr_u232D_)) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u2046_) != Double.doubleToLongBits(sproaf.spr_u2046_)) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u00B6_) != Double.doubleToLongBits(sproaf.spr_u00B6_)) {
         return false;
      } else if (Double.doubleToLongBits(this.spr_u00AE_) != Double.doubleToLongBits(sproaf.spr_u00AE_)) {
         return false;
      } else if (this.spr_u2026_ != sproaf.spr_u2026_) {
         return false;
      } else if (this.spr_u2031_ != sproaf.spr_u2031_) {
         return false;
      } else if (this.spr_u224C_ != sproaf.spr_u224C_) {
         return false;
      } else {
         return this.spr_uFE3B_ != sproaf.spr_uFE3B_ ? false : this.spr_u2020_ == sproaf.spr_u2020_;
      }
   }

   static {
      boolean flag = false;
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      dataoutputstream.writeInt(this.spr_u00A7_);
      dataoutputstream.writeInt(this.spr_u224C_);
      dataoutputstream.writeInt(this.spr_u203B_);
      dataoutputstream.writeInt(this.spr_uFE3C_);
      dataoutputstream.writeInt(this.spr_u2019_);
      dataoutputstream.writeInt(this.spr_u2021_);
      dataoutputstream.writeInt(this.spr_u201C_);
      dataoutputstream.writeInt(this.spr_u2013_);
      dataoutputstream.writeDouble(this.spr_u2042_);
      dataoutputstream.writeDouble(this.spr_u00B6_);
      dataoutputstream.writeDouble(this.spr_u232D_);
      dataoutputstream.writeInt(this.spr_uFE3B_);
      dataoutputstream.writeBoolean(this.spr_u2031_);
      dataoutputstream.writeBoolean(this.spr_u2020_);
      dataoutputstream.writeInt(this.spr_u2018_);
      dataoutputstream.write(this.spr_u2023_);
      dataoutputstream.writeUTF(this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */());
      dataoutputstream.write(this.spr_u2026_);
   }

   public sprywe spr_u2594__u2046_/* $VF was: spr▔⁆ */() {
      return new sprywe(this.spr_u00A7_, this.spr_u224C_, this.spr_u203B_, this.spr_u201C_, this.spr_u2042_, this.spr_u00B6_, this.spr_u203C_);
   }

   @Override
   public String toString() {
      DecimalFormat decimalformat = new DecimalFormat(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0014:\n"));
      StringBuilder stringbuilder = new StringBuilder(
         new StringBuilder()
            .insert(0, sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2]\u0006Z\u0000@\u0014F\u0004d\u0000F\u0000Y\u0004@\u0004F\u0012\u001c/\t"))
            .append(this.spr_u00A7_)
            .append(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a{\u0007"))
            .append(this.spr_u224C_)
            .toString()
      );
      StringBuilder stringbuilder1;
      if (this.spr_u2026_ == 0) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0011[\rM5M\u0011Q\\g(y1x$\u0014\u0005\t") + this.spr_u203B_);
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(
            new StringBuilder()
               .insert(0, sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001azUfC^Cz_7jXuNoIn*^;\u0007"))
               .append(this.spr_uFE3C_)
               .append(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("APS\t"))
               .append(this.spr_u2019_)
               .append(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("*^9\u0007"))
               .append(this.spr_u2021_)
               .toString()
         );
      }

      stringbuilder1.append(
         new StringBuilder()
            .insert(0, sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014#\t"))
            .append(this.spr_u201C_)
            .append(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ah[ySynsJo\u0007"))
            .append(this.spr_u2013_)
            .append(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("AV\u0004@\u0000\t"))
            .append(decimalformat.format(this.spr_u2042_))
            .append(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001adUxWHU\u007fTn\u0007"))
            .append(decimalformat.format(this.spr_u00B6_))
            .append(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A_\u0004M/[\u0013Y#[\u0014Z\u0005\t"))
            .append(decimalformat.format(this.spr_u232D_))
            .append(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001azHcWo\u0007"))
            .append(this.spr_u2031_)
            .append(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("AG\u0011U\u0013G\u0004\t"))
            .append(this.spr_u2020_)
            .append(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aa_s}oTKVm\u0007"))
            .append(this.spr_u2023_)
            .append(sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\tU\u0012\\ X\u0006\t"))
            .append(this.spr_u203C_)
            .append(")")
            .toString()
      );
      return stringbuilder.toString();
   }

   public sproaf spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      return this.spr_u2026_ == 0
         ? new sproaf(this.spr_u00A7_, this.spr_u224C_, this.spr_u203B_, this.spr_u201C_, this.spr_u2013_, this.spr_u2042_, this.spr_u00B6_, this.spr_u232D_, this.spr_u2031_, this.spr_u2020_, this.spr_u2023_, this.spr_u203C_)
         : new sproaf(
            this.spr_u00A7_,
            this.spr_u224C_,
            this.spr_uFE3C_,
            this.spr_u2019_,
            this.spr_u2021_,
            this.spr_u201C_,
            this.spr_u2013_,
            this.spr_u2042_,
            this.spr_u00B6_,
            this.spr_u232D_,
            this.spr_u2031_,
            this.spr_u2020_,
            this.spr_u2023_,
            this.spr_u203C_
         );
   }

   public sproaf(int i, int j, int k, int l, int i1, double d0, double d1, double d2, boolean j1, boolean k1, int l1, sprgf sprgf) {
      super(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), i);
      this.spr_u00A7_ = i;
      this.spr_u224C_ = j;
      this.spr_u203B_ = k;
      this.spr_u201C_ = l;
      this.spr_u2013_ = i1;
      this.spr_u2042_ = d0;
      this.spr_u00B6_ = d1;
      this.spr_u232D_ = d2;
      this.spr_u2031_ = (boolean)j1;
      this.spr_u2020_ = (boolean)k1;
      this.spr_u2023_ = l1;
      this.spr_u203C_ = sprgf;
      this.spr_u2026_ = 0;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public sproaf(InputStream inputstream) throws IOException {
      super(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), 0);
      DataInputStream datainputstream;
      this.spr_u00A7_ = (datainputstream = new DataInputStream(inputstream)).readInt();
      this.spr_u224C_ = datainputstream.readInt();
      this.spr_u203B_ = datainputstream.readInt();
      this.spr_uFE3C_ = datainputstream.readInt();
      this.spr_u2019_ = datainputstream.readInt();
      this.spr_u2021_ = datainputstream.readInt();
      this.spr_u201C_ = datainputstream.readInt();
      this.spr_u2013_ = datainputstream.readInt();
      this.spr_u2042_ = datainputstream.readDouble();
      this.spr_u00B6_ = datainputstream.readDouble();
      this.spr_u232D_ = datainputstream.readDouble();
      this.spr_uFE3B_ = datainputstream.readInt();
      this.spr_u2031_ = datainputstream.readBoolean();
      this.spr_u2020_ = datainputstream.readBoolean();
      this.spr_u2018_ = datainputstream.readInt();
      this.spr_u2023_ = datainputstream.read();
      String s = datainputstream.readUTF();
      sproaf sproaf;
      if ("SHA-512".equals(s)) {
         sproaf = this;
         this.spr_u203C_ = new sprocl();
      } else {
         if ("SHA-256".equals(s)) {
            this.spr_u203C_ = new sprohl();
         }

         sproaf = this;
      }

      sproaf.spr_u2026_ = datainputstream.read();
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sproaf sproaf2 = this;
           this.spr_u00AC_ = sproaf2.spr_u2042_ * this.spr_u2042_;
           sproaf2.spr_u00AE_ = sproaf2.spr_u00B6_ * this.spr_u00B6_;
           sproaf2.spr_u2046_ = sproaf2.spr_u232D_ * this.spr_u232D_;
       }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sproaf recoveredValue0 = ((com.spire.presentation.packages.sproaf)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
