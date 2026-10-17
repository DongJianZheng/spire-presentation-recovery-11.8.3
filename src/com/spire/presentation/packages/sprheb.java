package com.spire.presentation.packages;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

public class sprheb implements Cloneable {
   public int spr_u224B_;
   public int spr_uFE34_;
   public int spr_u2042_;
   public boolean spr_u2030_;
   public boolean spr_uFE3C_;
   public int spr_u2023_;
   public int spr_u2013_;
   public sprlc spr_uFEFF__u2014_;
   public int spr_u00AC_;
   public byte[] spr_uFE3B_;
   public int spr_u203B_;
   public int spr_u00A7_;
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
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public boolean spr_u201D_;
   public int spr_u2031_;

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      dataoutputstream.writeInt(this.spr_u201C_);
      dataoutputstream.writeInt(this.spr_u2013_);
      dataoutputstream.writeInt(this.spr_u2031_);
      dataoutputstream.writeInt(this.spr_u00A7_);
      dataoutputstream.writeInt(this.spr_u2021_);
      dataoutputstream.writeInt(this.spr_u2020_);
      dataoutputstream.writeInt(this.spr_u2023_);
      dataoutputstream.writeInt(this.spr_u2122_);
      dataoutputstream.writeInt(this.spr_u00A9_);
      dataoutputstream.writeInt(this.spr_u00B6_);
      dataoutputstream.writeInt(this.spr_uFE34_);
      dataoutputstream.writeBoolean(this.spr_uFE3C_);
      dataoutputstream.write(this.spr_uFE3B_);
      dataoutputstream.writeBoolean(this.spr_u2030_);
      dataoutputstream.writeBoolean(this.spr_u201D_);
      dataoutputstream.write(this.spr_u2026_);
      dataoutputstream.writeUTF(this.spr_uFEFF__u2014_.spr_u2589_/* $VF was: spr▉ */());
   }

   public sprheb(int i, int j, int k, int l, int i1, int j1, int k1, int l1, boolean i2, byte[] abyte, boolean j2, boolean k2, sprlc sprlc) {
      this.spr_u201C_ = i;
      this.spr_u2013_ = j;
      this.spr_u2031_ = k;
      this.spr_u2023_ = i1;
      this.spr_u2122_ = l;
      this.spr_u00A9_ = j1;
      this.spr_u00B6_ = k1;
      this.spr_uFE34_ = l1;
      this.spr_uFE3C_ = (boolean)i2;
      this.spr_uFE3B_ = abyte;
      this.spr_u2030_ = (boolean)j2;
      this.spr_u201D_ = (boolean)k2;
      this.spr_u2026_ = 0;
      this.spr_uFEFF__u2014_ = sprlc;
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

      sprheb sprheb = (sprheb)object;
      if (this.spr_u201C_ != sprheb.spr_u201C_) {
         return false;
      }

      if (this.spr_u2019_ != sprheb.spr_u2019_) {
         return false;
      }

      if (this.spr_u203B_ != sprheb.spr_u203B_) {
         return false;
      }

      if (this.spr_u00A9_ != sprheb.spr_u00A9_) {
         return false;
      }

      if (this.spr_u2023_ != sprheb.spr_u2023_) {
         return false;
      }

      if (this.spr_u2031_ != sprheb.spr_u2031_) {
         return false;
      }

      if (this.spr_u00A7_ != sprheb.spr_u00A7_) {
         return false;
      }

      if (this.spr_u2021_ != sprheb.spr_u2021_) {
         return false;
      }

      if (this.spr_u2020_ != sprheb.spr_u2020_) {
         return false;
      }

      if (this.spr_u00AC_ != sprheb.spr_u00AC_) {
         return false;
      }

      if (this.spr_u2122_ != sprheb.spr_u2122_) {
         return false;
      }

      if (this.spr_u2022_ != sprheb.spr_u2022_) {
         return false;
      }

      if (this.spr_u203C_ != sprheb.spr_u203C_) {
         return false;
      }

      if (this.spr_u224B_ != sprheb.spr_u224B_) {
         return false;
      }

      if (this.spr_u00AE_ != sprheb.spr_u00AE_) {
         return false;
      }

      if (this.spr_u201D_ != sprheb.spr_u201D_) {
         return false;
      }

      if (this.spr_uFEFF__u2014_ == null) {
         if (sprheb.spr_uFEFF__u2014_ != null) {
            return false;
         }
      } else if (!this.spr_uFEFF__u2014_.spr_u2589_/* $VF was: spr▉ */().equals(sprheb.spr_uFEFF__u2014_.spr_u2589_/* $VF was: spr▉ */())) {
         return false;
      }

      if (this.spr_uFE3C_ != sprheb.spr_uFE3C_) {
         return false;
      } else if (this.spr_u2042_ != sprheb.spr_u2042_) {
         return false;
      } else if (this.spr_u2018_ != sprheb.spr_u2018_) {
         return false;
      } else if (this.spr_uFE34_ != sprheb.spr_uFE34_) {
         return false;
      } else if (this.spr_u00B6_ != sprheb.spr_u00B6_) {
         return false;
      } else if (!Arrays.equals(this.spr_uFE3B_, sprheb.spr_uFE3B_)) {
         return false;
      } else if (this.spr_u2046_ != sprheb.spr_u2046_) {
         return false;
      } else if (this.spr_u2026_ != sprheb.spr_u2026_) {
         return false;
      } else {
         return this.spr_u2013_ != sprheb.spr_u2013_ ? false : this.spr_u2030_ == sprheb.spr_u2030_;
      }
   }

   public sprheb spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      return this.spr_u2026_ == 0
         ? new sprheb(
            this.spr_u201C_, this.spr_u2013_, this.spr_u2031_, this.spr_u2122_, this.spr_u2023_, this.spr_u00A9_, this.spr_u00B6_, this.spr_uFE34_, this.spr_uFE3C_, this.spr_uFE3B_, this.spr_u2030_, this.spr_u201D_, this.spr_uFEFF__u2014_
         )
         : new sprheb(
            this.spr_u201C_,
            this.spr_u2013_,
            this.spr_u00A7_,
            this.spr_u2021_,
            this.spr_u2020_,
            this.spr_u2122_,
            this.spr_u2023_,
            this.spr_u00A9_,
            this.spr_u00B6_,
            this.spr_uFE34_,
            this.spr_uFE3C_,
            this.spr_uFE3B_,
            this.spr_u2030_,
            this.spr_u201D_,
            this.spr_uFEFF__u2014_
         );
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 5 << 1;
      int l1 = 4 << 4 ^ 2 << 2 ^ 3;
      int i2 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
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
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder(
         new StringBuilder()
            .insert(0, sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("{c]\u007fG}JdQcnlLlShJhL~\u0016C\u0003"))
            .append(this.spr_u201C_)
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bR\u0016"))
            .append(this.spr_u2013_)
            .toString()
      );
      StringBuilder stringbuilder1;
      if (this.spr_u2026_ == 0) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("-NbRtjtNh\u0003^w@nA{-Zk\u0003") + this.spr_u2031_);
      } else {
         stringbuilder1 = stringbuilder;
         stringbuilder.append(
            new StringBuilder()
               .insert(0, sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003[LGZ\u007fZ[F\u0016sylovhw\u000bGM\u0012\u0016"))
               .append(this.spr_u00A7_)
               .append(sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eiX?\u0003"))
               .append(this.spr_u2021_)
               .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bGM\u0010\u0016"))
               .append(this.spr_u2020_)
               .toString()
         );
      }

      stringbuilder1.append(
         new StringBuilder()
            .insert(0, sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eiS=\u0003"))
            .append(this.spr_u2122_)
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003OA\u0016"))
            .append(this.spr_u2023_)
            .append(sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001en\u0003"))
            .append(this.spr_u00A9_)
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bNBMhBGOXq\u0016"))
            .append(this.spr_u00B6_)
            .append(sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("-SdPN_aR~slMf\u0003"))
            .append(this.spr_uFE34_)
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003CBXKxFNG\u0016"))
            .append(this.spr_uFE3C_)
            .append(sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ee_~VLRj\u0003"))
            .append(this.spr_uFEFF__u2014_)
            .append(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bLBG\u0016"))
            .append(Arrays.toString(this.spr_uFE3B_))
            .append(sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("-M}_\u007fMh\u0003"))
            .append(this.spr_u2030_)
            .append(")")
            .toString()
      );
      return stringbuilder.toString();
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + this.spr_u201C_;
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + this.spr_u203B_;
      i = 31 * i + this.spr_u00A9_;
      i = 31 * i + this.spr_u2023_;
      i = 31 * i + this.spr_u2031_;
      i = 31 * i + this.spr_u00A7_;
      i = 31 * i + this.spr_u2021_;
      i = 31 * i + this.spr_u2020_;
      i = 31 * i + this.spr_u00AC_;
      i = 31 * i + this.spr_u2122_;
      i = 31 * i + this.spr_u2022_;
      i = 31 * i + this.spr_u203C_;
      i = 31 * i + this.spr_u224B_;
      i = 31 * i + this.spr_u00AE_;
      i = 31 * i + (this.spr_u201D_ ? 1231 : 1237);
      i = 31 * i + (this.spr_uFEFF__u2014_ == null ? 0 : this.spr_uFEFF__u2014_.spr_u2589_/* $VF was: spr▉ */().hashCode());
      i = 31 * i + (this.spr_uFE3C_ ? 1231 : 1237);
      i = 31 * i + this.spr_u2042_;
      i = 31 * i + this.spr_u2018_;
      i = 31 * i + this.spr_uFE34_;
      i = 31 * i + this.spr_u00B6_;
      i = 31 * i + Arrays.hashCode(this.spr_uFE3B_);
      i = 31 * i + this.spr_u2046_;
      i = 31 * i + this.spr_u2026_;
      i = 31 * i + this.spr_u2013_;
      return 31 * i + (this.spr_u2030_ ? 1231 : 1237);
   }

   public int spr_u2021__u203B_/* $VF was: spr‡※ */() {
      return this.spr_u2018_;
   }

   public sprheb(int i, int j, int k, int l, int i1, int j1, int k1, int l1, int i2, int j2, boolean k2, byte[] abyte, boolean l2, boolean i3, sprlc sprlc) {
      this.spr_u201C_ = i;
      this.spr_u2013_ = j;
      this.spr_u00A7_ = k;
      this.spr_u2021_ = l;
      this.spr_u2020_ = i1;
      this.spr_u2023_ = k1;
      this.spr_u2122_ = j1;
      this.spr_u00A9_ = l1;
      this.spr_u00B6_ = i2;
      this.spr_uFE34_ = j2;
      this.spr_uFE3C_ = (boolean)k2;
      this.spr_uFE3B_ = abyte;
      this.spr_u2030_ = (boolean)l2;
      this.spr_u201D_ = (boolean)i3;
      this.spr_u2026_ = 1;
      this.spr_uFEFF__u2014_ = sprlc;
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   public sprheb(InputStream inputstream) throws IOException {
      DataInputStream datainputstream;
      this.spr_u201C_ = (datainputstream = new DataInputStream(inputstream)).readInt();
      this.spr_u2013_ = datainputstream.readInt();
      this.spr_u2031_ = datainputstream.readInt();
      this.spr_u00A7_ = datainputstream.readInt();
      this.spr_u2021_ = datainputstream.readInt();
      this.spr_u2020_ = datainputstream.readInt();
      this.spr_u2023_ = datainputstream.readInt();
      this.spr_u2122_ = datainputstream.readInt();
      this.spr_u00A9_ = datainputstream.readInt();
      this.spr_u00B6_ = datainputstream.readInt();
      this.spr_uFE34_ = datainputstream.readInt();
      this.spr_uFE3C_ = datainputstream.readBoolean();
      byte[] abyte = new byte[3];
      boolean flag = true;
      this.spr_uFE3B_ = abyte;
      datainputstream.read(this.spr_uFE3B_);
      this.spr_u2030_ = datainputstream.readBoolean();
      this.spr_u201D_ = datainputstream.readBoolean();
      this.spr_u2026_ = datainputstream.read();
      String s = datainputstream.readUTF();
      sprheb sprheb;
      if ("SHA-512".equals(s)) {
         sprheb = this;
         this.spr_uFEFF__u2014_ = new sprvhd();
      } else {
         if ("SHA-256".equals(s)) {
            this.spr_uFEFF__u2014_ = new sprtfd();
         }

         sprheb = this;
      }

      sprheb.spr_u2523__u2013_/* $VF was: spr┣– */();
   }

   
       private /* synthetic */ void spr_u2523__u2013_() {
           sprheb sprheb2 = this;
           sprheb sprheb3 = this;
           sprheb3.spr_u2022_ = sprheb3.spr_u2031_;
           sprheb3.spr_u203C_ = sprheb3.spr_u00A7_;
           sprheb3.spr_u224B_ = sprheb3.spr_u2021_;
           sprheb3.spr_u00AE_ = sprheb3.spr_u2020_;
           this.spr_u00AC_ = this.spr_u201C_ / 3;
           this.spr_u2042_ = 1;
           this.spr_u2018_ = sprheb2.spr_u201C_ * 3 / 2 / 8 - this.spr_u2042_ - this.spr_u2023_ / 8 - 1;
           sprheb2.spr_u2019_ = (sprheb2.spr_u201C_ * 3 / 2 + 7) / 8 * 8 + 1;
           sprheb2.spr_u203B_ = sprheb2.spr_u201C_ - 1;
           sprheb2.spr_u2046_ = sprheb2.spr_u2023_;
       }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprheb recoveredValue0 = ((com.spire.presentation.packages.sprheb)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
