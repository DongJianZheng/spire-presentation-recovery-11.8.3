package com.spire.presentation.packages;


import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprebn;
import com.spire.presentation.packages.sprjtba;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sproen;
import com.spire.presentation.packages.sprose;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpzm;
import com.spire.presentation.packages.sprqbn;
import com.spire.presentation.packages.sprxgf;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;

public class sprjzm extends sprxgf {
   private byte[] spr_u2026_;
   private final String spr_u203C_;
   public static final sprqbn spr_u201D_ = new sprebn(sprjzm.class, 13);
   private static final long spr_u2031_ = 72057594037927808L;

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode();
   }

   public static sprjzm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprjzm)) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprjzm) {
               return (sprjzm)sprxgf;
            }
         } else if (object instanceof byte[]) {
            byte[] abyte = (byte[])object;

            try {
               return (sprjzm)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u001em\u0011`\u001dhXx\u0017,\u001bc\u0016\u007f\f~\ro\f,\ni\u0014m\fe\u000eiXC1HXj\nc\u0015,\u001au\fi#QB,"
                        )
                     )
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("$e!l*h!)\"k'l.}m`#)*l9@#z9h#j(3m")).append(object.getClass().getName()).toString()
         );
      } else {
         return (sprjzm)object;
      }
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   public static void spr_u2120__u21A0_/* $VF was: spr℠↠ */(ByteArrayOutputStream bytearrayoutputstream, BigInteger biginteger) {
      int i;
      if ((i = (biginteger.bitLength() + 6) / 7) == 0) {
         bytearrayoutputstream.write(0);
      } else {
         BigInteger biginteger1 = biginteger;
         byte[] abyte1 = new byte[i];
         boolean flag = true;
         byte[] abyte = abyte1;

         int j;
         for (int k = j = i - 1; k >= 0; k = j) {
            int l = j;
            byte b0 = (byte)(biginteger1.intValue() | 128);
            j--;
            abyte[l] = b0;
            biginteger1 = biginteger1.shiftRight(7);
         }

         abyte[i - 1] = (byte)(abyte[i - 1] & 127);
         bytearrayoutputstream.write(abyte, 0, abyte.length);
      }
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 13, this.spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */());
   }

   @Override
   public String toString() {
      return this.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u203C_;
   }

   public static void spr_u222C__u21C7_/* $VF was: spr∬⇇ */(ByteArrayOutputStream bytearrayoutputstream, long i) {
      byte[] abyte1 = new byte[9];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j = 8;
      long k = i;

      for (abyte[j] = (byte)((int)i & 127); k >= 128L; k = i) {
         j--;
         i >>= 7;
         abyte[j] = (byte)((int)i | 128);
      }

      bytearrayoutputstream.write(abyte, j, 9 - j);
   }

   

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (this == sprxgf) {
         return true;
      }

      if (!(sprxgf instanceof sprjzm)) {
         return false;
      }

      sprjzm sprjzm = (sprjzm)sprxgf;
      return this.spr_u203C_.equals(sprjzm.spr_u203C_);
   }

   public static sprjzm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprjzm)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */().length);
   }

   public static com.spire.presentation.packages.sprjzm spr_u222B__u232D_(byte[] arg0, boolean arg1) {
      com.spire.presentation.packages.sprjzm recoveredValue1 = new com.spire.presentation.packages.sprjzm((byte[])(arg0), (boolean)(arg1));
      return (com.spire.presentation.packages.sprjzm)(recoveredValue1);
   }

   public sprjzm spr_uFE34__u21AE_/* $VF was: spr︴↮ */(String s) {
      return new sprjzm(this, s);
   }

   

   public static sprjzm spr_u253C__u2500_/* $VF was: spr┼─ */(byte[] abyte) {
      return spr_u222B__u232D_/* $VF was: spr∫⌭ */(abyte, true);
   }

   public static boolean spr_u250F__u2502_/* $VF was: spr┏│ */(String s, int i) {
      int j = 0;
      int k = s.length();

      while (--k >= i) {
         char c0;
         if ((c0 = s.charAt(k)) != '.') {
            if ('0' > c0 || c0 > '9') {
               return false;
            }

            j++;
         } else {
            if (0 == j || j > 1 && s.charAt(k + 1) == '0') {
               return false;
            }

            j = 0;
         }
      }

      return 0 != j && (j <= 1 || s.charAt(k + 1) != '0');
   }

   private synchronized byte[] spr_u322D__u20DF__u21C6_() {
      byte[] recoveredValue0 = this.spr_u2026_;
      if (recoveredValue0 != null) {
         byte[] recoveredValue1 = this.spr_u2026_;
         return (byte[])(recoveredValue1);
      } else {
         java.io.ByteArrayOutputStream recoveredValue3 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue4 = recoveredValue3;
         this.spr_u3004__u21AE_((java.io.ByteArrayOutputStream)(recoveredValue4));
         byte[] recoveredValue5 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
         this.spr_u2026_ = recoveredValue5;
         byte[] recoveredValue6 = this.spr_u2026_;
         return (byte[])(recoveredValue6);
      }
   }

   private void spr_u3004__u21AE_(java.io.ByteArrayOutputStream arg0) {
      com.spire.presentation.packages.sprpzm recoveredValue2 = new com.spire.presentation.packages.sprpzm((java.lang.String)((((com.spire.presentation.packages.sprjzm)(this)).spr_u203C_)));
      com.spire.presentation.packages.sprpzm recoveredValue3 = recoveredValue2;
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u2031__u21AE_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u3028__u21AE_();
            java.lang.String recoveredValue7 = recoveredValue6;
            int recoveredValue8 = ((java.lang.String)(recoveredValue6)).length();
            if (recoveredValue8 > 18) {
               java.math.BigInteger recoveredValue10 = new java.math.BigInteger((java.lang.String)(recoveredValue7));
               com.spire.presentation.packages.sprjzm.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue10));
               continue looprecoveredValue4;
            } else {
               long recoveredValue11 = java.lang.Long.parseLong((java.lang.String)(recoveredValue7));
               com.spire.presentation.packages.sprjzm.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue11));
               continue looprecoveredValue4;
            }
         }
      }
   }


   public sprjzm(java.lang.String arg0) {
      super();
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprjtba.spr_u2156__u201C_((java.lang.String)(("+\u0011h\u001db\fe\u001ee\u001d~_,\u001bm\u0016b\u0017xXn\u001d,\u0016y\u0014`"))))));
         throw recoveredValue3;
      }
      boolean recoveredValue4 = com.spire.presentation.packages.sprjzm.spr_u250F__u2502_((java.lang.String)(arg0), (int)(0));
      if (!((recoveredValue4 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)((">}?`#nm"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sprjtba.spr_u2156__u201C_((java.lang.String)((",\u0016c\f,\u0019,\ni\u0014m\fe\u000eiXC1H"))))))))).toString())));
         throw recoveredValue16;
      }
      this.spr_u203C_ = arg0;
      return;
   }

   public sprjzm(com.spire.presentation.packages.sprjzm arg0, java.lang.String arg1) {
      super();
      boolean recoveredValue0 = com.spire.presentation.packages.sprjzm.spr_u250F__u2502_((java.lang.String)(arg1), (int)(0));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprose.spr_u2156__u201C_((java.lang.String)((">}?`#nm"))))))))).append((java.lang.String)(arg1))))).append((java.lang.String)((com.spire.presentation.packages.sprjtba.spr_u2156__u201C_((java.lang.String)((",\u0016c\f,\u0019,\u000em\u0014e\u001c,7E<,\u001a~\u0019b\u001bd"))))))))).toString())));
         throw recoveredValue12;
      }
      java.lang.StringBuilder recoveredValue14 = new java.lang.StringBuilder();
      java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprjzm)(arg0)).spr_u2539__u2018_();
      java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue14)).insert((int)(0), (java.lang.String)(recoveredValue15));
      java.lang.String recoveredValue17 = ".";
      java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue16)).append((java.lang.String)(recoveredValue17));
      java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue18)).append((java.lang.String)(arg1));
      java.lang.String recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue19)).toString();
      this.spr_u203C_ = recoveredValue20;
      return;
   }

   private sprjzm(byte[] arg0, boolean arg1) {
      super();
      java.lang.StringBuffer recoveredValue1 = new java.lang.StringBuffer();
      java.lang.StringBuffer recoveredValue2 = recoveredValue1;
      long recoveredValue3 = 0L;
      java.lang.Object recoveredValue4 = null;
      int recoveredValue5 = 1;
      int recoveredValue6 = 0;
      long recoveredValue7 = (long)(recoveredValue3);
      java.math.BigInteger recoveredValue8 = (java.math.BigInteger)((java.math.BigInteger)(recoveredValue4));
      int recoveredValue9 = (int)(recoveredValue5);
      int recoveredValue10 = (int)(recoveredValue6);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = arg0.length;
         if (recoveredValue11 == recoveredValue13) {
            java.lang.String recoveredValue14 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
            this.spr_u203C_ = recoveredValue14;
            if ((arg1 ? 1 : 0) == 0) {
               this.spr_u2026_ = arg0;
               return;
            } else {
               byte[] recoveredValue15 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
               this.spr_u2026_ = recoveredValue15;
               return;
            }
         } else {
            byte recoveredValue16 = arg0[recoveredValue10];
            int recoveredValue17 = (recoveredValue16 & 255);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (recoveredValue7 > 72057594037927808L ? 1 : recoveredValue7 == 72057594037927808L ? 0 : -1);
            if (recoveredValue19 > 0) {
               if (recoveredValue8 != null) {
                  int recoveredValue20 = (recoveredValue18 & 127);
                  long recoveredValue21 = (long)(recoveredValue20);
                  java.math.BigInteger recoveredValue22 = java.math.BigInteger.valueOf((long)(recoveredValue21));
                  java.math.BigInteger recoveredValue23 = ((java.math.BigInteger)(recoveredValue8)).or((java.math.BigInteger)(recoveredValue22));
                  java.math.BigInteger recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = (recoveredValue18 & 128);
                  if (recoveredValue25 != 0) {
                     java.math.BigInteger recoveredValue26 = ((java.math.BigInteger)(recoveredValue24)).shiftLeft((int)(7));
                     java.math.BigInteger recoveredValue27 = recoveredValue26;
                     int recoveredValue28 = recoveredValue10 + (1);
                     long recoveredValue29 = (long)(recoveredValue7);
                     java.math.BigInteger recoveredValue30 = (java.math.BigInteger)(recoveredValue27);
                     int recoveredValue31 = (int)(recoveredValue9);
                     int recoveredValue32 = (int)(recoveredValue28);
                     int recoveredValue33 = (int)(recoveredValue28);
                     recoveredValue7 = recoveredValue29;
                     recoveredValue8 = recoveredValue30;
                     recoveredValue9 = recoveredValue31;
                     recoveredValue10 = recoveredValue32;
                     recoveredValue11 = recoveredValue33;
                     continue looprecoveredValue12;
                  } else {
                     if (recoveredValue9 == 0) {
                        java.lang.StringBuffer recoveredValue34 = ((java.lang.StringBuffer)(recoveredValue2)).append((char)((char)(46)));
                        java.lang.StringBuffer recoveredValue35 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.Object)(recoveredValue24));
                        java.lang.Object recoveredValue36 = null;
                        long recoveredValue37 = 0L;
                        int recoveredValue38 = recoveredValue10 + (1);
                        long recoveredValue39 = (long)(recoveredValue37);
                        java.math.BigInteger recoveredValue40 = (java.math.BigInteger)((java.math.BigInteger)(recoveredValue36));
                        int recoveredValue41 = (int)(recoveredValue9);
                        int recoveredValue42 = (int)(recoveredValue38);
                        int recoveredValue43 = (int)(recoveredValue38);
                        recoveredValue7 = recoveredValue39;
                        recoveredValue8 = recoveredValue40;
                        recoveredValue9 = recoveredValue41;
                        recoveredValue10 = recoveredValue42;
                        recoveredValue11 = recoveredValue43;
                        continue looprecoveredValue12;
                     } else {
                        int recoveredValue44 = 0;
                        java.lang.StringBuffer recoveredValue45 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.Object)(recoveredValue24));
                        java.lang.Object recoveredValue46 = null;
                        long recoveredValue47 = 0L;
                        int recoveredValue48 = recoveredValue10 + (1);
                        long recoveredValue49 = (long)(recoveredValue47);
                        java.math.BigInteger recoveredValue50 = (java.math.BigInteger)((java.math.BigInteger)(recoveredValue46));
                        int recoveredValue51 = (int)(recoveredValue44);
                        int recoveredValue52 = (int)(recoveredValue48);
                        int recoveredValue53 = (int)(recoveredValue48);
                        recoveredValue7 = recoveredValue49;
                        recoveredValue8 = recoveredValue50;
                        recoveredValue9 = recoveredValue51;
                        recoveredValue10 = recoveredValue52;
                        recoveredValue11 = recoveredValue53;
                        continue looprecoveredValue12;
                     }
                  }
               } else {
                  java.math.BigInteger recoveredValue54 = java.math.BigInteger.valueOf((long)(recoveredValue7));
                  java.math.BigInteger recoveredValue55 = recoveredValue54;
                  int recoveredValue56 = (recoveredValue18 & 127);
                  long recoveredValue57 = (long)(recoveredValue56);
                  java.math.BigInteger recoveredValue58 = java.math.BigInteger.valueOf((long)(recoveredValue57));
                  java.math.BigInteger recoveredValue59 = ((java.math.BigInteger)(recoveredValue55)).or((java.math.BigInteger)(recoveredValue58));
                  java.math.BigInteger recoveredValue60 = recoveredValue59;
                  int recoveredValue61 = (recoveredValue18 & 128);
                  if (recoveredValue61 != 0) {
                     java.math.BigInteger recoveredValue62 = ((java.math.BigInteger)(recoveredValue60)).shiftLeft((int)(7));
                     java.math.BigInteger recoveredValue63 = recoveredValue62;
                     int recoveredValue64 = recoveredValue10 + (1);
                     long recoveredValue65 = (long)(recoveredValue7);
                     java.math.BigInteger recoveredValue66 = (java.math.BigInteger)(recoveredValue63);
                     int recoveredValue67 = (int)(recoveredValue9);
                     int recoveredValue68 = (int)(recoveredValue64);
                     int recoveredValue69 = (int)(recoveredValue64);
                     recoveredValue7 = recoveredValue65;
                     recoveredValue8 = recoveredValue66;
                     recoveredValue9 = recoveredValue67;
                     recoveredValue10 = recoveredValue68;
                     recoveredValue11 = recoveredValue69;
                     continue looprecoveredValue12;
                  } else {
                     if (recoveredValue9 == 0) {
                        java.lang.StringBuffer recoveredValue70 = ((java.lang.StringBuffer)(recoveredValue2)).append((char)((char)(46)));
                        java.lang.StringBuffer recoveredValue71 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.Object)(recoveredValue60));
                        java.lang.Object recoveredValue72 = null;
                        long recoveredValue73 = 0L;
                        int recoveredValue74 = recoveredValue10 + (1);
                        long recoveredValue75 = (long)(recoveredValue73);
                        java.math.BigInteger recoveredValue76 = (java.math.BigInteger)((java.math.BigInteger)(recoveredValue72));
                        int recoveredValue77 = (int)(recoveredValue9);
                        int recoveredValue78 = (int)(recoveredValue74);
                        int recoveredValue79 = (int)(recoveredValue74);
                        recoveredValue7 = recoveredValue75;
                        recoveredValue8 = recoveredValue76;
                        recoveredValue9 = recoveredValue77;
                        recoveredValue10 = recoveredValue78;
                        recoveredValue11 = recoveredValue79;
                        continue looprecoveredValue12;
                     } else {
                        int recoveredValue80 = 0;
                        java.lang.StringBuffer recoveredValue81 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.Object)(recoveredValue60));
                        java.lang.Object recoveredValue82 = null;
                        long recoveredValue83 = 0L;
                        int recoveredValue84 = recoveredValue10 + (1);
                        long recoveredValue85 = (long)(recoveredValue83);
                        java.math.BigInteger recoveredValue86 = (java.math.BigInteger)((java.math.BigInteger)(recoveredValue82));
                        int recoveredValue87 = (int)(recoveredValue80);
                        int recoveredValue88 = (int)(recoveredValue84);
                        int recoveredValue89 = (int)(recoveredValue84);
                        recoveredValue7 = recoveredValue85;
                        recoveredValue8 = recoveredValue86;
                        recoveredValue9 = recoveredValue87;
                        recoveredValue10 = recoveredValue88;
                        recoveredValue11 = recoveredValue89;
                        continue looprecoveredValue12;
                     }
                  }
               }
            } else {
               int recoveredValue90 = (recoveredValue18 & 127);
               long recoveredValue91 = (long)(recoveredValue90);
               long recoveredValue92 = (recoveredValue7 + recoveredValue91);
               long recoveredValue93 = recoveredValue92;
               int recoveredValue94 = (recoveredValue18 & 128);
               if (recoveredValue94 != 0) {
                  long recoveredValue95 = (recoveredValue93 << 7);
                  long recoveredValue96 = recoveredValue95;
                  int recoveredValue97 = recoveredValue10 + (1);
                  long recoveredValue98 = (long)(recoveredValue96);
                  java.math.BigInteger recoveredValue99 = (java.math.BigInteger)(recoveredValue8);
                  int recoveredValue100 = (int)(recoveredValue9);
                  int recoveredValue101 = (int)(recoveredValue97);
                  int recoveredValue102 = (int)(recoveredValue97);
                  recoveredValue7 = recoveredValue98;
                  recoveredValue8 = recoveredValue99;
                  recoveredValue9 = recoveredValue100;
                  recoveredValue10 = recoveredValue101;
                  recoveredValue11 = recoveredValue102;
                  continue looprecoveredValue12;
               } else {
                  if (recoveredValue9 == 0) {
                     java.lang.StringBuffer recoveredValue103 = ((java.lang.StringBuffer)(recoveredValue2)).append((char)((char)(46)));
                     java.lang.StringBuffer recoveredValue104 = ((java.lang.StringBuffer)(recoveredValue2)).append((long)(recoveredValue93));
                     long recoveredValue105 = 0L;
                     int recoveredValue106 = recoveredValue10 + (1);
                     long recoveredValue107 = (long)(recoveredValue105);
                     java.math.BigInteger recoveredValue108 = (java.math.BigInteger)(recoveredValue8);
                     int recoveredValue109 = (int)(recoveredValue9);
                     int recoveredValue110 = (int)(recoveredValue106);
                     int recoveredValue111 = (int)(recoveredValue106);
                     recoveredValue7 = recoveredValue107;
                     recoveredValue8 = recoveredValue108;
                     recoveredValue9 = recoveredValue109;
                     recoveredValue10 = recoveredValue110;
                     recoveredValue11 = recoveredValue111;
                     continue looprecoveredValue12;
                  } else {
                     int recoveredValue112 = 0;
                     java.lang.StringBuffer recoveredValue113 = ((java.lang.StringBuffer)(recoveredValue2)).append((long)(recoveredValue93));
                     long recoveredValue114 = 0L;
                     int recoveredValue115 = recoveredValue10 + (1);
                     long recoveredValue116 = (long)(recoveredValue114);
                     java.math.BigInteger recoveredValue117 = (java.math.BigInteger)(recoveredValue8);
                     int recoveredValue118 = (int)(recoveredValue112);
                     int recoveredValue119 = (int)(recoveredValue115);
                     int recoveredValue120 = (int)(recoveredValue115);
                     recoveredValue7 = recoveredValue116;
                     recoveredValue8 = recoveredValue117;
                     recoveredValue9 = recoveredValue118;
                     recoveredValue10 = recoveredValue119;
                     recoveredValue11 = recoveredValue120;
                     continue looprecoveredValue12;
                  }
               }
            }
         }
      }
   }
}
