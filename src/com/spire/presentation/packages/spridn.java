package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

public abstract class spridn extends sprxgf implements sprse<sprco> {
   public final sprco[] spr_u203C_;
   public sprco[] spr_u201D_;
   public static final sprqbn spr_u2031_ = new sprqbn(spridn.class, 17) {
      @Override
      public sprxgf spr_u203C__u2503_/* $VF was: spr‼┃ */(sprszm sprszm) {
         return sprszm.spr_u2023__u2503_/* $VF was: spr‣┃ */();
      }
   };

   public sprzy spr_u2515__u222B_/* $VF was: spr┕∫ */() {
      int i = this.spr_u2339_/* $VF was: spr⌹ */();
      return new spriym(this, i);
   }

   public static spridn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof spridn)) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof spridn) {
               return (spridn)sprxgf;
            }
         } else if (object instanceof byte[]) {
            try {
               return (spridn)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("URZ_VW\u0013G\\\u0013P\\]@GAFPG\u0013@VG\u0013UA\\^\u0013QJGVhn\t\u0013"))
                     .append(ioexception.getMessage())
                     .toString()
               );
            }
         }

         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\b1\b5\u00114F5\u00040\u00039\u0012z\u000f4F=\u0003./4\u0015.\u00074\u0005?\\z"))
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return (spridn)object;
      }
   }

   public static spridn spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (spridn)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = (sprco[])this.spr_u203C_.clone();
         spr_u251C__u2502_/* $VF was: spr├│ */(this.spr_u201D_);
      }

      return new sprocn(true, this.spr_u201D_);
   }

   public Enumeration spr_u2532__u222B_/* $VF was: spr┲∫ */() {
      return new sprkzm(this);
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return new sprsgn(this.spr_u203C_, this.spr_u201D_);
   }

   @Override
   public Iterator<sprco> iterator() {
      return new sprief<>(this.spr_u2584__u222B_/* $VF was: spr▄∫ */());
   }

   public spridn(sprco[] asprco, sprco[] asprco1) {
      this.spr_u203C_ = asprco;
      this.spr_u201D_ = asprco1;
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u203C_.length;
   }

   public spridn() {
      this.spr_u203C_ = sprrvm.spr_u203C_;
      this.spr_u201D_ = this.spr_u203C_;
   }

   @Override
   public int hashCode() {
      int i;
      int j = (i = this.spr_u203C_.length) + 1;

      while (--i >= 0) {
         j += this.spr_u203C_[i].spr_u201C_/* $VF was: spr“ */().hashCode();
      }

      return j;
   }

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return true;
   }

   public spridn(boolean i, sprco[] asprco) {
      this.spr_u203C_ = asprco;
      this.spr_u201D_ = !i && asprco.length >= 2 ? null : asprco;
   }

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof spridn)) {
         return false;
      }

      spridn spridnx;
      spridn spridnx__local124_14 = spridnx = (spridn)sprxgf;
      int i = this.spr_u2339_/* $VF was: spr⌹ */();
      if (spridnx__local124_14.spr_u2339_/* $VF was: spr⌹ */() != i) {
         return false;
      }

      sprocn sprocnx = (sprocn)this.spr_u253C__u201D_/* $VF was: spr┼” */();
      sprocn sprocnx__local131_14 = (sprocn)spridnx__local124_14.spr_u253C__u201D_/* $VF was: spr┼” */();

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         sprxgf sprxgfx = sprocnx__local131_14.spr_u203C_[j].spr_u201C_/* $VF was: spr“ */();
         sprxgf sprxgfxx = sprocnx__local131_14.spr_u203C_[j].spr_u201C_/* $VF was: spr“ */();
         if (sprxgfx != sprxgfxx && !sprxgfx.spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgfxx)) {
            return false;
         }
      }

      return true;
   }

   public sprco spr_u2026__u222B_/* $VF was: spr…∫ */(int i) {
      return this.spr_u203C_[i];
   }

   @Override
   public String toString() {
      int i = this.spr_u2339_/* $VF was: spr⌹ */();
      if (0 == i) {
         return "[]";
      }

      StringBuffer stringbuffer;
      StringBuffer stringbuffer1 = stringbuffer = new StringBuffer();
      stringbuffer1.append('[');
      int j = 0;

      while (true) {
         stringbuffer1.append(this.spr_u203C_[j++]);
         if (j >= i) {
            stringbuffer.append(']');
            return stringbuffer.toString();
         }

         stringbuffer1 = stringbuffer;
         stringbuffer.append(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jz"));
      }
   }

   public sprco[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      return sprrvm.spr_u2586__u2502_/* $VF was: spr▆│ */(this.spr_u203C_);
   }

   public spridn(sprrvm sprrvm, boolean i) {
      if (null == sprrvm) {
         throw new NullPointerException(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014V_V^V]GeVPG\\A\u0014\u0013PR]]\\G\u0013QV\u0013]F__"));
      }

      sprco[] asprco;
      spridn spridn;
      if (i && sprrvm.spr_u2339_/* $VF was: spr⌹ */() >= 2) {
         asprco = sprrvm.spr_u2102__u2502_/* $VF was: sprℂ│ */();
         spridn = this;
         spr_u251C__u2502_/* $VF was: spr├│ */(asprco);
      } else {
         asprco = sprrvm.spr_u2122__u2503_/* $VF was: spr™┃ */();
         spridn = this;
      }

      this.spr_u203C_ = asprco;
      this.spr_u201D_ = !i && asprco.length >= 2 ? null : this.spr_u203C_;
   }

   public spridn(sprco[] asprco, boolean i) {
      if (sproze.spr_u232C__u222D_/* $VF was: spr⌬∭ */(asprco)) {
         throw new NullPointerException(
            spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("A?\n?\u000b?\b.\u0015}F9\u00074\b5\u0012z\u0004?F4\u00136\nvF5\u0014z\u00055\b.\u00073\bz\b/\n6")
         );
      }

      sprco[] asprco1 = sprrvm.spr_u2586__u2502_/* $VF was: spr▆│ */(asprco);
      if (i && asprco1.length >= 2) {
         spr_u251C__u2502_/* $VF was: spr├│ */(asprco1);
      }

      this.spr_u203C_ = asprco1;
      this.spr_u201D_ = !i && asprco1.length >= 2 ? null : asprco;
   }

   public spridn(sprco sprco) {
      if (null == sprco) {
         throw new NullPointerException(sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014V_V^V]G\u0014\u0013PR]]\\G\u0013QV\u0013]F__"));
      }

      sprco[] asprco = new sprco[1];
      boolean flag = true;
      asprco[0] = sprco;
      this.spr_u203C_ = asprco;
      this.spr_u201D_ = this.spr_u203C_;
   }

   private static void spr_u251C__u2502_(com.spire.presentation.packages.sprco[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 >= 2) {
         com.spire.presentation.packages.sprco recoveredValue2 = arg0[0];
         com.spire.presentation.packages.sprco recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprco recoveredValue4 = arg0[1];
         com.spire.presentation.packages.sprco recoveredValue5 = recoveredValue4;
         byte[] recoveredValue6 = com.spire.presentation.packages.spridn.spr_u2022__u2503_((com.spire.presentation.packages.sprco)(recoveredValue3));
         byte[] recoveredValue7 = recoveredValue6;
         byte[] recoveredValue8 = com.spire.presentation.packages.spridn.spr_u2022__u2503_((com.spire.presentation.packages.sprco)(recoveredValue5));
         byte[] recoveredValue9 = recoveredValue8;
         boolean recoveredValue10 = com.spire.presentation.packages.spridn.spr_u2539__u222B_((byte[])(recoveredValue8), (byte[])(recoveredValue7));
         if ((recoveredValue10 ? 1 : 0) == 0) {
            int recoveredValue11 = 2;
            com.spire.presentation.packages.sprco recoveredValue12 = (com.spire.presentation.packages.sprco)(recoveredValue3);
            com.spire.presentation.packages.sprco recoveredValue13 = (com.spire.presentation.packages.sprco)(recoveredValue5);
            byte[] recoveredValue14 = (byte[])(recoveredValue7);
            byte[] recoveredValue15 = (byte[])(recoveredValue9);
            int recoveredValue16 = (int)(recoveredValue11);
            int recoveredValue17 = (int)(2);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 >= recoveredValue1) {
                  int recoveredValue19 = (recoveredValue1 - 2);
                  ((java.lang.Object[])(arg0))[recoveredValue19] = recoveredValue12;
                  int recoveredValue20 = (recoveredValue1 - 1);
                  ((java.lang.Object[])(arg0))[recoveredValue20] = recoveredValue13;
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue21 = arg0[recoveredValue16];
                  com.spire.presentation.packages.sprco recoveredValue22 = recoveredValue21;
                  byte[] recoveredValue23 = com.spire.presentation.packages.spridn.spr_u2022__u2503_((com.spire.presentation.packages.sprco)(recoveredValue21));
                  byte[] recoveredValue24 = recoveredValue23;
                  boolean recoveredValue25 = com.spire.presentation.packages.spridn.spr_u2539__u222B_((byte[])(recoveredValue15), (byte[])(recoveredValue24));
                  if ((recoveredValue25 ? 1 : 0) == 0) {
                     boolean recoveredValue26 = com.spire.presentation.packages.spridn.spr_u2539__u222B_((byte[])(recoveredValue14), (byte[])(recoveredValue24));
                     if ((recoveredValue26 ? 1 : 0) == 0) {
                        int recoveredValue27 = (recoveredValue16 - 1);
                        int recoveredValue28 = recoveredValue27;
                        int recoveredValue29 = (int)(recoveredValue28);
                        looprecoveredValue30: while (true) {
                           int recoveredValue31 = recoveredValue29 + (-1);
                           if (recoveredValue31 <= 0) {
                              ((java.lang.Object[])(arg0))[recoveredValue31] = recoveredValue22;
                              int recoveredValue32 = recoveredValue16 + (1);
                              com.spire.presentation.packages.sprco recoveredValue33 = (com.spire.presentation.packages.sprco)(recoveredValue12);
                              com.spire.presentation.packages.sprco recoveredValue34 = (com.spire.presentation.packages.sprco)(recoveredValue13);
                              byte[] recoveredValue35 = (byte[])(recoveredValue14);
                              byte[] recoveredValue36 = (byte[])(recoveredValue15);
                              int recoveredValue37 = (int)(recoveredValue32);
                              int recoveredValue38 = (int)(recoveredValue32);
                              recoveredValue12 = recoveredValue33;
                              recoveredValue13 = recoveredValue34;
                              recoveredValue14 = recoveredValue35;
                              recoveredValue15 = recoveredValue36;
                              recoveredValue16 = recoveredValue37;
                              recoveredValue17 = recoveredValue38;
                              continue looprecoveredValue18;
                           } else {
                              int recoveredValue39 = (recoveredValue31 - 1);
                              com.spire.presentation.packages.sprco recoveredValue40 = arg0[recoveredValue39];
                              com.spire.presentation.packages.sprco recoveredValue41 = recoveredValue40;
                              byte[] recoveredValue42 = com.spire.presentation.packages.spridn.spr_u2022__u2503_((com.spire.presentation.packages.sprco)(recoveredValue40));
                              boolean recoveredValue43 = com.spire.presentation.packages.spridn.spr_u2539__u222B_((byte[])(recoveredValue42), (byte[])(recoveredValue24));
                              if ((recoveredValue43 ? 1 : 0) == 0) {
                                 ((java.lang.Object[])(arg0))[recoveredValue31] = recoveredValue41;
                                 int recoveredValue44 = (int)(recoveredValue31);
                                 recoveredValue29 = recoveredValue44;
                                 continue looprecoveredValue30;
                              } else {
                                 ((java.lang.Object[])(arg0))[recoveredValue31] = recoveredValue22;
                                 int recoveredValue45 = recoveredValue16 + (1);
                                 com.spire.presentation.packages.sprco recoveredValue46 = (com.spire.presentation.packages.sprco)(recoveredValue12);
                                 com.spire.presentation.packages.sprco recoveredValue47 = (com.spire.presentation.packages.sprco)(recoveredValue13);
                                 byte[] recoveredValue48 = (byte[])(recoveredValue14);
                                 byte[] recoveredValue49 = (byte[])(recoveredValue15);
                                 int recoveredValue50 = (int)(recoveredValue45);
                                 int recoveredValue51 = (int)(recoveredValue45);
                                 recoveredValue12 = recoveredValue46;
                                 recoveredValue13 = recoveredValue47;
                                 recoveredValue14 = recoveredValue48;
                                 recoveredValue15 = recoveredValue49;
                                 recoveredValue16 = recoveredValue50;
                                 recoveredValue17 = recoveredValue51;
                                 continue looprecoveredValue18;
                              }
                           }
                        }
                     } else {
                        int recoveredValue52 = (recoveredValue16 - 2);
                        ((java.lang.Object[])(arg0))[recoveredValue52] = recoveredValue12;
                        com.spire.presentation.packages.sprco recoveredValue53 = recoveredValue22;
                        byte[] recoveredValue54 = recoveredValue24;
                        int recoveredValue55 = recoveredValue16 + (1);
                        com.spire.presentation.packages.sprco recoveredValue56 = (com.spire.presentation.packages.sprco)(recoveredValue53);
                        com.spire.presentation.packages.sprco recoveredValue57 = (com.spire.presentation.packages.sprco)(recoveredValue13);
                        byte[] recoveredValue58 = (byte[])(recoveredValue54);
                        byte[] recoveredValue59 = (byte[])(recoveredValue15);
                        int recoveredValue60 = (int)(recoveredValue55);
                        int recoveredValue61 = (int)(recoveredValue55);
                        recoveredValue12 = recoveredValue56;
                        recoveredValue13 = recoveredValue57;
                        recoveredValue14 = recoveredValue58;
                        recoveredValue15 = recoveredValue59;
                        recoveredValue16 = recoveredValue60;
                        recoveredValue17 = recoveredValue61;
                        continue looprecoveredValue18;
                     }
                  } else {
                     int recoveredValue62 = (recoveredValue16 - 2);
                     ((java.lang.Object[])(arg0))[recoveredValue62] = recoveredValue12;
                     com.spire.presentation.packages.sprco recoveredValue63 = recoveredValue13;
                     byte[] recoveredValue64 = recoveredValue15;
                     com.spire.presentation.packages.sprco recoveredValue65 = recoveredValue22;
                     byte[] recoveredValue66 = recoveredValue24;
                     int recoveredValue67 = recoveredValue16 + (1);
                     com.spire.presentation.packages.sprco recoveredValue68 = (com.spire.presentation.packages.sprco)(recoveredValue63);
                     com.spire.presentation.packages.sprco recoveredValue69 = (com.spire.presentation.packages.sprco)(recoveredValue65);
                     byte[] recoveredValue70 = (byte[])(recoveredValue64);
                     byte[] recoveredValue71 = (byte[])(recoveredValue66);
                     int recoveredValue72 = (int)(recoveredValue67);
                     int recoveredValue73 = (int)(recoveredValue67);
                     recoveredValue12 = recoveredValue68;
                     recoveredValue13 = recoveredValue69;
                     recoveredValue14 = recoveredValue70;
                     recoveredValue15 = recoveredValue71;
                     recoveredValue16 = recoveredValue72;
                     recoveredValue17 = recoveredValue73;
                     continue looprecoveredValue18;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprco recoveredValue74 = recoveredValue3;
            com.spire.presentation.packages.sprco recoveredValue75 = recoveredValue5;
            byte[] recoveredValue76 = recoveredValue7;
            byte[] recoveredValue77 = recoveredValue9;
            int recoveredValue78 = 2;
            com.spire.presentation.packages.sprco recoveredValue79 = (com.spire.presentation.packages.sprco)(recoveredValue75);
            com.spire.presentation.packages.sprco recoveredValue80 = (com.spire.presentation.packages.sprco)(recoveredValue74);
            byte[] recoveredValue81 = (byte[])(recoveredValue77);
            byte[] recoveredValue82 = (byte[])(recoveredValue76);
            int recoveredValue83 = (int)(recoveredValue78);
            int recoveredValue84 = (int)(2);
            looprecoveredValue85: while (true) {
               if (recoveredValue84 >= recoveredValue1) {
                  int recoveredValue86 = (recoveredValue1 - 2);
                  ((java.lang.Object[])(arg0))[recoveredValue86] = recoveredValue79;
                  int recoveredValue87 = (recoveredValue1 - 1);
                  ((java.lang.Object[])(arg0))[recoveredValue87] = recoveredValue80;
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue88 = arg0[recoveredValue83];
                  com.spire.presentation.packages.sprco recoveredValue89 = recoveredValue88;
                  byte[] recoveredValue90 = com.spire.presentation.packages.spridn.spr_u2022__u2503_((com.spire.presentation.packages.sprco)(recoveredValue88));
                  byte[] recoveredValue91 = recoveredValue90;
                  boolean recoveredValue92 = com.spire.presentation.packages.spridn.spr_u2539__u222B_((byte[])(recoveredValue82), (byte[])(recoveredValue91));
                  if ((recoveredValue92 ? 1 : 0) == 0) {
                     boolean recoveredValue93 = com.spire.presentation.packages.spridn.spr_u2539__u222B_((byte[])(recoveredValue81), (byte[])(recoveredValue91));
                     if ((recoveredValue93 ? 1 : 0) == 0) {
                        int recoveredValue94 = (recoveredValue83 - 1);
                        int recoveredValue95 = recoveredValue94;
                        int recoveredValue96 = (int)(recoveredValue95);
                        looprecoveredValue97: while (true) {
                           int recoveredValue98 = recoveredValue96 + (-1);
                           if (recoveredValue98 <= 0) {
                              ((java.lang.Object[])(arg0))[recoveredValue98] = recoveredValue89;
                              int recoveredValue99 = recoveredValue83 + (1);
                              com.spire.presentation.packages.sprco recoveredValue100 = (com.spire.presentation.packages.sprco)(recoveredValue79);
                              com.spire.presentation.packages.sprco recoveredValue101 = (com.spire.presentation.packages.sprco)(recoveredValue80);
                              byte[] recoveredValue102 = (byte[])(recoveredValue81);
                              byte[] recoveredValue103 = (byte[])(recoveredValue82);
                              int recoveredValue104 = (int)(recoveredValue99);
                              int recoveredValue105 = (int)(recoveredValue99);
                              recoveredValue79 = recoveredValue100;
                              recoveredValue80 = recoveredValue101;
                              recoveredValue81 = recoveredValue102;
                              recoveredValue82 = recoveredValue103;
                              recoveredValue83 = recoveredValue104;
                              recoveredValue84 = recoveredValue105;
                              continue looprecoveredValue85;
                           } else {
                              int recoveredValue106 = (recoveredValue98 - 1);
                              com.spire.presentation.packages.sprco recoveredValue107 = arg0[recoveredValue106];
                              com.spire.presentation.packages.sprco recoveredValue108 = recoveredValue107;
                              byte[] recoveredValue109 = com.spire.presentation.packages.spridn.spr_u2022__u2503_((com.spire.presentation.packages.sprco)(recoveredValue107));
                              boolean recoveredValue110 = com.spire.presentation.packages.spridn.spr_u2539__u222B_((byte[])(recoveredValue109), (byte[])(recoveredValue91));
                              if ((recoveredValue110 ? 1 : 0) == 0) {
                                 ((java.lang.Object[])(arg0))[recoveredValue98] = recoveredValue108;
                                 int recoveredValue111 = (int)(recoveredValue98);
                                 recoveredValue96 = recoveredValue111;
                                 continue looprecoveredValue97;
                              } else {
                                 ((java.lang.Object[])(arg0))[recoveredValue98] = recoveredValue89;
                                 int recoveredValue112 = recoveredValue83 + (1);
                                 com.spire.presentation.packages.sprco recoveredValue113 = (com.spire.presentation.packages.sprco)(recoveredValue79);
                                 com.spire.presentation.packages.sprco recoveredValue114 = (com.spire.presentation.packages.sprco)(recoveredValue80);
                                 byte[] recoveredValue115 = (byte[])(recoveredValue81);
                                 byte[] recoveredValue116 = (byte[])(recoveredValue82);
                                 int recoveredValue117 = (int)(recoveredValue112);
                                 int recoveredValue118 = (int)(recoveredValue112);
                                 recoveredValue79 = recoveredValue113;
                                 recoveredValue80 = recoveredValue114;
                                 recoveredValue81 = recoveredValue115;
                                 recoveredValue82 = recoveredValue116;
                                 recoveredValue83 = recoveredValue117;
                                 recoveredValue84 = recoveredValue118;
                                 continue looprecoveredValue85;
                              }
                           }
                        }
                     } else {
                        int recoveredValue119 = (recoveredValue83 - 2);
                        ((java.lang.Object[])(arg0))[recoveredValue119] = recoveredValue79;
                        com.spire.presentation.packages.sprco recoveredValue120 = recoveredValue89;
                        byte[] recoveredValue121 = recoveredValue91;
                        int recoveredValue122 = recoveredValue83 + (1);
                        com.spire.presentation.packages.sprco recoveredValue123 = (com.spire.presentation.packages.sprco)(recoveredValue120);
                        com.spire.presentation.packages.sprco recoveredValue124 = (com.spire.presentation.packages.sprco)(recoveredValue80);
                        byte[] recoveredValue125 = (byte[])(recoveredValue121);
                        byte[] recoveredValue126 = (byte[])(recoveredValue82);
                        int recoveredValue127 = (int)(recoveredValue122);
                        int recoveredValue128 = (int)(recoveredValue122);
                        recoveredValue79 = recoveredValue123;
                        recoveredValue80 = recoveredValue124;
                        recoveredValue81 = recoveredValue125;
                        recoveredValue82 = recoveredValue126;
                        recoveredValue83 = recoveredValue127;
                        recoveredValue84 = recoveredValue128;
                        continue looprecoveredValue85;
                     }
                  } else {
                     int recoveredValue129 = (recoveredValue83 - 2);
                     ((java.lang.Object[])(arg0))[recoveredValue129] = recoveredValue79;
                     com.spire.presentation.packages.sprco recoveredValue130 = recoveredValue80;
                     byte[] recoveredValue131 = recoveredValue82;
                     com.spire.presentation.packages.sprco recoveredValue132 = recoveredValue89;
                     byte[] recoveredValue133 = recoveredValue91;
                     int recoveredValue134 = recoveredValue83 + (1);
                     com.spire.presentation.packages.sprco recoveredValue135 = (com.spire.presentation.packages.sprco)(recoveredValue130);
                     com.spire.presentation.packages.sprco recoveredValue136 = (com.spire.presentation.packages.sprco)(recoveredValue132);
                     byte[] recoveredValue137 = (byte[])(recoveredValue131);
                     byte[] recoveredValue138 = (byte[])(recoveredValue133);
                     int recoveredValue139 = (int)(recoveredValue134);
                     int recoveredValue140 = (int)(recoveredValue134);
                     recoveredValue79 = recoveredValue135;
                     recoveredValue80 = recoveredValue136;
                     recoveredValue81 = recoveredValue137;
                     recoveredValue82 = recoveredValue138;
                     recoveredValue83 = recoveredValue139;
                     recoveredValue84 = recoveredValue140;
                     continue looprecoveredValue85;
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   private static byte[] spr_u2022__u2503_(sprco arg0) {
      try {
         return arg0.spr_u201C_().spr_u2339__u201C_("DER");
      } catch (IOException var2) {
         throw new IllegalArgumentException(sprdfp.spr_u2156__u201C_("PR]]\\G\u0013V]P\\WV\u0013\\QYVPG\u0013RWWVW\u0013G\\\u0013`vg"));
      }
   }

   private static boolean spr_u2539__u222B_(byte[] arg0, byte[] arg1) {
      int var2 = arg0[0] & 223;
      int var3 = arg1[0] & 223;
      if (var2 != var3) {
         return var2 < var3;
      } else {
         int var4 = Math.min(arg0.length, arg1.length) - 1;

         int var5;
         for(int var10000 = var5 = 1; var10000 < var4; var10000 = var5) {
            if (arg0[var5] != arg1[var5]) {
               if ((arg0[var5] & 255) < (arg1[var5] & 255)) {
                  return true;
               }

               return false;
            }

            ++var5;
         }

         if ((arg0[var4] & 255) <= (arg1[var4] & 255)) {
            return true;
         } else {
            return false;
         }
      }
   }
}
