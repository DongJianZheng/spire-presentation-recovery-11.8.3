package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

public class sprmdm extends sprqqe {
   public int spr_u2018_;
   public static final int spr_u2020_ = 3;
   public spraem spr_u2026_ ;
   public static final int spr_u203C_ = 1;
   public Vector spr_u201D_ ;
   public static final int spr_u2031_ = 2;

   public int spr_u2594__u21AE_/* $VF was: spr▔↮ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx = new sprrvm(2);
      if (this.spr_u2026_ != null) {
         sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(0, this.spr_u2026_));
      }

      sprrvm sprrvmx__local25_14 = new sprrvm(this.spr_u201D_.size());

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u201D_.elements(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         sprrvmx__local25_14.spr_u2153__u2502_/* $VF was: spr⅓│ */((sprco)enumeration.nextElement());
      }

      sprrvmx__local25_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvmx__local25_14));
      return new sprcen(sprrvmx__local25_14);
   }

   public Object[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      if (this.spr_u2594__u21AE_/* $VF was: spr▔↮ */() == 1) {
         sproug[] asproug1 = new sproug[this.spr_u201D_.size()];
         boolean flag1 = true;
         sproug[] asproug = asproug1;

         int k;
         for (int j1 = k = 0; j1 != asproug.length; j1 = k) {
            int l1 = k;
            sproug sproug = (sproug)this.spr_u201D_.elementAt(k);
            k++;
            asproug[l1] = sproug;
         }

         return asproug;
      } else if (this.spr_u2594__u21AE_/* $VF was: spr▔↮ */() == 2) {
         sprlem[] asprlem1 = new sprlem[this.spr_u201D_.size()];
         boolean flag = true;
         sprlem[] asprlem = asprlem1;

         int j;
         for (int i1 = j = 0; i1 != asprlem.length; i1 = j) {
            int k1 = j;
            sprlem sprlem = (sprlem)this.spr_u201D_.elementAt(j);
            j++;
            asprlem[k1] = sprlem;
         }

         return asprlem;
      } else {
         sprkgn[] asprkgn1 = new sprkgn[this.spr_u201D_.size()];
         boolean flag2 = true;
         sprkgn[] asprkgn = asprkgn1;

         int i;
         for (int l = i = 0; l != asprkgn.length; l = i) {
            int i2 = i;
            sprkgn sprkgn = (sprkgn)this.spr_u201D_.elementAt(i);
            i++;
            asprkgn[i2] = sprkgn;
         }

         return asprkgn;
      }
   }

   public spraem spr_u2153__u21AE_/* $VF was: spr⅓↮ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprmdm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmdm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmdm)(null);
         } else {
            com.spire.presentation.packages.sprmdm recoveredValue3 = new com.spire.presentation.packages.sprmdm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmdm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmdm recoveredValue4 = (com.spire.presentation.packages.sprmdm)(arg0);
         return (com.spire.presentation.packages.sprmdm)(recoveredValue4);
      }
   }


   private sprmdm(com.spire.presentation.packages.sprszm arg0) {
      super();
      this.spr_u2026_ = null;
      java.util.Vector recoveredValue1 = new java.util.Vector();
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2018_ = -1;
      int recoveredValue2 = 0;
      com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      boolean recoveredValue4 = ((java.lang.Object)(recoveredValue3) instanceof com.spire.presentation.packages.sprnvm);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue5 != 2) {
            com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue2));
            boolean recoveredValue7 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprszm);
            if (!((recoveredValue7 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("&\"\u0006`!(\u001c+)9\u001c?;4\u00069\t5H(\u0006.\u0007)\u0001#\u000f"))))));
               throw recoveredValue11;
            }
            com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue2));
            com.spire.presentation.packages.sprszm recoveredValue13 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue12));
            com.spire.presentation.packages.sprszm recoveredValue14 = recoveredValue13;
            java.util.Enumeration recoveredValue15 = ((com.spire.presentation.packages.sprszm)(recoveredValue13)).spr_u2532__u222B_();
            java.util.Enumeration recoveredValue16 = recoveredValue15;
            java.util.Enumeration recoveredValue17 = (java.util.Enumeration)(recoveredValue15);
            looprecoveredValue18: while (true) {
               boolean recoveredValue19 = ((java.util.Enumeration)(recoveredValue17)).hasMoreElements();
               if ((recoveredValue19 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue20 = ((java.util.Enumeration)(recoveredValue16)).nextElement();
                  com.spire.presentation.packages.sprxgf recoveredValue21 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue20));
                  com.spire.presentation.packages.sprxgf recoveredValue22 = recoveredValue21;
                  boolean recoveredValue23 = ((java.lang.Object)(recoveredValue21) instanceof com.spire.presentation.packages.sprlem);
                  if ((recoveredValue23 ? 1 : 0) == 0) {
                     boolean recoveredValue24 = ((java.lang.Object)(recoveredValue22) instanceof com.spire.presentation.packages.sprkgn);
                     if ((recoveredValue24 ? 1 : 0) == 0) {
                        boolean recoveredValue25 = ((java.lang.Object)(recoveredValue22) instanceof com.spire.presentation.packages.sprfvg);
                        if ((recoveredValue25 ? 1 : 0) == 0) {
                           java.lang.IllegalArgumentException recoveredValue29 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcxz.spr_u2156__u201C_((java.lang.String)(("Qww6ew\u007fcv6gocs3s}u|rzxt6ZsgpRbgd@o}brn"))))));
                           throw recoveredValue29;
                        } else {
                           int recoveredValue30 = 1;
                           int recoveredValue31 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                           if (recoveredValue31 >= 0) {
                              int recoveredValue32 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                              if (!(recoveredValue30 == recoveredValue32)) {
                                 java.lang.IllegalArgumentException recoveredValue36 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                                 throw recoveredValue36;
                              }
                              java.util.Vector recoveredValue37 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                              ((java.util.Vector)(recoveredValue37)).addElement((java.lang.Object)(recoveredValue22));
                              java.util.Enumeration recoveredValue38 = (java.util.Enumeration)(recoveredValue16);
                              recoveredValue17 = recoveredValue38;
                              continue looprecoveredValue18;
                           } else {
                              this.spr_u2018_ = recoveredValue30;
                              int recoveredValue39 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                              if (!(recoveredValue30 == recoveredValue39)) {
                                 java.lang.IllegalArgumentException recoveredValue43 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                                 throw recoveredValue43;
                              }
                              java.util.Vector recoveredValue44 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                              ((java.util.Vector)(recoveredValue44)).addElement((java.lang.Object)(recoveredValue22));
                              java.util.Enumeration recoveredValue45 = (java.util.Enumeration)(recoveredValue16);
                              recoveredValue17 = recoveredValue45;
                              continue looprecoveredValue18;
                           }
                        }
                     } else {
                        int recoveredValue46 = 3;
                        int recoveredValue47 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (recoveredValue47 >= 0) {
                           int recoveredValue48 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                           if (!(recoveredValue46 == recoveredValue48)) {
                              java.lang.IllegalArgumentException recoveredValue52 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                              throw recoveredValue52;
                           }
                           java.util.Vector recoveredValue53 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                           ((java.util.Vector)(recoveredValue53)).addElement((java.lang.Object)(recoveredValue22));
                           java.util.Enumeration recoveredValue54 = (java.util.Enumeration)(recoveredValue16);
                           recoveredValue17 = recoveredValue54;
                           continue looprecoveredValue18;
                        } else {
                           this.spr_u2018_ = recoveredValue46;
                           int recoveredValue55 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                           if (!(recoveredValue46 == recoveredValue55)) {
                              java.lang.IllegalArgumentException recoveredValue59 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                              throw recoveredValue59;
                           }
                           java.util.Vector recoveredValue60 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                           ((java.util.Vector)(recoveredValue60)).addElement((java.lang.Object)(recoveredValue22));
                           java.util.Enumeration recoveredValue61 = (java.util.Enumeration)(recoveredValue16);
                           recoveredValue17 = recoveredValue61;
                           continue looprecoveredValue18;
                        }
                     }
                  } else {
                     int recoveredValue62 = 2;
                     int recoveredValue63 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                     if (recoveredValue63 >= 0) {
                        int recoveredValue64 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (!(recoveredValue62 == recoveredValue64)) {
                           java.lang.IllegalArgumentException recoveredValue68 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                           throw recoveredValue68;
                        }
                        java.util.Vector recoveredValue69 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                        ((java.util.Vector)(recoveredValue69)).addElement((java.lang.Object)(recoveredValue22));
                        java.util.Enumeration recoveredValue70 = (java.util.Enumeration)(recoveredValue16);
                        recoveredValue17 = recoveredValue70;
                        continue looprecoveredValue18;
                     } else {
                        this.spr_u2018_ = recoveredValue62;
                        int recoveredValue71 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (!(recoveredValue62 == recoveredValue71)) {
                           java.lang.IllegalArgumentException recoveredValue75 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                           throw recoveredValue75;
                        }
                        java.util.Vector recoveredValue76 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                        ((java.util.Vector)(recoveredValue76)).addElement((java.lang.Object)(recoveredValue22));
                        java.util.Enumeration recoveredValue77 = (java.util.Enumeration)(recoveredValue16);
                        recoveredValue17 = recoveredValue77;
                        continue looprecoveredValue18;
                     }
                  }
               }
            }
         } else {
            int recoveredValue78 = recoveredValue2 + (1);
            com.spire.presentation.packages.sprco recoveredValue79 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.spraem recoveredValue80 = com.spire.presentation.packages.spraem.spr_u2531__u201C_((java.lang.Object)(recoveredValue79));
            this.spr_u2026_ = recoveredValue80;
            com.spire.presentation.packages.sprco recoveredValue81 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue78));
            boolean recoveredValue82 = ((java.lang.Object)(recoveredValue81) instanceof com.spire.presentation.packages.sprszm);
            if (!((recoveredValue82 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue86 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("&\"\u0006`!(\u001c+)9\u001c?;4\u00069\t5H(\u0006.\u0007)\u0001#\u000f"))))));
               throw recoveredValue86;
            }
            com.spire.presentation.packages.sprco recoveredValue87 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue78));
            com.spire.presentation.packages.sprszm recoveredValue88 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue87));
            com.spire.presentation.packages.sprszm recoveredValue89 = recoveredValue88;
            java.util.Enumeration recoveredValue90 = ((com.spire.presentation.packages.sprszm)(recoveredValue88)).spr_u2532__u222B_();
            java.util.Enumeration recoveredValue91 = recoveredValue90;
            java.util.Enumeration recoveredValue92 = (java.util.Enumeration)(recoveredValue90);
            looprecoveredValue93: while (true) {
               boolean recoveredValue94 = ((java.util.Enumeration)(recoveredValue92)).hasMoreElements();
               if ((recoveredValue94 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue95 = ((java.util.Enumeration)(recoveredValue91)).nextElement();
                  com.spire.presentation.packages.sprxgf recoveredValue96 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue95));
                  com.spire.presentation.packages.sprxgf recoveredValue97 = recoveredValue96;
                  boolean recoveredValue98 = ((java.lang.Object)(recoveredValue96) instanceof com.spire.presentation.packages.sprlem);
                  if ((recoveredValue98 ? 1 : 0) == 0) {
                     boolean recoveredValue99 = ((java.lang.Object)(recoveredValue97) instanceof com.spire.presentation.packages.sprkgn);
                     if ((recoveredValue99 ? 1 : 0) == 0) {
                        boolean recoveredValue100 = ((java.lang.Object)(recoveredValue97) instanceof com.spire.presentation.packages.sprfvg);
                        if ((recoveredValue100 ? 1 : 0) == 0) {
                           java.lang.IllegalArgumentException recoveredValue104 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcxz.spr_u2156__u201C_((java.lang.String)(("Qww6ew\u007fcv6gocs3s}u|rzxt6ZsgpRbgd@o}brn"))))));
                           throw recoveredValue104;
                        } else {
                           int recoveredValue105 = 1;
                           int recoveredValue106 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                           if (recoveredValue106 >= 0) {
                              int recoveredValue107 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                              if (!(recoveredValue105 == recoveredValue107)) {
                                 java.lang.IllegalArgumentException recoveredValue111 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                                 throw recoveredValue111;
                              }
                              java.util.Vector recoveredValue112 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                              ((java.util.Vector)(recoveredValue112)).addElement((java.lang.Object)(recoveredValue97));
                              java.util.Enumeration recoveredValue113 = (java.util.Enumeration)(recoveredValue91);
                              recoveredValue92 = recoveredValue113;
                              continue looprecoveredValue93;
                           } else {
                              this.spr_u2018_ = recoveredValue105;
                              int recoveredValue114 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                              if (!(recoveredValue105 == recoveredValue114)) {
                                 java.lang.IllegalArgumentException recoveredValue118 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                                 throw recoveredValue118;
                              }
                              java.util.Vector recoveredValue119 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                              ((java.util.Vector)(recoveredValue119)).addElement((java.lang.Object)(recoveredValue97));
                              java.util.Enumeration recoveredValue120 = (java.util.Enumeration)(recoveredValue91);
                              recoveredValue92 = recoveredValue120;
                              continue looprecoveredValue93;
                           }
                        }
                     } else {
                        int recoveredValue121 = 3;
                        int recoveredValue122 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (recoveredValue122 >= 0) {
                           int recoveredValue123 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                           if (!(recoveredValue121 == recoveredValue123)) {
                              java.lang.IllegalArgumentException recoveredValue127 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                              throw recoveredValue127;
                           }
                           java.util.Vector recoveredValue128 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                           ((java.util.Vector)(recoveredValue128)).addElement((java.lang.Object)(recoveredValue97));
                           java.util.Enumeration recoveredValue129 = (java.util.Enumeration)(recoveredValue91);
                           recoveredValue92 = recoveredValue129;
                           continue looprecoveredValue93;
                        } else {
                           this.spr_u2018_ = recoveredValue121;
                           int recoveredValue130 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                           if (!(recoveredValue121 == recoveredValue130)) {
                              java.lang.IllegalArgumentException recoveredValue134 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                              throw recoveredValue134;
                           }
                           java.util.Vector recoveredValue135 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                           ((java.util.Vector)(recoveredValue135)).addElement((java.lang.Object)(recoveredValue97));
                           java.util.Enumeration recoveredValue136 = (java.util.Enumeration)(recoveredValue91);
                           recoveredValue92 = recoveredValue136;
                           continue looprecoveredValue93;
                        }
                     }
                  } else {
                     int recoveredValue137 = 2;
                     int recoveredValue138 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                     if (recoveredValue138 >= 0) {
                        int recoveredValue139 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (!(recoveredValue137 == recoveredValue139)) {
                           java.lang.IllegalArgumentException recoveredValue143 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                           throw recoveredValue143;
                        }
                        java.util.Vector recoveredValue144 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                        ((java.util.Vector)(recoveredValue144)).addElement((java.lang.Object)(recoveredValue97));
                        java.util.Enumeration recoveredValue145 = (java.util.Enumeration)(recoveredValue91);
                        recoveredValue92 = recoveredValue145;
                        continue looprecoveredValue93;
                     } else {
                        this.spr_u2018_ = recoveredValue137;
                        int recoveredValue146 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (!(recoveredValue137 == recoveredValue146)) {
                           java.lang.IllegalArgumentException recoveredValue150 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                           throw recoveredValue150;
                        }
                        java.util.Vector recoveredValue151 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                        ((java.util.Vector)(recoveredValue151)).addElement((java.lang.Object)(recoveredValue97));
                        java.util.Enumeration recoveredValue152 = (java.util.Enumeration)(recoveredValue91);
                        recoveredValue92 = recoveredValue152;
                        continue looprecoveredValue93;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprco recoveredValue153 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprnvm recoveredValue154 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue153));
         int recoveredValue155 = recoveredValue2 + (1);
         com.spire.presentation.packages.spraem recoveredValue156 = com.spire.presentation.packages.spraem.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue154), (boolean)(((0 & 1) != 0)));
         this.spr_u2026_ = recoveredValue156;
         com.spire.presentation.packages.sprco recoveredValue157 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue155));
         boolean recoveredValue158 = ((java.lang.Object)(recoveredValue157) instanceof com.spire.presentation.packages.sprszm);
         if (!((recoveredValue158 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue162 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("&\"\u0006`!(\u001c+)9\u001c?;4\u00069\t5H(\u0006.\u0007)\u0001#\u000f"))))));
            throw recoveredValue162;
         }
         com.spire.presentation.packages.sprco recoveredValue163 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue155));
         com.spire.presentation.packages.sprszm recoveredValue164 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue163));
         com.spire.presentation.packages.sprszm recoveredValue165 = recoveredValue164;
         java.util.Enumeration recoveredValue166 = ((com.spire.presentation.packages.sprszm)(recoveredValue164)).spr_u2532__u222B_();
         java.util.Enumeration recoveredValue167 = recoveredValue166;
         java.util.Enumeration recoveredValue168 = (java.util.Enumeration)(recoveredValue166);
         looprecoveredValue169: while (true) {
            boolean recoveredValue170 = ((java.util.Enumeration)(recoveredValue168)).hasMoreElements();
            if ((recoveredValue170 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue171 = ((java.util.Enumeration)(recoveredValue167)).nextElement();
               com.spire.presentation.packages.sprxgf recoveredValue172 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue171));
               com.spire.presentation.packages.sprxgf recoveredValue173 = recoveredValue172;
               boolean recoveredValue174 = ((java.lang.Object)(recoveredValue172) instanceof com.spire.presentation.packages.sprlem);
               if ((recoveredValue174 ? 1 : 0) == 0) {
                  boolean recoveredValue175 = ((java.lang.Object)(recoveredValue173) instanceof com.spire.presentation.packages.sprkgn);
                  if ((recoveredValue175 ? 1 : 0) == 0) {
                     boolean recoveredValue176 = ((java.lang.Object)(recoveredValue173) instanceof com.spire.presentation.packages.sprfvg);
                     if ((recoveredValue176 ? 1 : 0) == 0) {
                        java.lang.IllegalArgumentException recoveredValue180 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcxz.spr_u2156__u201C_((java.lang.String)(("Qww6ew\u007fcv6gocs3s}u|rzxt6ZsgpRbgd@o}brn"))))));
                        throw recoveredValue180;
                     } else {
                        int recoveredValue181 = 1;
                        int recoveredValue182 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (recoveredValue182 >= 0) {
                           int recoveredValue183 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                           if (!(recoveredValue181 == recoveredValue183)) {
                              java.lang.IllegalArgumentException recoveredValue187 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                              throw recoveredValue187;
                           }
                           java.util.Vector recoveredValue188 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                           ((java.util.Vector)(recoveredValue188)).addElement((java.lang.Object)(recoveredValue173));
                           java.util.Enumeration recoveredValue189 = (java.util.Enumeration)(recoveredValue167);
                           recoveredValue168 = recoveredValue189;
                           continue looprecoveredValue169;
                        } else {
                           this.spr_u2018_ = recoveredValue181;
                           int recoveredValue190 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                           if (!(recoveredValue181 == recoveredValue190)) {
                              java.lang.IllegalArgumentException recoveredValue194 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                              throw recoveredValue194;
                           }
                           java.util.Vector recoveredValue195 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                           ((java.util.Vector)(recoveredValue195)).addElement((java.lang.Object)(recoveredValue173));
                           java.util.Enumeration recoveredValue196 = (java.util.Enumeration)(recoveredValue167);
                           recoveredValue168 = recoveredValue196;
                           continue looprecoveredValue169;
                        }
                     }
                  } else {
                     int recoveredValue197 = 3;
                     int recoveredValue198 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                     if (recoveredValue198 >= 0) {
                        int recoveredValue199 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (!(recoveredValue197 == recoveredValue199)) {
                           java.lang.IllegalArgumentException recoveredValue203 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                           throw recoveredValue203;
                        }
                        java.util.Vector recoveredValue204 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                        ((java.util.Vector)(recoveredValue204)).addElement((java.lang.Object)(recoveredValue173));
                        java.util.Enumeration recoveredValue205 = (java.util.Enumeration)(recoveredValue167);
                        recoveredValue168 = recoveredValue205;
                        continue looprecoveredValue169;
                     } else {
                        this.spr_u2018_ = recoveredValue197;
                        int recoveredValue206 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                        if (!(recoveredValue197 == recoveredValue206)) {
                           java.lang.IllegalArgumentException recoveredValue210 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                           throw recoveredValue210;
                        }
                        java.util.Vector recoveredValue211 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                        ((java.util.Vector)(recoveredValue211)).addElement((java.lang.Object)(recoveredValue173));
                        java.util.Enumeration recoveredValue212 = (java.util.Enumeration)(recoveredValue167);
                        recoveredValue168 = recoveredValue212;
                        continue looprecoveredValue169;
                     }
                  }
               } else {
                  int recoveredValue213 = 2;
                  int recoveredValue214 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                  if (recoveredValue214 >= 0) {
                     int recoveredValue215 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                     if (!(recoveredValue213 == recoveredValue215)) {
                        java.lang.IllegalArgumentException recoveredValue219 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                        throw recoveredValue219;
                     }
                     java.util.Vector recoveredValue220 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                     ((java.util.Vector)(recoveredValue220)).addElement((java.lang.Object)(recoveredValue173));
                     java.util.Enumeration recoveredValue221 = (java.util.Enumeration)(recoveredValue167);
                     recoveredValue168 = recoveredValue221;
                     continue looprecoveredValue169;
                  } else {
                     this.spr_u2018_ = recoveredValue213;
                     int recoveredValue222 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u2018_;
                     if (!(recoveredValue213 == recoveredValue222)) {
                        java.lang.IllegalArgumentException recoveredValue226 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjvo.spr_u2156__u201C_((java.lang.String)(("\u0000\u00015H\"\u000em\u001e,\u00048\rm\u001c4\u0018(\u001bm\u0001#H\u0004\r9\u000e\f\u001c9\u001a\u001e\u0011#\u001c,\u0010"))))));
                        throw recoveredValue226;
                     }
                     java.util.Vector recoveredValue227 = ((com.spire.presentation.packages.sprmdm)(this)).spr_u201D_;
                     ((java.util.Vector)(recoveredValue227)).addElement((java.lang.Object)(recoveredValue173));
                     java.util.Enumeration recoveredValue228 = (java.util.Enumeration)(recoveredValue167);
                     recoveredValue168 = recoveredValue228;
                     continue looprecoveredValue169;
                  }
               }
            }
         }
      }
   }
}
