package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Arrays;

public class spredf extends sprgye implements Cloneable {
   public int spr_u2339_;
   public int spr_u21A0_;
   public int spr_u233B_;
   public static final spredf spr_u224C_;
   public int spr_u232D_;
   public int spr_u222E_;
   public boolean spr_u232C_;
   public int spr_u224B_;
   public static final spredf spr_uFE34_;
   public static final spredf spr_u2042_;
   public byte[] spr_u2030_;
   public int spr_uFE3C_;
   public int spr_u2023_;
   public int spr_u2013_;
   public boolean spr_uFEFF__u2014_;
   public int spr_u00AC_;
   public int spr_uFE3B_;
   public int spr_u203B_;
   public int spr_u00A7_;
   public int spr_u2046_;
   public int spr_u2122_;
   public static final spredf spr_u2021_;
   public int spr_u2022_;
   public int spr_u00AE_;
   public static final spredf spr_u00A9_;
   public sprgf spr_u2019_;
   public static final spredf spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public boolean spr_u203C_;
   public int spr_u201D_;
   public static final spredf spr_u2031_;

   static {
      byte[] abyte2 = new byte[3];
      boolean flag = true;
      abyte2[0] = 0;
      abyte2[1] = 6;
      abyte2[2] = 3;
      boolean flag2 = false;
      spr_u00A9_ = new spredf(1087, 2048, 120, 120, 256, 13, 25, 14, true, abyte2, true, false, new sprocl());
      abyte2 = new byte[3];
      flag = true;
      abyte2[0] = 0;
      abyte2[1] = 6;
      abyte2[2] = 4;
      spr_u2021_ = new spredf(1171, 2048, 106, 106, 256, 13, 20, 15, true, abyte2, true, false, new sprocl());
      abyte2 = new byte[3];
      flag = true;
      abyte2[0] = 0;
      abyte2[1] = 6;
      abyte2[2] = 5;
      spr_u2031_ = new spredf(1499, 2048, 79, 79, 256, 13, 17, 19, true, abyte2, true, false, new sprocl());
      abyte2 = new byte[3];
      flag = true;
      abyte2[0] = 0;
      abyte2[1] = 7;
      abyte2[2] = 101;
      spr_u2042_ = new spredf(439, 2048, 146, 130, 128, 9, 32, 9, true, abyte2, true, false, new sprohl());
      byte[] abyte = new byte[3];
      boolean flag1 = true;
      abyte[0] = 0;
      abyte[1] = 7;
      abyte[2] = 101;
      spr_u00B6_ = new spredf(439, 2048, 9, 8, 5, 130, 128, 9, 32, 9, true, abyte, true, true, new sprohl());
      abyte2 = new byte[3];
      flag = true;
      abyte2[0] = 0;
      abyte2[1] = 7;
      abyte2[2] = 105;
      spr_u224C_ = new spredf(743, 2048, 248, 220, 256, 10, 27, 14, true, abyte2, false, false, new sprocl());
      byte[] abyte1 = new byte[3];
      flag1 = true;
      abyte1[0] = 0;
      abyte1[1] = 7;
      abyte1[2] = 105;
      spr_uFE34_ = new spredf(743, 2048, 11, 11, 15, 220, 256, 10, 27, 14, true, abyte1, false, true, new sprocl());
   }

   public spredf spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      return this.spr_u2046_ == 0
         ? new spredf(
            this.spr_u2122_,
            this.spr_u2026_,
            this.spr_u201D_,
            this.spr_u2020_,
            this.spr_u203B_,
            this.spr_u2022_,
            this.spr_u224B_,
            this.spr_u00A7_,
            this.spr_u232C_,
            this.spr_u2030_,
            this.spr_uFEFF__u2014_,
            this.spr_u203C_,
            sprkkk.spr_u258C__u2446_/* $VF was: spr▌⑆ */(this.spr_u2019_)
         )
         : new spredf(
            this.spr_u2122_,
            this.spr_u2026_,
            this.spr_u00AE_,
            this.spr_u00AC_,
            this.spr_uFE3B_,
            this.spr_u2020_,
            this.spr_u203B_,
            this.spr_u2022_,
            this.spr_u224B_,
            this.spr_u00A7_,
            this.spr_u232C_,
            this.spr_u2030_,
            this.spr_uFEFF__u2014_,
            this.spr_u203C_,
            sprkkk.spr_u258C__u2446_/* $VF was: spr▌⑆ */(this.spr_u2019_)
         );
   }

   public spredf(int i, int j, int k, int l, int i1, int j1, int k1, int l1, int i2, int j2, boolean k2, byte[] abyte, boolean l2, boolean i3, sprgf sprgf) {
      this(i, j, k, l, i1, j1, k1, l1, i2, j2, (boolean)k2, abyte, (boolean)l2, (boolean)i3, sprgf, null);
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      dataoutputstream.writeInt(this.spr_u2122_);
      dataoutputstream.writeInt(this.spr_u2026_);
      dataoutputstream.writeInt(this.spr_u201D_);
      dataoutputstream.writeInt(this.spr_u00AE_);
      dataoutputstream.writeInt(this.spr_u00AC_);
      dataoutputstream.writeInt(this.spr_uFE3B_);
      dataoutputstream.writeInt(this.spr_u203B_);
      dataoutputstream.writeInt(this.spr_u2020_);
      dataoutputstream.writeInt(this.spr_u2022_);
      dataoutputstream.writeInt(this.spr_u224B_);
      dataoutputstream.writeInt(this.spr_u00A7_);
      dataoutputstream.writeBoolean(this.spr_u232C_);
      dataoutputstream.write(this.spr_u2030_);
      dataoutputstream.writeBoolean(this.spr_uFEFF__u2014_);
      dataoutputstream.writeBoolean(this.spr_u203C_);
      dataoutputstream.write(this.spr_u2046_);
      dataoutputstream.writeUTF(this.spr_u2019_.spr_u2589_/* $VF was: spr▉ */());
   }

   public sprugf spr_u21A0__u203B_/* $VF was: spr↠※ */() {
      return this.spr_u2046_ == 0
         ? new sprugf(
            this.spr_u2122_,
            this.spr_u2026_,
            this.spr_u201D_,
            this.spr_u2020_,
            this.spr_u203B_,
            this.spr_u2022_,
            this.spr_u224B_,
            this.spr_u00A7_,
            this.spr_u232C_,
            this.spr_u2030_,
            this.spr_uFEFF__u2014_,
            this.spr_u203C_,
            sprkkk.spr_u258C__u2446_/* $VF was: spr▌⑆ */(this.spr_u2019_)
         )
         : new sprugf(
            this.spr_u2122_,
            this.spr_u2026_,
            this.spr_u00AE_,
            this.spr_u00AC_,
            this.spr_uFE3B_,
            this.spr_u2020_,
            this.spr_u203B_,
            this.spr_u2022_,
            this.spr_u224B_,
            this.spr_u00A7_,
            this.spr_u232C_,
            this.spr_u2030_,
            this.spr_uFEFF__u2014_,
            this.spr_u203C_,
            sprkkk.spr_u258C__u2446_/* $VF was: spr▌⑆ */(this.spr_u2019_)
         );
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

      spredf spredf = (spredf)object;
      if (this.spr_u2122_ != spredf.spr_u2122_) {
         return false;
      }

      if (this.spr_uFE3C_ != spredf.spr_uFE3C_) {
         return false;
      }

      if (this.spr_u21A0_ != spredf.spr_u21A0_) {
         return false;
      }

      if (this.spr_u2022_ != spredf.spr_u2022_) {
         return false;
      }

      if (this.spr_u203B_ != spredf.spr_u203B_) {
         return false;
      }

      if (this.spr_u201D_ != spredf.spr_u201D_) {
         return false;
      }

      if (this.spr_u00AE_ != spredf.spr_u00AE_) {
         return false;
      }

      if (this.spr_u00AC_ != spredf.spr_u00AC_) {
         return false;
      }

      if (this.spr_uFE3B_ != spredf.spr_uFE3B_) {
         return false;
      }

      if (this.spr_u2023_ != spredf.spr_u2023_) {
         return false;
      }

      if (this.spr_u2020_ != spredf.spr_u2020_) {
         return false;
      }

      if (this.spr_u201C_ != spredf.spr_u201C_) {
         return false;
      }

      if (this.spr_u232D_ != spredf.spr_u232D_) {
         return false;
      }

      if (this.spr_u2018_ != spredf.spr_u2018_) {
         return false;
      }

      if (this.spr_u222E_ != spredf.spr_u222E_) {
         return false;
      }

      if (this.spr_u203C_ != spredf.spr_u203C_) {
         return false;
      }

      if (this.spr_u2019_ == null) {
         if (spredf.spr_u2019_ != null) {
            return false;
         }
      } else if (!this.spr_u2019_.spr_u2589_/* $VF was: spr▉ */().equals(spredf.spr_u2019_.spr_u2589_/* $VF was: spr▉ */())) {
         return false;
      }

      if (this.spr_u232C_ != spredf.spr_u232C_) {
         return false;
      } else if (this.spr_u2339_ != spredf.spr_u2339_) {
         return false;
      } else if (this.spr_u233B_ != spredf.spr_u233B_) {
         return false;
      } else if (this.spr_u00A7_ != spredf.spr_u00A7_) {
         return false;
      } else if (this.spr_u224B_ != spredf.spr_u224B_) {
         return false;
      } else if (!Arrays.equals(this.spr_u2030_, spredf.spr_u2030_)) {
         return false;
      } else if (this.spr_u2013_ != spredf.spr_u2013_) {
         return false;
      } else if (this.spr_u2046_ != spredf.spr_u2046_) {
         return false;
      } else {
         return this.spr_u2026_ != spredf.spr_u2026_ ? false : this.spr_uFEFF__u2014_ == spredf.spr_uFEFF__u2014_;
      }
   }

   public spredf(InputStream inputstream) throws IOException {
      super(sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), -1);
      DataInputStream datainputstream;
      this.spr_u2122_ = (datainputstream = new DataInputStream(inputstream)).readInt();
      this.spr_u2026_ = datainputstream.readInt();
      this.spr_u201D_ = datainputstream.readInt();
      this.spr_u00AE_ = datainputstream.readInt();
      this.spr_u00AC_ = datainputstream.readInt();
      this.spr_uFE3B_ = datainputstream.readInt();
      this.spr_u203B_ = datainputstream.readInt();
      this.spr_u2020_ = datainputstream.readInt();
      this.spr_u2022_ = datainputstream.readInt();
      this.spr_u224B_ = datainputstream.readInt();
      this.spr_u00A7_ = datainputstream.readInt();
      this.spr_u232C_ = datainputstream.readBoolean();
      byte[] abyte = new byte[3];
      boolean flag = true;
      this.spr_u2030_ = abyte;
      datainputstream.readFully(this.spr_u2030_);
      this.spr_uFEFF__u2014_ = datainputstream.readBoolean();
      this.spr_u203C_ = datainputstream.readBoolean();
      this.spr_u2046_ = datainputstream.read();
      String s = datainputstream.readUTF();
      spredf spredf;
      if ("SHA-512".equals(s)) {
         spredf = this;
         this.spr_u2019_ = new sprocl();
      } else {
         if ("SHA-256".equals(s)) {
            this.spr_u2019_ = new sprohl();
         }

         spredf = this;
      }

      spredf.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public spredf(
      int i,
      int j,
      int k,
      int l,
      int i1,
      int j1,
      int k1,
      int l1,
      int i2,
      int j2,
      boolean k2,
      byte[] abyte,
      boolean l2,
      boolean i3,
      sprgf sprgf,
      SecureRandom securerandom
   ) {
      SecureRandom securerandom1;
      int j3;
      if (null != securerandom) {
         securerandom1 = securerandom;
         j3 = k1;
      } else {
         securerandom1 = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         j3 = k1;
      }

      super(securerandom1, j3);
      this.spr_u2122_ = i;
      this.spr_u2026_ = j;
      this.spr_u00AE_ = k;
      this.spr_u00AC_ = l;
      this.spr_uFE3B_ = i1;
      this.spr_u203B_ = k1;
      this.spr_u2020_ = j1;
      this.spr_u2022_ = l1;
      this.spr_u224B_ = i2;
      this.spr_u00A7_ = j2;
      this.spr_u232C_ = (boolean)k2;
      this.spr_u2030_ = abyte;
      this.spr_uFEFF__u2014_ = (boolean)l2;
      this.spr_u203C_ = (boolean)i3;
      this.spr_u2046_ = 1;
      this.spr_u2019_ = sprgf;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public int spr_u2021__u203B_/* $VF was: spr‡※ */() {
      return this.spr_u233B_;
   }

   public spredf(
      int i, int j, int k, int l, int i1, int j1, int k1, int l1, boolean i2, byte[] abyte, boolean j2, boolean k2, sprgf sprgf, SecureRandom securerandom
   ) {
      SecureRandom securerandom1;
      int l2;
      if (null != securerandom) {
         securerandom1 = securerandom;
         l2 = i1;
      } else {
         securerandom1 = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         l2 = i1;
      }

      super(securerandom1, l2);
      this.spr_u2122_ = i;
      this.spr_u2026_ = j;
      this.spr_u201D_ = k;
      this.spr_u203B_ = i1;
      this.spr_u2020_ = l;
      this.spr_u2022_ = j1;
      this.spr_u224B_ = k1;
      this.spr_u00A7_ = l1;
      this.spr_u232C_ = (boolean)i2;
      this.spr_u2030_ = abyte;
      this.spr_uFEFF__u2014_ = (boolean)j2;
      this.spr_u203C_ = (boolean)k2;
      this.spr_u2046_ = 0;
      this.spr_u2019_ = sprgf;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public spredf(int i, int j, int k, int l, int i1, int j1, int k1, int l1, boolean i2, byte[] abyte, boolean j2, boolean k2, sprgf sprgf) {
      this(i, j, k, l, i1, j1, k1, l1, (boolean)i2, abyte, (boolean)j2, (boolean)k2, sprgf, null);
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u2122_;
      i = 31 * i + this.spr_uFE3C_;
      i = 31 * i + this.spr_u21A0_;
      i = 31 * i + this.spr_u2022_;
      i = 31 * i + this.spr_u203B_;
      i = 31 * i + this.spr_u201D_;
      i = 31 * i + this.spr_u00AE_;
      i = 31 * i + this.spr_u00AC_;
      i = 31 * i + this.spr_uFE3B_;
      i = 31 * i + this.spr_u2023_;
      i = 31 * i + this.spr_u2020_;
      i = 31 * i + this.spr_u201C_;
      i = 31 * i + this.spr_u232D_;
      i = 31 * i + this.spr_u2018_;
      i = 31 * i + this.spr_u222E_;
      i = 31 * i + (this.spr_u203C_ ? 1231 : 1237);
      i = 31 * i + (this.spr_u2019_ == null ? 0 : this.spr_u2019_.spr_u2589_/* $VF was: spr▉ */().hashCode());
      i = 31 * i + (this.spr_u232C_ ? 1231 : 1237);
      i = 31 * i + this.spr_u2339_;
      i = 31 * i + this.spr_u233B_;
      i = 31 * i + this.spr_u00A7_;
      i = 31 * i + this.spr_u224B_;
      i = 31 * i + Arrays.hashCode(this.spr_u2030_);
      i = 31 * i + this.spr_u2013_;
      i = 31 * i + this.spr_u2046_;
      i = 31 * i + this.spr_u2026_;
      return 31 * i + (this.spr_uFEFF__u2014_ ? 1231 : 1237);
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder(
         new StringBuilder()
            .insert(0, spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0019?\u0005%\u0007(\u001e3\u0019\f\u0016.\u00161\u0012(\u0012.\u0004t9a"))
            .append(this.spr_u2122_)
            .append(sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\n\u0012"))
            .append(this.spr_u2026_)
            .toString()
      );
      StringBuilder stringbuilder1;
      if (this.spr_u2046_ == 0) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("W,\u00180\u000e\b\u000e,\u0012a$\u0015:\f;\u0019W8\u0011a") + this.spr_u201D_);
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(
            new StringBuilder()
               .insert(0, sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[_\u0014C\u0002{\u0002_\u001e\u0012+}4k.l/\u000f\u001fIJ\u0012"))
               .append(this.spr_u00AE_)
               .append(spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0013:Ea"))
               .append(this.spr_u00AC_)
               .append(sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u001fIH\u0012"))
               .append(this.spr_uFE3B_)
               .toString()
         );
      }

      stringbuilder1.append(
         new StringBuilder()
            .insert(0, spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u00131Ga"))
            .append(this.spr_u2020_)
            .append(sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[K\u0019\u0012"))
            .append(this.spr_u203B_)
            .append(spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0014a"))
            .append(this.spr_u2022_)
            .append(sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0016F\u0015l\u001aC\u0017\\)\u0012"))
            .append(this.spr_u224B_)
            .append(spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("W1\u001e24=\u001b0\u0004\u0011\u0016/\u001ca"))
            .append(this.spr_u00A7_)
            .append(sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[G\u001a\\\u0013|\u001eJ\u001f\u0012"))
            .append(this.spr_u232C_)
            .append(spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u001f=\u0004460\u0010a"))
            .append(this.spr_u2019_)
            .append(sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0014F\u001f\u0012"))
            .append(Arrays.toString(this.spr_u2030_))
            .append(spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("W/\u0007=\u0005/\u0012a"))
            .append(this.spr_uFEFF__u2014_)
            .append(")")
            .toString()
      );
      return stringbuilder.toString();
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           spredf spredf2 = this;
           spredf spredf3 = this;
           spredf3.spr_u201C_ = spredf3.spr_u201D_;
           spredf3.spr_u232D_ = spredf3.spr_u00AE_;
           spredf3.spr_u2018_ = spredf3.spr_u00AC_;
           spredf3.spr_u222E_ = spredf3.spr_uFE3B_;
           this.spr_u2023_ = this.spr_u2122_ / 3;
           this.spr_u2339_ = 1;
           this.spr_u233B_ = spredf2.spr_u2122_ * 3 / 2 / 8 - this.spr_u2339_ - this.spr_u203B_ / 8 - 1;
           spredf2.spr_uFE3C_ = (spredf2.spr_u2122_ * 3 / 2 + 7) / 8 * 8 + 1;
           spredf2.spr_u21A0_ = spredf2.spr_u2122_ - 1;
           spredf2.spr_u2013_ = spredf2.spr_u203B_;
       }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.spredf recoveredValue0 = ((com.spire.presentation.packages.spredf)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
