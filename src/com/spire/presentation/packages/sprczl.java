package com.spire.presentation.packages;


import com.spire.presentation.packages.sprajm;
import com.spire.presentation.packages.sprcim;
import com.spire.presentation.packages.sprgpk;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sproci;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

public class sprczl extends OutputStream {
   public byte[] spr_u00AC_;
   public boolean spr_uFE3B_;
   public int spr_u203B_;
   public boolean spr_u00A7_;
   public boolean spr_u2046_;
   public String spr_u2122_;
   public String spr_u2021_;
   public String spr_u2022_;
   public String spr_u00AE_;
   public String spr_u00A9_;
   public int spr_u2019_;
   public Hashtable<String, List<String>> spr_u00B6_;
   public int spr_u201C_;
   public String spr_u2018_;
   public static final String spr_u2020_ = "Version";
   public String spr_u2026_;
   private static final byte[] spr_u203C_;
   public OutputStream spr_u201D_;
   public sprcim spr_u2031_;

   public void spr_u250F__u2446_/* $VF was: spr┏⑆ */(String s, String s1) {
      if (s1 != null && s != null) {
         List list;
         if ((list = this.spr_u00B6_.get(s)) == null) {
            list = new ArrayList();
            this.spr_u00B6_.put(s, list);
         }

         list.add(s1);
      }
   }

   @Override
   public void flush() throws IOException {
   }

   public sprczl(OutputStream outputstream) {
      byte[] abyte = new byte[3];
      boolean flag = true;
      this.spr_u00AC_ = abyte;
      this.spr_u203B_ = 0;
      this.spr_u2031_ = new sprajm();
      this.spr_u201C_ = 0;
      this.spr_u00A7_ = true;
      this.spr_uFE3B_ = false;
      this.spr_u2046_ = false;
      this.spr_u00A9_ = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      this.spr_u2018_ = "-----BEGIN PGP ";
      this.spr_u2022_ = "-----";
      this.spr_u2021_ = "-----END PGP ";
      this.spr_u2026_ = "-----";
      this.spr_u2122_ = "BCPG v@RELEASE_NAME@";
      this.spr_u00B6_ = new Hashtable<>();
      this.spr_u201D_ = outputstream;
      if (this.spr_u00A9_ == null) {
         this.spr_u00A9_ = "\r\n";
      }

      this.spr_u2327__u2446_/* $VF was: spr⌧⑆ */("Version", this.spr_u2122_);
   }

   static {
      byte[] abyte = new byte[64];
      boolean flag = true;
      abyte[0] = 65;
      abyte[1] = 66;
      abyte[2] = 67;
      abyte[3] = 68;
      abyte[4] = 69;
      abyte[5] = 70;
      abyte[6] = 71;
      abyte[7] = 72;
      abyte[8] = 73;
      abyte[9] = 74;
      abyte[10] = 75;
      abyte[11] = 76;
      abyte[12] = 77;
      abyte[13] = 78;
      abyte[14] = 79;
      abyte[15] = 80;
      abyte[16] = 81;
      abyte[17] = 82;
      abyte[18] = 83;
      abyte[19] = 84;
      abyte[20] = 85;
      abyte[21] = 86;
      abyte[22] = 87;
      abyte[23] = 88;
      abyte[24] = 89;
      abyte[25] = 90;
      abyte[26] = 97;
      abyte[27] = 98;
      abyte[28] = 99;
      abyte[29] = 100;
      abyte[30] = 101;
      abyte[31] = 102;
      abyte[32] = 103;
      abyte[33] = 104;
      abyte[34] = 105;
      abyte[35] = 106;
      abyte[36] = 107;
      abyte[37] = 108;
      abyte[38] = 109;
      abyte[39] = 110;
      abyte[40] = 111;
      abyte[41] = 112;
      abyte[42] = 113;
      abyte[43] = 114;
      abyte[44] = 115;
      abyte[45] = 116;
      abyte[46] = 117;
      abyte[47] = 118;
      abyte[48] = 119;
      abyte[49] = 120;
      abyte[50] = 121;
      abyte[51] = 122;
      abyte[52] = 48;
      abyte[53] = 49;
      abyte[54] = 50;
      abyte[55] = 51;
      abyte[56] = 52;
      abyte[57] = 53;
      abyte[58] = 54;
      abyte[59] = 55;
      abyte[60] = 56;
      abyte[61] = 57;
      abyte[62] = 43;
      abyte[63] = 47;
      spr_u203C_ = abyte;
   }

   public void spr_u2327__u2446_/* $VF was: spr⌧⑆ */(String s, String s1) {
      if (s1 == null) {
         this.spr_u00B6_.remove(s);
      } else {
         List list;
         List list1;
         if ((list = this.spr_u00B6_.get(s)) == null) {
            ArrayList arraylist = new ArrayList();
            list1 = arraylist;
            this.spr_u00B6_.put(s, arraylist);
         } else {
            list1 = list;
            list.clear();
         }

         list1.add(s1);
      }
   }

   public void spr_u232E__u2476_/* $VF was: spr⌮⑶ */() {
      List list;
      List list1 = list = this.spr_u00B6_.get("Version");
      this.spr_u00B6_.clear();
      if (list1 != null) {
         this.spr_u00B6_.put("Version", list);
      }
   }

   public void spr_u2579__u2476_/* $VF was: spr╹⑶ */(int i) throws IOException {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = i;
      this.spr_u258D__u2476_/* $VF was: spr▍⑶ */(aint);
   }

   public void spr_u3004__u2476_/* $VF was: spr〄⑶ */() {
      this.spr_uFE3B_ = false;
   }

   public void spr_u258D__u2476_/* $VF was: spr▍⑶ */(int... aint) throws IOException {
      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder(
            sprgpk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "eieie\u0006\r\u0003\u0001\nh\u0014\u000f\u0014h\u0017\u0001\u0003\u0006\u0001\fd\u0005\u0001\u001b\u0017\t\u0003\rieiei"
            )
         ))
         .append(this.spr_u00A9_);
      int[] aint1 = aint;
      int i = aint1.length;

      int j;
      for (int j1 = j = 0; j1 < i; j1 = j) {
         int k;
         String s;
         StringBuilder stringbuilder1;
         switch (k = aint1[j]) {
            case 1:

               s = "MD5";
               stringbuilder1 = stringbuilder;
               break;
            case 2:
               s = "SHA1";
               stringbuilder1 = stringbuilder;
               break;
            case 3:
               s = "RIPEMD160";
               stringbuilder1 = stringbuilder;
               break;
            case 4:
            case 6:
            case 7:
            case 13:
            default:
               throw new IOException(
                  new StringBuilder()
                     .insert(0, sprgpk.spr_u2156__u201C_/* $VF was: spr⅖“ */("=*#*'3&d %;,h%$#'6!0 )h0)#h-&d*!/-&\u0007$!)6\u001c!00rd"))
                     .append(k)
                     .toString()
               );
            case 5:
               s = sprgpk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\fv");
               stringbuilder1 = stringbuilder;
               break;
            case 8:
               s = "SHA256";
               stringbuilder1 = stringbuilder;
               break;
            case 9:
               s = "SHA384";
               stringbuilder1 = stringbuilder;
               break;
            case 10:
               s = "SHA512";
               stringbuilder1 = stringbuilder;
               break;
            case 11:
               s = sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\*NP=V");
               stringbuilder1 = stringbuilder;
               break;
            case 12:
               s = "SHA3-256";
               stringbuilder1 = stringbuilder;
               break;
            case 14:
               s = sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\*NQ\"W>P");
               stringbuilder1 = stringbuilder;
         }

         StringBuilder stringbuilder2 = stringbuilder1.append(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0003|\n5B")).append(s);
         j++;
         stringbuilder2.append(this.spr_u00A9_);
      }

      stringbuilder.append(this.spr_u00A9_);
      int l = 0;

      for (int i1 = l; i1 != stringbuilder.length(); i1 = l) {
         this.spr_u201D_.write(stringbuilder.charAt(l++));
      }

      this.spr_uFE3B_ = true;
      this.spr_u2046_ = true;
      this.spr_u2019_ = 0;
   }

   @Override
   public void close() throws IOException {
      if (this.spr_u00AE_ != null) {
         if (this.spr_u203B_ > 0) {
            int i;
            for (int j2 = i = 0; j2 < this.spr_u203B_; j2 = i) {
               byte b0 = this.spr_u00AC_[i];
               i++;
               this.spr_u2031_.spr_u2586__u2476_/* $VF was: spr▆⑶ */(b0 & 255);
            }

            spr_u2153__u2476_/* $VF was: spr⅓⑶ */(this.spr_u201D_, this.spr_u00AC_, this.spr_u203B_);
         }

         int k;
         for (int l = k = 0; l != this.spr_u00A9_.length(); l = k) {
            this.spr_u201D_.write(this.spr_u00A9_.charAt(k++));
         }

         this.spr_u201D_.write(61);
         k = this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
         this.spr_u00AC_[0] = (byte)(k >>> 16);
         this.spr_u00AC_[1] = (byte)(k >>> 8);
         this.spr_u00AC_[2] = (byte)k;
         spr_u2542__u2476_/* $VF was: spr╂⑶ */(this.spr_u201D_, this.spr_u00AC_);

         int j;
         for (int i1 = j = 0; i1 != this.spr_u00A9_.length(); i1 = j) {
            this.spr_u201D_.write(this.spr_u00A9_.charAt(j++));
         }

         for (int j1 = j = 0; j1 != this.spr_u2021_.length(); j1 = j) {
            this.spr_u201D_.write(this.spr_u2021_.charAt(j++));
         }

         for (int k1 = j = 0; k1 != this.spr_u00AE_.length(); k1 = j) {
            this.spr_u201D_.write(this.spr_u00AE_.charAt(j++));
         }

         for (int l1 = j = 0; l1 != this.spr_u2026_.length(); l1 = j) {
            this.spr_u201D_.write(this.spr_u2026_.charAt(j++));
         }

         for (int i2 = j = 0; i2 != this.spr_u00A9_.length(); i2 = j) {
            this.spr_u201D_.write(this.spr_u00A9_.charAt(j++));
         }

         this.spr_u201D_.flush();
         this.spr_u00AE_ = null;
         this.spr_u00A7_ = true;
      }
   }

   public sprczl(OutputStream outputstream, Hashtable<String, String> hashtable) {
      this(outputstream);
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = hashtable.keys();

      while (enumeration1.hasMoreElements()) {
         String s = (String)enumeration.nextElement();
         ArrayList arraylist = new ArrayList();
         enumeration1 = enumeration;
         arraylist.add(hashtable.get(s));
         this.spr_u00B6_.put(s, arraylist);
      }
   }

   public void spr_u250F__u2476_/* $VF was: spr┏⑶ */() {
      this.spr_u00B6_.clear();
   }

   @Override
   public void write(int i) throws IOException {
      if (this.spr_uFE3B_) {
         this.spr_u201D_.write(i);
         if (this.spr_u2046_) {
            if (i != 10 || this.spr_u2019_ != 13) {
               this.spr_u2046_ = false;
            }

            if (i == 45) {
               this.spr_u201D_.write(32);
               this.spr_u201D_.write(45);
            }
         }

         if (i == 13 || i == 10 && this.spr_u2019_ != 13) {
            this.spr_u2046_ = true;
         }

         this.spr_u2019_ = i;
      } else {
         if (this.spr_u00A7_) {
            boolean flag = (i & 64) != 0;
            int j = 0;
            switch (flag ? (j = i & 63) : (i & 63) >> 2) {
               case 2:

                  this.spr_u00AE_ = "SIGNATURE";
                  break;
               case 3:
               case 4:
               default:
                  this.spr_u00AE_ = "MESSAGE";
                  break;
               case 5:
                  this.spr_u00AE_ = "PRIVATE KEY BLOCK";
                  break;
               case 6:
                  this.spr_u00AE_ = "PUBLIC KEY BLOCK";
            }

            int k;
            for (int k2 = k = 0; k2 != this.spr_u2018_.length(); k2 = k) {
               this.spr_u201D_.write(this.spr_u2018_.charAt(k++));
            }

            for (int j1 = k = 0; j1 != this.spr_u00AE_.length(); j1 = k) {
               this.spr_u201D_.write(this.spr_u00AE_.charAt(k++));
            }

            for (int k1 = k = 0; k1 != this.spr_u2022_.length(); k1 = k) {
               this.spr_u201D_.write(this.spr_u2022_.charAt(k++));
            }

            for (int l1 = k = 0; l1 != this.spr_u00A9_.length(); l1 = k) {
               this.spr_u201D_.write(this.spr_u00A9_.charAt(k++));
            }

            if (this.spr_u00B6_.containsKey("Version")) {
               this.spr_u2327__u2476_/* $VF was: spr⌧⑶ */("Version", this.spr_u00B6_.get("Version").get(0));
            }

            Enumeration enumeration = this.spr_u00B6_.keys();

            while (enumeration.hasMoreElements()) {
               String s;
               Iterator iterator;
               if (!(s = (String)enumeration.nextElement()).equals("Version")) {
                  for (Iterator iterator1 = iterator = this.spr_u00B6_.get(s).iterator(); iterator1.hasNext(); iterator1 = iterator) {
                     this.spr_u2327__u2476_/* $VF was: spr⌧⑶ */(s, (String)iterator.next());
                  }
               }
            }

            int i1;
            for (int i2 = i1 = 0; i2 != this.spr_u00A9_.length(); i2 = i1) {
               this.spr_u201D_.write(this.spr_u00A9_.charAt(i1++));
            }

            this.spr_u00A7_ = false;
         }

         if (this.spr_u203B_ == 3) {
            this.spr_u2031_.spr_u2243__u2476_/* $VF was: spr≃⑶ */(this.spr_u00AC_, 0);
            spr_u2542__u2476_/* $VF was: spr╂⑶ */(this.spr_u201D_, this.spr_u00AC_);
            this.spr_u203B_ = 0;
            int l;
            if ((++this.spr_u201C_ & 15) == 0) {
               for (int j2 = l = 0; j2 != this.spr_u00A9_.length(); j2 = l) {
                  this.spr_u201D_.write(this.spr_u00A9_.charAt(l++));
               }
            }
         }

         this.spr_u00AC_[this.spr_u203B_++] = (byte)i;
      }
   }

   private /* synthetic */ void spr_u2327__u2476_(String arg0, String arg1) throws IOException {
        int n;
        int n2 = n = 0;
        while (n2 != arg0.length()) {
            this.spr_u201D_.write(arg0.charAt(n++));
            n2 = n;
        }
        sprczl sprczl2 = this;
        sprczl2.spr_u201D_.write(58);
        sprczl2.spr_u201D_.write(32);
        sprczl2.spr_u201D_.write(sprkoe.spr_u2026__u2021_((String)arg1));
        int n3 = n = 0;
        while (n3 != this.spr_u00A9_.length()) {
            sprczl sprczl3 = this;
            sprczl3.spr_u201D_.write(sprczl3.spr_u00A9_.charAt(n++));
            n3 = n;
        }
    }

   private static /* synthetic */ void spr_u2542__u2476_(OutputStream arg0, byte[] arg1) throws IOException {
        int n = arg1[0] & 0xFF;
        int n2 = arg1[1] & 0xFF;
        int n3 = arg1[2] & 0xFF;
        OutputStream outputStream = arg0;
        outputStream.write(spr_u203C_[n >>> 2 & 0x3F]);
        outputStream.write(spr_u203C_[(n << 4 | n2 >>> 4) & 0x3F]);
        outputStream.write(spr_u203C_[(n2 << 2 | n3 >>> 6) & 0x3F]);
        outputStream.write(spr_u203C_[n3 & 0x3F]);
    }


    private static  void spr_u2153__u2476_(OutputStream arg0, byte[] arg1, int arg2) throws IOException {
        switch (arg2) {
            case 1: {
                int n = arg1[0] & 0xFF;
                OutputStream outputStream = arg0;
                OutputStream outputStream2 = arg0;
                outputStream2.write(spr_u203C_[n >>> 2 & 0x3F]);
                outputStream2.write(spr_u203C_[n << 4 & 0x3F]);
                outputStream.write(61);
                outputStream.write(61);
                return;
            }
            case 2: {
                int n = arg1[0] & 0xFF;
                int n2 = arg1[1] & 0xFF;
                OutputStream outputStream = arg0;
                arg0.write(spr_u203C_[n >>> 2 & 0x3F]);
                outputStream.write(spr_u203C_[(n << 4 | n2 >>> 4) & 0x3F]);
                outputStream.write(spr_u203C_[n2 << 2 & 0x3F]);
                outputStream.write(61);
                return;
            }
            case 3: {
                int n = arg1[0] & 0xFF;
                int n3 = arg1[1] & 0xFF;
                int n4 = arg1[2] & 0xFF;
                OutputStream outputStream = arg0;
                outputStream.write(spr_u203C_[n >>> 2 & 0x3F]);
                outputStream.write(spr_u203C_[(n << 4 | n3 >>> 4) & 0x3F]);
                outputStream.write(spr_u203C_[(n3 << 2 | n4 >>> 6) & 0x3F]);
                outputStream.write(spr_u203C_[n4 & 0x3F]);
                return;
            }
        }
        throw new IOException(sprgpk.spr_u2156__u201C_("=*#*'3&d$!&#<,h-&d-*++,!"));
    }
}
