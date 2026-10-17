package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprhcl;
import com.spire.presentation.packages.spriai;
import com.spire.presentation.packages.sprinh;
import com.spire.presentation.packages.spriw;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprwxk;
public class sprcal implements spriw {
   private final sprhcl spr_uFE3B_;
   private byte[] spr_u203B_;
   private long spr_u00A7_;
   private long spr_u2046_;
   private int spr_u2122_;
   private final byte[] spr_u2021_;
   private final byte[] spr_u2022_;
   private static final int spr_u00AE_ = 64;
   private static final int spr_u00A9_ = 16;
   private static final byte[] spr_u2019_;
   private final byte[] spr_u00B6_;
   private static final long spr_u201C_ = 274877906880L;
   private final byte[] spr_u2018_;
   private static final int spr_u2020_ = 12;
   private static final int spr_u2026_ = 32;
   private int spr_u203C_;
   private static final long spr_u201D_ = -1L;
   private final spraq spr_u2031_;

   static {
      byte[] abyte = new byte[15];
      boolean flag = true;
      spr_u2019_ = abyte;
   }

   public sprcal() {
      this(new sprwxk());
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0014j?c\u001d9L[\u0013g\u0005:O;I");
   }

   @Override
   public void spr_u2504_() {
      this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
      return;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = Math.max(0, i) + this.spr_u2122_;
      int k;
      switch (this.spr_u203C_) {
         case 1:
         case 2:
         case 3:
            k = j;
            break;
         case 4:
         default:
            throw new IllegalStateException();
         case 5:
         case 6:
         case 7:

            k = j = Math.max(0, j - 16);
      }

      return k - j % 64;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = Math.max(0, i) + this.spr_u2122_;
      switch (this.spr_u203C_) {
         case 1:
         case 2:
         case 3:

            return j + 16;
         case 4:
         default:
            throw new IllegalStateException();
         case 5:
         case 6:
         case 7:
            return Math.max(0, j - 16);
      }
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (null == abyte) {
         throw new NullPointerException(spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("[b\u0012,\\h\u001de\u0012d\b+\u001en\\e\tg\u0010"));
      }

      if (null == abyte1) {
      }

      if (i < 0) {
         throw new IllegalArgumentException(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("f3/\u0015'<fz\";/4..a8$z/?&;537?"));
      }

      if (j < 0) {
         throw new IllegalArgumentException(spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0010n\u0012,\\h\u001de\u0012d\b+\u001en\\e\u0019l\u001d\u007f\u0015}\u0019"));
      }

      if (i > abyte.length - j) {
         throw new sprddl(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b41/5z#/'<$(a..5a))53."));
      }

      if (k < 0) {
         throw new IllegalArgumentException(
            spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("[d\t\u007f3m\u001a,\\h\u001de\u0012d\b+\u001en\\e\u0019l\u001d\u007f\u0015}\u0019")
         );
      }

      this.spr_u2046__u2447_/* $VF was: spr⁆⑇ */();
      byte b0 = 0;
      int l;
      switch (this.spr_u203C_) {
         case 3:

            int i1;
            label86: {
               if (this.spr_u2122_ != 0) {
                  while (j > 0) {
                     j--;
                     byte b1 = abyte[i];
                     i++;
                     this.spr_u2022_[this.spr_u2122_] = b1;
                     if (++this.spr_u2122_ == 64) {
                        this.spr_u25A2__u2446_/* $VF was: spr▢⑆ */(this.spr_u2022_, 0, 64, abyte1, k);
                        this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, k, 64);
                        this.spr_u2122_ = 0;
                        b0 = 64;
                        i1 = j;
                        break label86;
                     }
                  }
               }

               i1 = j;
            }

            while (i1 >= 64) {
               this.spr_u25A2__u2446_/* $VF was: spr▢⑆ */(abyte, i, 64, abyte1, k + b0);
               i += 64;
               int k1 = k + b0;
               b0 += 64;
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, k1, 64);
               j -= 64;
               i1 = j;
            }

            if (j > 0) {
               System.arraycopy(abyte, i, this.spr_u2022_, 0, j);
               this.spr_u2122_ = j;
               return b0;
            }
            break;
         case 7:
            for (int j1 = l = 0; j1 < j; j1 = ++l) {
               this.spr_u2022_[this.spr_u2122_] = abyte[i + l];
               if (++this.spr_u2122_ == this.spr_u2022_.length) {
                  this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2022_, 0, 64);
                  this.spr_u25A2__u2446_/* $VF was: spr▢⑆ */(this.spr_u2022_, 0, 64, abyte1, k + b0);
                  b0 += 64;
                  System.arraycopy(this.spr_u2022_, 64, this.spr_u2022_, 0, 16);
                  this.spr_u2122_ = 16;
               }
            }
            break;
         default:
            throw new IllegalStateException();
      }

      return b0;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) throws java.lang.IllegalArgumentException {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtxk);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprkpk);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("\u0015e\nj\u0010b\u0018+\fj\u000ej\u0011n\bn\u000ex\\{\u001dx\u000fn\u0018+\bd\\H\u0014j?c\u001d9L[\u0013g\u0005:O;I"))))));
            throw recoveredValue5;
         } else {
            com.spire.presentation.packages.sprkpk recoveredValue6 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprkpk recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprbj recoveredValue8 = ((com.spire.presentation.packages.sprkpk)(recoveredValue6)).spr_u25D1_();
            com.spire.presentation.packages.sprtpk recoveredValue9 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprtpk recoveredValue10 = recoveredValue9;
            byte[] recoveredValue11 = ((com.spire.presentation.packages.sprkpk)(recoveredValue7)).spr_u252A_();
            byte[] recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprkpk recoveredValue13 = recoveredValue7;
            ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_ = null;
            if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue10))) {
               int recoveredValue14 = ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2513__u21C7_();
               if (!(32 == recoveredValue14)) {
                  java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("@\u0019r\\f\tx\b+\u001en\\9I=\\i\u0015\u007f\u000f"))))));
                  throw recoveredValue18;
               }
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue12))) {
                  java.lang.IllegalArgumentException recoveredValue22 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0014.4\"?a74)5z#?acwz#35)"))))));
                  throw recoveredValue22;
               } else {
                  int recoveredValue23 = recoveredValue12.length;
                  if (!(12 == recoveredValue23)) {
                     java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0014.4\"?a74)5z#?acwz#35)"))))));
                     throw recoveredValue27;
                  }
                  int recoveredValue28 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
                  if (0 == recoveredValue28) {
                     joinrecoveredValue29: {
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                        
                        break joinrecoveredValue29;
                     } else {
                        byte[] recoveredValue31 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                        ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2556__u2444_((byte[])(recoveredValue31), (int)(0), (int)(32));
                        
                        break joinrecoveredValue29;
                     }
                     }
                     byte[] recoveredValue33 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue33), (int)(0), (int)(12));
                     com.spire.presentation.packages.sprhcl recoveredValue34 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                     ((com.spire.presentation.packages.sprhcl)(recoveredValue34)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
                     int recoveredValue38;
                     joinrecoveredValue35: {
               if ((arg0 ? 1 : 0) == 0) {
                        recoveredValue38 = (int)(5);
                        break joinrecoveredValue35;
                     } else {
                        recoveredValue38 = (int)(1);
                        break joinrecoveredValue35;
                     }
                     }
                     ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue38;
                     this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     if ((arg0 ? 1 : 0) == 0) {
                        joinrecoveredValue39: {
                  if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                           
                           break joinrecoveredValue39;
                        } else {
                           byte[] recoveredValue41 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                           ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2556__u2444_((byte[])(recoveredValue41), (int)(0), (int)(32));
                           
                           break joinrecoveredValue39;
                        }
                        }
                        byte[] recoveredValue43 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue43), (int)(0), (int)(12));
                        com.spire.presentation.packages.sprhcl recoveredValue44 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                        ((com.spire.presentation.packages.sprhcl)(recoveredValue44)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
                        int recoveredValue48;
                        joinrecoveredValue45: {
                  if ((arg0 ? 1 : 0) == 0) {
                           recoveredValue48 = (int)(5);
                           break joinrecoveredValue45;
                        } else {
                           recoveredValue48 = (int)(1);
                           break joinrecoveredValue45;
                        }
                        }
                        ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue48;
                        this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        byte[] recoveredValue49 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                        boolean recoveredValue50 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue49), (byte[])(recoveredValue12));
                        if ((recoveredValue50 ? 1 : 0) == 0) {
                           joinrecoveredValue51: {
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                              
                              break joinrecoveredValue51;
                           } else {
                              byte[] recoveredValue53 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                              ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2556__u2444_((byte[])(recoveredValue53), (int)(0), (int)(32));
                              
                              break joinrecoveredValue51;
                           }
                           }
                           byte[] recoveredValue55 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue55), (int)(0), (int)(12));
                           com.spire.presentation.packages.sprhcl recoveredValue56 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                           ((com.spire.presentation.packages.sprhcl)(recoveredValue56)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
                           int recoveredValue60;
                           joinrecoveredValue57: {
                     if ((arg0 ? 1 : 0) == 0) {
                              recoveredValue60 = (int)(5);
                              break joinrecoveredValue57;
                           } else {
                              recoveredValue60 = (int)(1);
                              break joinrecoveredValue57;
                           }
                           }
                           ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue60;
                           this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                              java.lang.IllegalArgumentException recoveredValue64 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("h\u001de\u0012d\b+\u000en\tx\u0019+\u0012d\u0012h\u0019+\u001ad\u000e+?c\u001dH\u0014jN;,d\u0010rM8L>\\n\u0012h\u000er\f\u007f\u0015d\u0012"))))));
                              throw recoveredValue64;
                           } else {
                              byte[] recoveredValue65 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                              byte[] recoveredValue66 = ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2447_();
                              boolean recoveredValue67 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue65), (byte[])(recoveredValue66));
                              if (!((recoveredValue67 ? 1 : 0) == 0)) {
                                 java.lang.IllegalArgumentException recoveredValue71 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("h\u001de\u0012d\b+\u000en\tx\u0019+\u0012d\u0012h\u0019+\u001ad\u000e+?c\u001dH\u0014jN;,d\u0010rM8L>\\n\u0012h\u000er\f\u007f\u0015d\u0012"))))));
                                 throw recoveredValue71;
                              }
                              joinrecoveredValue72: {
                        if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                                 
                                 break joinrecoveredValue72;
                              } else {
                                 byte[] recoveredValue74 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                                 ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2556__u2444_((byte[])(recoveredValue74), (int)(0), (int)(32));
                                 
                                 break joinrecoveredValue72;
                              }
                              }
                              byte[] recoveredValue76 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue76), (int)(0), (int)(12));
                              com.spire.presentation.packages.sprhcl recoveredValue77 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                              ((com.spire.presentation.packages.sprhcl)(recoveredValue77)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
                              int recoveredValue81;
                              joinrecoveredValue78: {
                        if ((arg0 ? 1 : 0) == 0) {
                                 recoveredValue81 = (int)(5);
                                 break joinrecoveredValue78;
                              } else {
                                 recoveredValue81 = (int)(1);
                                 break joinrecoveredValue78;
                              }
                              }
                              ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue81;
                              this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue82 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
               if (!(0 != recoveredValue82)) {
                  java.lang.IllegalArgumentException recoveredValue86 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0011$#a74)5z#?a)1?\"3'3$>a3/z(4(.(;-z(4(."))))));
                  throw recoveredValue86;
               }
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue12))) {
                  java.lang.IllegalArgumentException recoveredValue90 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0014.4\"?a74)5z#?acwz#35)"))))));
                  throw recoveredValue90;
               } else {
                  int recoveredValue91 = recoveredValue12.length;
                  if (!(12 == recoveredValue91)) {
                     java.lang.IllegalArgumentException recoveredValue95 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0014.4\"?a74)5z#?acwz#35)"))))));
                     throw recoveredValue95;
                  }
                  int recoveredValue96 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
                  if (0 == recoveredValue96) {
                     joinrecoveredValue97: {
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                        
                        break joinrecoveredValue97;
                     } else {
                        byte[] recoveredValue99 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                        ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2556__u2444_((byte[])(recoveredValue99), (int)(0), (int)(32));
                        
                        break joinrecoveredValue97;
                     }
                     }
                     byte[] recoveredValue101 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue101), (int)(0), (int)(12));
                     com.spire.presentation.packages.sprhcl recoveredValue102 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                     ((com.spire.presentation.packages.sprhcl)(recoveredValue102)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
                     int recoveredValue106;
                     joinrecoveredValue103: {
               if ((arg0 ? 1 : 0) == 0) {
                        recoveredValue106 = (int)(5);
                        break joinrecoveredValue103;
                     } else {
                        recoveredValue106 = (int)(1);
                        break joinrecoveredValue103;
                     }
                     }
                     ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue106;
                     this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     if ((arg0 ? 1 : 0) == 0) {
                        joinrecoveredValue107: {
                  if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                           
                           break joinrecoveredValue107;
                        } else {
                           byte[] recoveredValue109 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                           ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2556__u2444_((byte[])(recoveredValue109), (int)(0), (int)(32));
                           
                           break joinrecoveredValue107;
                        }
                        }
                        byte[] recoveredValue111 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue111), (int)(0), (int)(12));
                        com.spire.presentation.packages.sprhcl recoveredValue112 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                        ((com.spire.presentation.packages.sprhcl)(recoveredValue112)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
                        int recoveredValue116;
                        joinrecoveredValue113: {
                  if ((arg0 ? 1 : 0) == 0) {
                           recoveredValue116 = (int)(5);
                           break joinrecoveredValue113;
                        } else {
                           recoveredValue116 = (int)(1);
                           break joinrecoveredValue113;
                        }
                        }
                        ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue116;
                        this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        byte[] recoveredValue117 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                        boolean recoveredValue118 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue117), (byte[])(recoveredValue12));
                        if ((recoveredValue118 ? 1 : 0) == 0) {
                           joinrecoveredValue119: {
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                              
                              break joinrecoveredValue119;
                           } else {
                              byte[] recoveredValue121 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                              ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2556__u2444_((byte[])(recoveredValue121), (int)(0), (int)(32));
                              
                              break joinrecoveredValue119;
                           }
                           }
                           byte[] recoveredValue123 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue123), (int)(0), (int)(12));
                           com.spire.presentation.packages.sprhcl recoveredValue124 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                           ((com.spire.presentation.packages.sprhcl)(recoveredValue124)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
                           int recoveredValue128;
                           joinrecoveredValue125: {
                     if ((arg0 ? 1 : 0) == 0) {
                              recoveredValue128 = (int)(5);
                              break joinrecoveredValue125;
                           } else {
                              recoveredValue128 = (int)(1);
                              break joinrecoveredValue125;
                           }
                           }
                           ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue128;
                           this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           return;
                        } else {
                           if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                              java.lang.IllegalArgumentException recoveredValue132 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("h\u001de\u0012d\b+\u000en\tx\u0019+\u0012d\u0012h\u0019+\u001ad\u000e+?c\u001dH\u0014jN;,d\u0010rM8L>\\n\u0012h\u000er\f\u007f\u0015d\u0012"))))));
                              throw recoveredValue132;
                           } else {
                              byte[] recoveredValue133 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                              byte[] recoveredValue134 = ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2447_();
                              boolean recoveredValue135 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue133), (byte[])(recoveredValue134));
                              if (!((recoveredValue135 ? 1 : 0) == 0)) {
                                 java.lang.IllegalArgumentException recoveredValue139 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("h\u001de\u0012d\b+\u000en\tx\u0019+\u0012d\u0012h\u0019+\u001ad\u000e+?c\u001dH\u0014jN;,d\u0010rM8L>\\n\u0012h\u000er\f\u007f\u0015d\u0012"))))));
                                 throw recoveredValue139;
                              }
                              joinrecoveredValue140: {
                        if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue10))) {
                                 
                                 break joinrecoveredValue140;
                              } else {
                                 byte[] recoveredValue142 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                                 ((com.spire.presentation.packages.sprtpk)(recoveredValue10)).spr_u2556__u2444_((byte[])(recoveredValue142), (int)(0), (int)(32));
                                 
                                 break joinrecoveredValue140;
                              }
                              }
                              byte[] recoveredValue144 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue144), (int)(0), (int)(12));
                              com.spire.presentation.packages.sprhcl recoveredValue145 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                              ((com.spire.presentation.packages.sprhcl)(recoveredValue145)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue13));
                              int recoveredValue149;
                              joinrecoveredValue146: {
                        if ((arg0 ? 1 : 0) == 0) {
                                 recoveredValue149 = (int)(5);
                                 break joinrecoveredValue146;
                              } else {
                                 recoveredValue149 = (int)(1);
                                 break joinrecoveredValue146;
                              }
                              }
                              ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue149;
                              this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprtxk recoveredValue150 = (com.spire.presentation.packages.sprtxk)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprtxk recoveredValue151 = recoveredValue150;
         int recoveredValue152 = ((com.spire.presentation.packages.sprtxk)(recoveredValue150)).spr_u2542__uFEFF__u2014_();
         int recoveredValue153 = recoveredValue152;
         if (!(128 == recoveredValue153)) {
            java.lang.IllegalArgumentException recoveredValue162 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\b47;-3%z7;-/$z'53z\f\u001b\u0002z23;?{z"))))))))).append((int)(recoveredValue153))))).toString())));
            throw recoveredValue162;
         }
         com.spire.presentation.packages.sprtpk recoveredValue163 = ((com.spire.presentation.packages.sprtxk)(recoveredValue151)).spr_u2447_();
         com.spire.presentation.packages.sprtpk recoveredValue164 = recoveredValue163;
         byte[] recoveredValue165 = ((com.spire.presentation.packages.sprtxk)(recoveredValue151)).spr_u2587__u2013_();
         byte[] recoveredValue166 = recoveredValue165;
         com.spire.presentation.packages.sprkpk recoveredValue168 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)(recoveredValue164), (byte[])(recoveredValue166));
         com.spire.presentation.packages.sprkpk recoveredValue169 = recoveredValue168;
         byte[] recoveredValue170 = ((com.spire.presentation.packages.sprtxk)(recoveredValue151)).spr_u232C__uFE3C_();
         ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_ = recoveredValue170;
         if (((java.lang.Object)(null)) != ((java.lang.Object)(recoveredValue164))) {
            int recoveredValue171 = ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2513__u21C7_();
            if (!(32 == recoveredValue171)) {
               java.lang.IllegalArgumentException recoveredValue175 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("@\u0019r\\f\tx\b+\u001en\\9I=\\i\u0015\u007f\u000f"))))));
               throw recoveredValue175;
            }
            if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue166))) {
               java.lang.IllegalArgumentException recoveredValue179 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0014.4\"?a74)5z#?acwz#35)"))))));
               throw recoveredValue179;
            } else {
               int recoveredValue180 = recoveredValue166.length;
               if (!(12 == recoveredValue180)) {
                  java.lang.IllegalArgumentException recoveredValue184 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0014.4\"?a74)5z#?acwz#35)"))))));
                  throw recoveredValue184;
               }
               int recoveredValue185 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
               if (0 == recoveredValue185) {
                  joinrecoveredValue186: {
            if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                     
                     break joinrecoveredValue186;
                  } else {
                     byte[] recoveredValue188 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                     ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2556__u2444_((byte[])(recoveredValue188), (int)(0), (int)(32));
                     
                     break joinrecoveredValue186;
                  }
                  }
                  byte[] recoveredValue190 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue166), (int)(0), (java.lang.Object)(recoveredValue190), (int)(0), (int)(12));
                  com.spire.presentation.packages.sprhcl recoveredValue191 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                  ((com.spire.presentation.packages.sprhcl)(recoveredValue191)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue169));
                  int recoveredValue195;
                  joinrecoveredValue192: {
            if ((arg0 ? 1 : 0) == 0) {
                     recoveredValue195 = (int)(5);
                     break joinrecoveredValue192;
                  } else {
                     recoveredValue195 = (int)(1);
                     break joinrecoveredValue192;
                  }
                  }
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue195;
                  this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                  return;
               } else {
                  if ((arg0 ? 1 : 0) == 0) {
                     joinrecoveredValue196: {
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                        
                        break joinrecoveredValue196;
                     } else {
                        byte[] recoveredValue198 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                        ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2556__u2444_((byte[])(recoveredValue198), (int)(0), (int)(32));
                        
                        break joinrecoveredValue196;
                     }
                     }
                     byte[] recoveredValue200 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue166), (int)(0), (java.lang.Object)(recoveredValue200), (int)(0), (int)(12));
                     com.spire.presentation.packages.sprhcl recoveredValue201 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                     ((com.spire.presentation.packages.sprhcl)(recoveredValue201)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue169));
                     int recoveredValue205;
                     joinrecoveredValue202: {
               if ((arg0 ? 1 : 0) == 0) {
                        recoveredValue205 = (int)(5);
                        break joinrecoveredValue202;
                     } else {
                        recoveredValue205 = (int)(1);
                        break joinrecoveredValue202;
                     }
                     }
                     ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue205;
                     this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     byte[] recoveredValue206 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                     boolean recoveredValue207 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue206), (byte[])(recoveredValue166));
                     if ((recoveredValue207 ? 1 : 0) == 0) {
                        joinrecoveredValue208: {
                  if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                           
                           break joinrecoveredValue208;
                        } else {
                           byte[] recoveredValue210 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                           ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2556__u2444_((byte[])(recoveredValue210), (int)(0), (int)(32));
                           
                           break joinrecoveredValue208;
                        }
                        }
                        byte[] recoveredValue212 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue166), (int)(0), (java.lang.Object)(recoveredValue212), (int)(0), (int)(12));
                        com.spire.presentation.packages.sprhcl recoveredValue213 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                        ((com.spire.presentation.packages.sprhcl)(recoveredValue213)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue169));
                        int recoveredValue217;
                        joinrecoveredValue214: {
                  if ((arg0 ? 1 : 0) == 0) {
                           recoveredValue217 = (int)(5);
                           break joinrecoveredValue214;
                        } else {
                           recoveredValue217 = (int)(1);
                           break joinrecoveredValue214;
                        }
                        }
                        ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue217;
                        this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                           java.lang.IllegalArgumentException recoveredValue221 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("h\u001de\u0012d\b+\u000en\tx\u0019+\u0012d\u0012h\u0019+\u001ad\u000e+?c\u001dH\u0014jN;,d\u0010rM8L>\\n\u0012h\u000er\f\u007f\u0015d\u0012"))))));
                           throw recoveredValue221;
                        } else {
                           byte[] recoveredValue222 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                           byte[] recoveredValue223 = ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2447_();
                           boolean recoveredValue224 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue222), (byte[])(recoveredValue223));
                           if (!((recoveredValue224 ? 1 : 0) == 0)) {
                              java.lang.IllegalArgumentException recoveredValue228 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("h\u001de\u0012d\b+\u000en\tx\u0019+\u0012d\u0012h\u0019+\u001ad\u000e+?c\u001dH\u0014jN;,d\u0010rM8L>\\n\u0012h\u000er\f\u007f\u0015d\u0012"))))));
                              throw recoveredValue228;
                           }
                           joinrecoveredValue229: {
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                              
                              break joinrecoveredValue229;
                           } else {
                              byte[] recoveredValue231 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                              ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2556__u2444_((byte[])(recoveredValue231), (int)(0), (int)(32));
                              
                              break joinrecoveredValue229;
                           }
                           }
                           byte[] recoveredValue233 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue166), (int)(0), (java.lang.Object)(recoveredValue233), (int)(0), (int)(12));
                           com.spire.presentation.packages.sprhcl recoveredValue234 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                           ((com.spire.presentation.packages.sprhcl)(recoveredValue234)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue169));
                           int recoveredValue238;
                           joinrecoveredValue235: {
                     if ((arg0 ? 1 : 0) == 0) {
                              recoveredValue238 = (int)(5);
                              break joinrecoveredValue235;
                           } else {
                              recoveredValue238 = (int)(1);
                              break joinrecoveredValue235;
                           }
                           }
                           ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue238;
                           this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue239 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
            if (!(0 != recoveredValue239)) {
               java.lang.IllegalArgumentException recoveredValue243 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0011$#a74)5z#?a)1?\"3'3$>a3/z(4(.(;-z(4(."))))));
               throw recoveredValue243;
            }
            if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue166))) {
               java.lang.IllegalArgumentException recoveredValue247 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0014.4\"?a74)5z#?acwz#35)"))))));
               throw recoveredValue247;
            } else {
               int recoveredValue248 = recoveredValue166.length;
               if (!(12 == recoveredValue248)) {
                  java.lang.IllegalArgumentException recoveredValue252 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u0014.4\"?a74)5z#?acwz#35)"))))));
                  throw recoveredValue252;
               }
               int recoveredValue253 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
               if (0 == recoveredValue253) {
                  joinrecoveredValue254: {
            if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                     
                     break joinrecoveredValue254;
                  } else {
                     byte[] recoveredValue256 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                     ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2556__u2444_((byte[])(recoveredValue256), (int)(0), (int)(32));
                     
                     break joinrecoveredValue254;
                  }
                  }
                  byte[] recoveredValue258 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue166), (int)(0), (java.lang.Object)(recoveredValue258), (int)(0), (int)(12));
                  com.spire.presentation.packages.sprhcl recoveredValue259 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                  ((com.spire.presentation.packages.sprhcl)(recoveredValue259)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue169));
                  int recoveredValue263;
                  joinrecoveredValue260: {
            if ((arg0 ? 1 : 0) == 0) {
                     recoveredValue263 = (int)(5);
                     break joinrecoveredValue260;
                  } else {
                     recoveredValue263 = (int)(1);
                     break joinrecoveredValue260;
                  }
                  }
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue263;
                  this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                  return;
               } else {
                  if ((arg0 ? 1 : 0) == 0) {
                     joinrecoveredValue264: {
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                        
                        break joinrecoveredValue264;
                     } else {
                        byte[] recoveredValue266 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                        ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2556__u2444_((byte[])(recoveredValue266), (int)(0), (int)(32));
                        
                        break joinrecoveredValue264;
                     }
                     }
                     byte[] recoveredValue268 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue166), (int)(0), (java.lang.Object)(recoveredValue268), (int)(0), (int)(12));
                     com.spire.presentation.packages.sprhcl recoveredValue269 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                     ((com.spire.presentation.packages.sprhcl)(recoveredValue269)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue169));
                     int recoveredValue273;
                     joinrecoveredValue270: {
               if ((arg0 ? 1 : 0) == 0) {
                        recoveredValue273 = (int)(5);
                        break joinrecoveredValue270;
                     } else {
                        recoveredValue273 = (int)(1);
                        break joinrecoveredValue270;
                     }
                     }
                     ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue273;
                     this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     return;
                  } else {
                     byte[] recoveredValue274 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                     boolean recoveredValue275 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue274), (byte[])(recoveredValue166));
                     if ((recoveredValue275 ? 1 : 0) == 0) {
                        joinrecoveredValue276: {
                  if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                           
                           break joinrecoveredValue276;
                        } else {
                           byte[] recoveredValue278 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                           ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2556__u2444_((byte[])(recoveredValue278), (int)(0), (int)(32));
                           
                           break joinrecoveredValue276;
                        }
                        }
                        byte[] recoveredValue280 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue166), (int)(0), (java.lang.Object)(recoveredValue280), (int)(0), (int)(12));
                        com.spire.presentation.packages.sprhcl recoveredValue281 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                        ((com.spire.presentation.packages.sprhcl)(recoveredValue281)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue169));
                        int recoveredValue285;
                        joinrecoveredValue282: {
                  if ((arg0 ? 1 : 0) == 0) {
                           recoveredValue285 = (int)(5);
                           break joinrecoveredValue282;
                        } else {
                           recoveredValue285 = (int)(1);
                           break joinrecoveredValue282;
                        }
                        }
                        ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue285;
                        this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                        return;
                     } else {
                        if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                           java.lang.IllegalArgumentException recoveredValue289 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("h\u001de\u0012d\b+\u000en\tx\u0019+\u0012d\u0012h\u0019+\u001ad\u000e+?c\u001dH\u0014jN;,d\u0010rM8L>\\n\u0012h\u000er\f\u007f\u0015d\u0012"))))));
                           throw recoveredValue289;
                        } else {
                           byte[] recoveredValue290 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                           byte[] recoveredValue291 = ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2447_();
                           boolean recoveredValue292 = com.spire.presentation.packages.sproze.spr_u2520__u201D_((byte[])(recoveredValue290), (byte[])(recoveredValue291));
                           if (!((recoveredValue292 ? 1 : 0) == 0)) {
                              java.lang.IllegalArgumentException recoveredValue296 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("h\u001de\u0012d\b+\u000en\tx\u0019+\u0012d\u0012h\u0019+\u001ad\u000e+?c\u001dH\u0014jN;,d\u0010rM8L>\\n\u0012h\u000er\f\u007f\u0015d\u0012"))))));
                              throw recoveredValue296;
                           }
                           joinrecoveredValue297: {
                     if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue164))) {
                              
                              break joinrecoveredValue297;
                           } else {
                              byte[] recoveredValue299 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2021_;
                              ((com.spire.presentation.packages.sprtpk)(recoveredValue164)).spr_u2556__u2444_((byte[])(recoveredValue299), (int)(0), (int)(32));
                              
                              break joinrecoveredValue297;
                           }
                           }
                           byte[] recoveredValue301 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2018_;
                           java.lang.System.arraycopy((java.lang.Object)(recoveredValue166), (int)(0), (java.lang.Object)(recoveredValue301), (int)(0), (int)(12));
                           com.spire.presentation.packages.sprhcl recoveredValue302 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
                           ((com.spire.presentation.packages.sprhcl)(recoveredValue302)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue169));
                           int recoveredValue306;
                           joinrecoveredValue303: {
                     if ((arg0 ? 1 : 0) == 0) {
                              recoveredValue306 = (int)(5);
                              break joinrecoveredValue303;
                           } else {
                              recoveredValue306 = (int)(1);
                              break joinrecoveredValue303;
                           }
                           }
                           ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = recoveredValue306;
                           this.spr_u253C__u2447_((boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      this.spr_u2046__u2447_/* $VF was: spr⁆⑇ */();
      switch (this.spr_u203C_) {
         case 3:

            this.spr_u2022_[this.spr_u2122_] = (byte)i;
            if (++this.spr_u2122_ == 64) {
               this.spr_u25A2__u2446_/* $VF was: spr▢⑆ */(this.spr_u2022_, 0, 64, abyte, j);
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, j, 64);
               this.spr_u2122_ = 0;
               return 64;
            } else {
               return 0;
            }
         case 7:
            this.spr_u2022_[this.spr_u2122_] = (byte)i;
            if (++this.spr_u2122_ == this.spr_u2022_.length) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2022_, 0, 64);
               this.spr_u25A2__u2446_/* $VF was: spr▢⑆ */(this.spr_u2022_, 0, 64, abyte, j);
               System.arraycopy(this.spr_u2022_, 64, this.spr_u2022_, 0, 16);
               this.spr_u2122_ = 16;
               return 64;
            }

            return 0;
         default:
            throw new IllegalStateException();
      }
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u00B6_);
   }

   @Override
   public void spr_u233B__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      if (!(((java.lang.Object)(null)) != ((java.lang.Object)(arg0)))) {
         java.lang.NullPointerException recoveredValue3 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)(("[b\u0012,\\h\u001de\u0012d\b+\u001en\\e\tg\u0010"))))));
         throw recoveredValue3;
      }
      if (!(arg1 >= 0)) {
         java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("f3/\u0015'<fz\";/4..a8$z/?&;537?"))))));
         throw recoveredValue7;
      }
      if (!(arg2 >= 0)) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriai.spr_u2156__u201C_((java.lang.String)((",\u0010n\u0012,\\h\u001de\u0012d\b+\u001en\\e\u0019l\u001d\u007f\u0015}\u0019"))))));
         throw recoveredValue11;
      }
      int recoveredValue12 = arg0.length;
      int recoveredValue13 = (recoveredValue12 - arg2);
      if (!(arg1 <= recoveredValue13)) {
         com.spire.presentation.packages.sprddl recoveredValue17 = new com.spire.presentation.packages.sprddl((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\b41/5z#/'<$(a..5a))53."))))));
         throw recoveredValue17;
      }
      this.spr_u25D1__u2446_();
      if (arg2 <= 0) {
         return;
      } else {
         long recoveredValue18 = ((com.spire.presentation.packages.sprcal)(this)).spr_u00A7_;
         long recoveredValue19 = this.spr_u233A__u2447_((long)(recoveredValue18), (int)(arg2), (long)(-1L));
         ((com.spire.presentation.packages.sprcal)(this)).spr_u00A7_ = recoveredValue19;
         com.spire.presentation.packages.spraq recoveredValue20 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2031_;
         ((com.spire.presentation.packages.spraq)(recoveredValue20)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return;
      }
   }

   public sprcal(spraq spraq) {
      byte[] abyte3 = new byte[32];
      boolean flag3 = true;
      this.spr_u2021_ = abyte3;
      byte[] abyte2 = new byte[12];
      boolean flag2 = true;
      this.spr_u2018_ = abyte2;
      byte[] abyte1 = new byte[80];
      boolean flag1 = true;
      this.spr_u2022_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      this.spr_u203C_ = 0;
      if (null == spraq) {
         throw new NullPointerException(spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("[{\u0013g\u0005:O;I,\\h\u001de\u0012d\b+\u001en\\e\tg\u0010"));
      }

      if (16 != spraq.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()) {
         throw new IllegalArgumentException(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("f*.68krjt}a74)5z#?a;aksbl8(.a\u0017\u0000\u0019"));
      }

      this.spr_uFE3B_ = new sprhcl();
      this.spr_u2031_ = spraq;
   }

   @Override
   public void spr_u2555_(byte arg0) {
      this.spr_u25D1__u2446_();
      long recoveredValue0 = this.spr_u00A7_;
      long recoveredValue1 = this.spr_u233A__u2447_((long)(recoveredValue0), (int)(1), (long)(-1L));
      this.spr_u00A7_ = recoveredValue1;
      com.spire.presentation.packages.spraq recoveredValue2 = this.spr_u2031_;
      ((com.spire.presentation.packages.spraq)(recoveredValue2)).spr_u244A_((byte)(arg0));
      return;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      if (null == abyte) {
         throw new NullPointerException(spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0013~\b,\\h\u001de\u0012d\b+\u001en\\e\tg\u0010"));
      }

      if (i < 0) {
         throw new IllegalArgumentException(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("}./5\u0015'<fz\";/4..a8$z/?&;537?"));
      }

      this.spr_u2046__u2447_/* $VF was: spr⁆⑇ */();
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u00B6_);
      int j = 0;
      sprcal sprcal;
      switch (this.spr_u203C_) {
         case 3:

            j = this.spr_u2122_ + 16;
            if (i > abyte.length - j) {
               throw new sprwjl(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00154.1/5z#/'<$(a..5a))53."));
            }

            if (this.spr_u2122_ > 0) {
               this.spr_u25A2__u2446_/* $VF was: spr▢⑆ */(this.spr_u2022_, 0, this.spr_u2122_, abyte, i);
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, this.spr_u2122_);
            }

            sprcal = this;
            this.spr_uFE3B__u2449_/* $VF was: spr︻⑉ */(4);
            System.arraycopy(this.spr_u00B6_, 0, abyte, i + this.spr_u2122_, 16);
            break;
         case 7:
            if (this.spr_u2122_ < 16) {
               throw new sprull(spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001d\u007f\u001d+\bd\u0013+\u000fc\u0013y\b"));
            }

            j = this.spr_u2122_ - 16;
            if (i > abyte.length - j) {
               throw new sprwjl(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00154.1/5z#/'<$(a..5a))53."));
            }

            if (j > 0) {
               this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2022_, 0, j);
               this.spr_u25A2__u2446_/* $VF was: spr▢⑆ */(this.spr_u2022_, 0, j, abyte, i);
            }

            this.spr_uFE3B__u2449_/* $VF was: spr︻⑉ */(8);
            if (!sproze.spr_u224C__u222D_/* $VF was: spr≌∭ */(16, this.spr_u00B6_, 0, this.spr_u2022_, j)) {
               throw new sprull(spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u001dh\\h\u0014n\u001f`\\b\u0012+?c\u001dH\u0014jN;,d\u0010rM8L>\\m\u001db\u0010n\u0018"));
            }

            sprcal = this;
            break;
         default:
            throw new IllegalStateException();
      }

      sprcal.spr_u253C__u2447_/* $VF was: spr┼⑇ */(false, true);
      return j;
   }

   private void spr_u25A2__u2446_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      if (arg4 > arg3.length - arg2) {
         throw new sprwjl(sprinh.spr_u2156__u201C_("\u00154.1/5z#/'<$(a..5a))53."));
      } else {
         this.spr_uFE3B_.spr_u257E__uFEFF__u2014_(arg0, arg1, arg2, arg3, arg4);
         this.spr_u2046_ = this.spr_u233A__u2447_(this.spr_u2046_, arg2, 274877906880L);
      }
   }

   private void spr_u2046__u2447_() {
      switch (this.spr_u203C_) {
         case 1:
         case 2:

            this.spr_u21A0__u2447_(3);
            return;
         case 3:
         case 7:
            return;
         case 4:
            throw new IllegalStateException(spriai.spr_u2156__u201C_("H\u0014j?c\u001d9L[\u0013g\u0005:O;I+\u001fj\u0012e\u0013\u007f\\i\u0019+\u000en\tx\u0019o\\m\u0013y\\n\u0012h\u000er\f\u007f\u0015d\u0012"));
         case 5:
         case 6:
            this.spr_u21A0__u2447_(7);
            return;
         default:
            throw new IllegalStateException();
      }
   }

   private long spr_u233A__u2447_(long arg0, int arg1, long arg2) {
      if (arg0 + Long.MIN_VALUE > arg2 - (long)arg1 + Long.MIN_VALUE) {
         throw new IllegalStateException(sprinh.spr_u2156__u201C_("\r3,35z$\"\"?$>$>"));
      } else {
         return arg0 + (long)arg1;
      }
   }


   private void spr_u21A0__u2447_(int arg0) {
      long recoveredValue0 = this.spr_u00A7_;
      this.spr_uFE3C__u2447_((long)(recoveredValue0));
      this.spr_u203C_ = arg0;
      return;
   }

   private void spr_uFE3B__u2449_(int arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2046_;
      this.spr_uFE3C__u2447_((long)(recoveredValue0));
      byte[] recoveredValue1 = new byte[16];
      byte[] recoveredValue2 = recoveredValue1;
      long recoveredValue3 = ((com.spire.presentation.packages.sprcal)(this)).spr_u00A7_;
      com.spire.presentation.packages.sprpxe.spr_u233E__u2021_((long)(recoveredValue3), (byte[])(recoveredValue2), (int)(0));
      long recoveredValue4 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2046_;
      com.spire.presentation.packages.sprpxe.spr_u233E__u2021_((long)(recoveredValue4), (byte[])(recoveredValue2), (int)(8));
      com.spire.presentation.packages.spraq recoveredValue5 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2031_;
      ((com.spire.presentation.packages.spraq)(recoveredValue5)).spr_u2449_((byte[])(recoveredValue2), (int)(0), (int)(16));
      com.spire.presentation.packages.spraq recoveredValue6 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2031_;
      byte[] recoveredValue7 = ((com.spire.presentation.packages.sprcal)(this)).spr_u00B6_;
      int recoveredValue8 = ((com.spire.presentation.packages.spraq)(recoveredValue6)).spr_u257E_((byte[])(recoveredValue7), (int)(0));
      ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = arg0;
      return;
   }

   private void spr_uFE3C__u2447_(long arg0) {
      int recoveredValue0 = (int)(arg0);
      int recoveredValue1 = (recoveredValue0 & 15);
      int recoveredValue2 = recoveredValue1;
      if (0 == recoveredValue2) {
         return;
      } else {
         com.spire.presentation.packages.spraq recoveredValue3 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2031_;
         byte[] recoveredValue4 = com.spire.presentation.packages.sprcal.spr_u2019_;
         int recoveredValue5 = (16 - recoveredValue2);
         ((com.spire.presentation.packages.spraq)(recoveredValue3)).spr_u2449_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue5));
         return;
      }
   }

   private void spr_u253C__u2447_(boolean arg0, boolean arg1) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2022_;
      com.spire.presentation.packages.sproze.spr_u2579__uFE3C_((byte[])(recoveredValue0));
      if ((arg0 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.sprcal)(this)).spr_u00A7_ = 0L;
         ((com.spire.presentation.packages.sprcal)(this)).spr_u2046_ = 0L;
         ((com.spire.presentation.packages.sprcal)(this)).spr_u2122_ = 0;
         int recoveredValue1 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
         switch (recoveredValue1) {
            case 1: case 5: {
            if ((arg1 ? 1 : 0) == 0) {
               this.spr_u2544__u2447_();
               byte[] recoveredValue2 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue2))) {
                  return;
               } else {
                  byte[] recoveredValue3 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  byte[] recoveredValue4 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  int recoveredValue5 = recoveredValue4.length;
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue3), (int)(0), (int)(recoveredValue5));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhcl recoveredValue6 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
               ((com.spire.presentation.packages.sprhcl)(recoveredValue6)).spr_u2504_();
               this.spr_u2544__u2447_();
               byte[] recoveredValue7 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue7))) {
                  return;
               } else {
                  byte[] recoveredValue8 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  byte[] recoveredValue9 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  int recoveredValue10 = recoveredValue9.length;
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue8), (int)(0), (int)(recoveredValue10));
                  return;
               }
            }
            }
            case 2: case 3: case 4: {
            com.spire.presentation.packages.sprcal recoveredValue11 = (com.spire.presentation.packages.sprcal)(this);
            looprecoveredValue12: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprcal recoveredValue13 = (com.spire.presentation.packages.sprcal)(recoveredValue11);
                  recoveredValue11 = recoveredValue13;
                  continue looprecoveredValue12;
               } else {
                  ((com.spire.presentation.packages.sprcal)(recoveredValue11)).spr_u203C_ = 4;
                  return;
               }
            }
            }
            case 6: case 7: case 8: {
            ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = 5;
            if ((arg1 ? 1 : 0) == 0) {
               this.spr_u2544__u2447_();
               byte[] recoveredValue14 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue14))) {
                  return;
               } else {
                  byte[] recoveredValue15 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  byte[] recoveredValue16 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  int recoveredValue17 = recoveredValue16.length;
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue15), (int)(0), (int)(recoveredValue17));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhcl recoveredValue18 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
               ((com.spire.presentation.packages.sprhcl)(recoveredValue18)).spr_u2504_();
               this.spr_u2544__u2447_();
               byte[] recoveredValue19 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue19))) {
                  return;
               } else {
                  byte[] recoveredValue20 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  byte[] recoveredValue21 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  int recoveredValue22 = recoveredValue21.length;
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue20), (int)(0), (int)(recoveredValue22));
                  return;
               }
            }
            }
            default: {
            java.lang.IllegalStateException recoveredValue24 = new java.lang.IllegalStateException();
            throw recoveredValue24;
            }
         }
      } else {
         byte[] recoveredValue25 = ((com.spire.presentation.packages.sprcal)(this)).spr_u00B6_;
         com.spire.presentation.packages.sproze.spr_u2579__uFE3C_((byte[])(recoveredValue25));
         ((com.spire.presentation.packages.sprcal)(this)).spr_u00A7_ = 0L;
         ((com.spire.presentation.packages.sprcal)(this)).spr_u2046_ = 0L;
         ((com.spire.presentation.packages.sprcal)(this)).spr_u2122_ = 0;
         int recoveredValue26 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
         switch (recoveredValue26) {
            case 1: case 5: {
            if ((arg1 ? 1 : 0) == 0) {
               this.spr_u2544__u2447_();
               byte[] recoveredValue27 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue27))) {
                  return;
               } else {
                  byte[] recoveredValue28 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  byte[] recoveredValue29 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  int recoveredValue30 = recoveredValue29.length;
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue28), (int)(0), (int)(recoveredValue30));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhcl recoveredValue31 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
               ((com.spire.presentation.packages.sprhcl)(recoveredValue31)).spr_u2504_();
               this.spr_u2544__u2447_();
               byte[] recoveredValue32 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue32))) {
                  return;
               } else {
                  byte[] recoveredValue33 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  byte[] recoveredValue34 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  int recoveredValue35 = recoveredValue34.length;
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue33), (int)(0), (int)(recoveredValue35));
                  return;
               }
            }
            }
            case 2: case 3: case 4: {
            com.spire.presentation.packages.sprcal recoveredValue36 = (com.spire.presentation.packages.sprcal)(this);
            looprecoveredValue37: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprcal recoveredValue38 = (com.spire.presentation.packages.sprcal)(recoveredValue36);
                  recoveredValue36 = recoveredValue38;
                  continue looprecoveredValue37;
               } else {
                  ((com.spire.presentation.packages.sprcal)(recoveredValue36)).spr_u203C_ = 4;
                  return;
               }
            }
            }
            case 6: case 7: case 8: {
            ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = 5;
            if ((arg1 ? 1 : 0) == 0) {
               this.spr_u2544__u2447_();
               byte[] recoveredValue39 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue39))) {
                  return;
               } else {
                  byte[] recoveredValue40 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  byte[] recoveredValue41 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  int recoveredValue42 = recoveredValue41.length;
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue40), (int)(0), (int)(recoveredValue42));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhcl recoveredValue43 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
               ((com.spire.presentation.packages.sprhcl)(recoveredValue43)).spr_u2504_();
               this.spr_u2544__u2447_();
               byte[] recoveredValue44 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
               if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue44))) {
                  return;
               } else {
                  byte[] recoveredValue45 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  byte[] recoveredValue46 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203B_;
                  int recoveredValue47 = recoveredValue46.length;
                  ((com.spire.presentation.packages.sprcal)(this)).spr_u233B__uFEFF__u2014_((byte[])(recoveredValue45), (int)(0), (int)(recoveredValue47));
                  return;
               }
            }
            }
            default: {
            java.lang.IllegalStateException recoveredValue49 = new java.lang.IllegalStateException();
            throw recoveredValue49;
            }
         }
      }
   }

   private void spr_u25D1__u2446_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_;
      switch (recoveredValue0) {
         case 1: {
         com.spire.presentation.packages.sprcal recoveredValue1 = (com.spire.presentation.packages.sprcal)(this);
         looprecoveredValue2: while (true) {
            if (!(0 != 0)) {
               ((com.spire.presentation.packages.sprcal)(recoveredValue1)).spr_u203C_ = 2;
               return;
            }
            com.spire.presentation.packages.sprcal recoveredValue3 = (com.spire.presentation.packages.sprcal)(recoveredValue1);
            recoveredValue1 = recoveredValue3;
            continue looprecoveredValue2;
         }
         }
         case 2: case 6: {
         return;
         }
         case 3: default: {
         java.lang.IllegalStateException recoveredValue5 = new java.lang.IllegalStateException();
         throw recoveredValue5;
         }
         case 4: {
         java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u00022 \u0019);sj\u00115-#piqoa9 4/55z#?a($/2?%z'53z$4\"(8*53.4"))))));
         throw recoveredValue9;
         }
         case 5: {
         ((com.spire.presentation.packages.sprcal)(this)).spr_u203C_ = 6;
         return;
         }
      }
   }

   private void spr_u2544__u2447_() {
      byte[] recoveredValue0 = new byte[64];
      byte[] recoveredValue1 = recoveredValue0;
      tryExitrecoveredValue2: {
try {
         com.spire.presentation.packages.sprhcl recoveredValue3 = ((com.spire.presentation.packages.sprcal)(this)).spr_uFE3B_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprhcl)(recoveredValue3)).spr_u257E__uFEFF__u2014_((byte[])(recoveredValue1), (int)(0), (int)(64), (byte[])(recoveredValue1), (int)(0));
         com.spire.presentation.packages.spraq recoveredValue5 = ((com.spire.presentation.packages.sprcal)(this)).spr_u2031_;
         com.spire.presentation.packages.sprtpk recoveredValue7 = new com.spire.presentation.packages.sprtpk((byte[])(recoveredValue1), (int)(0), (int)(32));
         ((com.spire.presentation.packages.spraq)(recoveredValue5)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue7));
         
         break tryExitrecoveredValue2;
      } catch (java.lang.Throwable recoveredValue9) {
         com.spire.presentation.packages.sproze.spr_u2579__uFE3C_((byte[])(recoveredValue1));
         throw recoveredValue9;
      }
      }
      com.spire.presentation.packages.sproze.spr_u2579__uFE3C_((byte[])(recoveredValue1));
      return;
   }
}
