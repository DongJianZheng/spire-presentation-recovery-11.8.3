package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class sprlem extends sprxgf {
   private byte[] spr_u2020_;
   public static final sprqbn spr_u2026_ = new sprvfn(sprlem.class, 6);
   private static final long spr_u203C_ = 72057594037927808L;
   private final String spr_u201D_;
   private static final ConcurrentMap<sprjbn, sprlem> spr_u2031_ = new ConcurrentHashMap<>();

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (sprxgf == this) {
         return true;
      } else {
         return !(sprxgf instanceof sprlem) ? false : this.spr_u201D_.equals(((sprlem)sprxgf).spr_u201D_);
      }
   }

   public boolean spr_u251D__u2500_/* $VF was: spr┝─ */(sprlem sprlem) {
      String s = this.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      String s1 = sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      return s.length() > s1.length() && s.charAt(s1.length()) == '.' && s.startsWith(s1);
   }

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 6, this.spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */());
   }

   @Override
   public String toString() {
      return this.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode();
   }

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u201D_;
   }

   public static sprlem spr_u222B__u232D_/* $VF was: spr∫⌭ */(byte[] abyte, boolean i) {
      sprjbn sprjbn = new sprjbn(abyte);
      sprlem sprlem;
      return (sprlem = spr_u2031_.get(sprjbn)) == null ? new sprlem(abyte, (boolean)i) : sprlem;
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */().length);
   }

   public static sprlem spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      sprxgf sprxgf;
      return !i
            && !sprnvm.spr_u322D__u20DF__u2501_/* $VF was: spr㈭⃟━ */()
            && 128 == sprnvm.spr_u251D__u2013_/* $VF was: spr┝– */()
            && !((sprxgf = sprnvm.spr_u2444__u2502_/* $VF was: spr⑄│ */().spr_u201C_/* $VF was: spr“ */()) instanceof sprlem)
         ? spr_u253C__u2500_/* $VF was: spr┼─ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : (sprlem)spr_u2026_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public sprlem(byte[] abyte, boolean i) {
      StringBuffer stringbuffer = new StringBuffer();
      long j = 0L;
      BigInteger biginteger = null;
      boolean flag = true;

      int k;
      for (int i1 = k = 0; i1 != abyte.length; i1 = ++k) {
         int l = abyte[k] & 255;
         if (j <= 72057594037927808L) {
            j += l & 127;
            if ((l & 128) == 0) {
               if (flag) {
                  if (j < 40L) {
                     stringbuffer.append('0');
                  } else if (j < 80L) {
                     stringbuffer.append('1');
                     j -= 40L;
                  } else {
                     stringbuffer.append('2');
                     j -= 80L;
                  }

                  flag = false;
               }

               stringbuffer.append('.');
               stringbuffer.append(j);
               j = 0L;
            } else {
               j <<= 7;
            }
         } else {
            if (biginteger == null) {
               biginteger = BigInteger.valueOf(j);
            }

            biginteger = biginteger.or(BigInteger.valueOf(l & 127));
            if ((l & 128) == 0) {
               if (flag) {
                  stringbuffer.append('2');
                  biginteger = biginteger.subtract(BigInteger.valueOf(80L));
                  flag = false;
               }

               stringbuffer.append('.');
               stringbuffer.append(biginteger);
               biginteger = null;
               j = 0L;
            } else {
               biginteger = biginteger.shiftLeft(7);
            }
         }
      }

      this.spr_u201D_ = stringbuffer.toString();
      this.spr_u2020_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   public sprlem(String s) {
      if (s == null) {
         throw new NullPointerException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00134P8Z)];]8Fz\u0014>U3Z2@}V8\u00143A1X"));
      }

      if (!spr_u2547__u21AE_/* $VF was: spr╇↮ */(s)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("opnmrc<"))
               .append(s)
               .append(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143[)\u0014<Z}{\u0014p"))
               .toString()
         );
      }

      this.spr_u201D_ = s;
   }

   public static sprlem spr_u253C__u2500_/* $VF was: spr┼─ */(byte[] abyte) {
      return spr_u222B__u232D_/* $VF was: spr∫⌭ */(abyte, true);
   }

   public sprlem(sprlem sprlem, String s) {
      if (!sprjzm.spr_u250F__u2502_/* $VF was: spr┏│ */(s, 0)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("opnmrc<"))
               .append(s)
               .append(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00143[)\u0014<\u0014+U1]9\u0014\u0012}\u0019\u0014?F<Z>\\"))
               .toString()
         );
      }

      this.spr_u201D_ = new StringBuilder().insert(0, sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */()).append(".").append(s).toString();
   }

   public static sprlem spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprlem)) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprlem) {
               return (sprlem)sprxgf;
            }
         } else if (object instanceof byte[]) {
            try {
               return (sprlem)spr_u2026_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("zeuhy`<ps$\u007fkrwhvigh$sfva\u007fp<mxarpubuan$zvsi<fepy_A><"))
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]1X8S<X}[?^8W)\u00144Z}S8@\u0014Z.@<Z>Qg\u0014"))
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return (sprlem)object;
      }
   }

   public sprlem spr_u2525__u2501_/* $VF was: spr┥━ */() {
      sprjbn sprjbn = new sprjbn(this.spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */());
      sprlem sprlem;
      if ((sprlem = spr_u2031_.get(sprjbn)) == null) {
         synchronized (spr_u2031_) {
            if (!spr_u2031_.containsKey(sprjbn)) {
               spr_u2031_.put(sprjbn, this);
               return this;
            } else {
               return spr_u2031_.get(sprjbn);
            }
         }
      } else {
         return sprlem;
      }
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   public sprlem spr_uFE34__u21AE_/* $VF was: spr︴↮ */(String s) {
      return new sprlem(this, s);
   }

   private synchronized byte[] spr_u322D__u20DF__u21C6_() {
      byte[] recoveredValue0 = this.spr_u2020_;
      if (recoveredValue0 != null) {
         byte[] recoveredValue1 = this.spr_u2020_;
         return (byte[])(recoveredValue1);
      } else {
         java.io.ByteArrayOutputStream recoveredValue3 = new java.io.ByteArrayOutputStream();
         java.io.ByteArrayOutputStream recoveredValue4 = recoveredValue3;
         this.spr_u3004__u21AE_((java.io.ByteArrayOutputStream)(recoveredValue4));
         byte[] recoveredValue5 = ((java.io.ByteArrayOutputStream)(recoveredValue3)).toByteArray();
         this.spr_u2020_ = recoveredValue5;
         byte[] recoveredValue6 = this.spr_u2020_;
         return (byte[])(recoveredValue6);
      }
   }

   private static boolean spr_u2547__u21AE_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 < 3) {
         return ((0 & 1) != 0);
      } else {
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(1));
         if (recoveredValue1 == 46) {
            char recoveredValue2 = ((java.lang.String)(arg0)).charAt((int)(0));
            char recoveredValue3 = recoveredValue2;
            if (recoveredValue2 < 48) {
               return ((0 & 1) != 0);
            } else {
               if (recoveredValue3 <= 50) {
                  boolean recoveredValue4 = com.spire.presentation.packages.sprjzm.spr_u250F__u2502_((java.lang.String)(arg0), (int)(2));
                  return recoveredValue4;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }

   private void spr_u3004__u21AE_(java.io.ByteArrayOutputStream arg0) {
      com.spire.presentation.packages.sprpzm recoveredValue2 = new com.spire.presentation.packages.sprpzm((java.lang.String)((((com.spire.presentation.packages.sprlem)(this)).spr_u201D_)));
      com.spire.presentation.packages.sprpzm recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprpzm)(recoveredValue2)).spr_u3028__u21AE_();
      int recoveredValue5 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue4));
      int recoveredValue6 = (recoveredValue5 * 40);
      int recoveredValue7 = recoveredValue6;
      java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprpzm)(recoveredValue2)).spr_u3028__u21AE_();
      java.lang.String recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((java.lang.String)(recoveredValue8)).length();
      if (recoveredValue10 > 18) {
         java.math.BigInteger recoveredValue12 = new java.math.BigInteger((java.lang.String)(recoveredValue9));
         long recoveredValue13 = (long)(recoveredValue7);
         java.math.BigInteger recoveredValue14 = java.math.BigInteger.valueOf((long)(recoveredValue13));
         java.math.BigInteger recoveredValue15 = ((java.math.BigInteger)(recoveredValue12)).add((java.math.BigInteger)(recoveredValue14));
         com.spire.presentation.packages.sprjzm.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue15));
         looprecoveredValue16: while (true) {
            boolean recoveredValue17 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u2031__u21AE_();
            if ((recoveredValue17 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u3028__u21AE_();
               java.lang.String recoveredValue19 = recoveredValue18;
               int recoveredValue20 = ((java.lang.String)(recoveredValue18)).length();
               if (recoveredValue20 > 18) {
                  java.math.BigInteger recoveredValue22 = new java.math.BigInteger((java.lang.String)(recoveredValue19));
                  com.spire.presentation.packages.sprjzm.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue22));
                  continue looprecoveredValue16;
               } else {
                  long recoveredValue23 = java.lang.Long.parseLong((java.lang.String)(recoveredValue19));
                  com.spire.presentation.packages.sprjzm.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue23));
                  continue looprecoveredValue16;
               }
            }
         }
      } else {
         long recoveredValue24 = (long)(recoveredValue7);
         long recoveredValue25 = java.lang.Long.parseLong((java.lang.String)(recoveredValue9));
         long recoveredValue26 = (recoveredValue24 + recoveredValue25);
         com.spire.presentation.packages.sprjzm.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue26));
         boolean recoveredValue27 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u2031__u21AE_();
         if ((recoveredValue27 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.String recoveredValue28 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u3028__u21AE_();
            java.lang.String recoveredValue29 = recoveredValue28;
            int recoveredValue30 = ((java.lang.String)(recoveredValue28)).length();
            if (recoveredValue30 > 18) {
               java.math.BigInteger recoveredValue32 = new java.math.BigInteger((java.lang.String)(recoveredValue29));
               com.spire.presentation.packages.sprjzm.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue32));
               looprecoveredValue33: while (true) {
                  boolean recoveredValue34 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u2031__u21AE_();
                  if ((recoveredValue34 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u3028__u21AE_();
                     java.lang.String recoveredValue36 = recoveredValue35;
                     int recoveredValue37 = ((java.lang.String)(recoveredValue35)).length();
                     if (recoveredValue37 > 18) {
                        java.math.BigInteger recoveredValue39 = new java.math.BigInteger((java.lang.String)(recoveredValue36));
                        com.spire.presentation.packages.sprjzm.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue39));
                        continue looprecoveredValue33;
                     } else {
                        long recoveredValue40 = java.lang.Long.parseLong((java.lang.String)(recoveredValue36));
                        com.spire.presentation.packages.sprjzm.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue40));
                        continue looprecoveredValue33;
                     }
                  }
               }
            } else {
               long recoveredValue41 = java.lang.Long.parseLong((java.lang.String)(recoveredValue29));
               com.spire.presentation.packages.sprjzm.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue41));
               looprecoveredValue42: while (true) {
                  boolean recoveredValue43 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u2031__u21AE_();
                  if ((recoveredValue43 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprpzm)(recoveredValue3)).spr_u3028__u21AE_();
                     java.lang.String recoveredValue45 = recoveredValue44;
                     int recoveredValue46 = ((java.lang.String)(recoveredValue44)).length();
                     if (recoveredValue46 > 18) {
                        java.math.BigInteger recoveredValue48 = new java.math.BigInteger((java.lang.String)(recoveredValue45));
                        com.spire.presentation.packages.sprjzm.spr_u2120__u21A0_((java.io.ByteArrayOutputStream)(arg0), (java.math.BigInteger)(recoveredValue48));
                        continue looprecoveredValue42;
                     } else {
                        long recoveredValue49 = java.lang.Long.parseLong((java.lang.String)(recoveredValue45));
                        com.spire.presentation.packages.sprjzm.spr_u222C__u21C7_((java.io.ByteArrayOutputStream)(arg0), (long)(recoveredValue49));
                        continue looprecoveredValue42;
                     }
                  }
               }
            }
         }
      }
   }
}
