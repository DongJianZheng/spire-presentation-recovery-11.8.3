package com.spire.presentation.packages;

import java.util.Date;

public class sprfxp {
   public final sprecq spr_u2022_;
   private long spr_u00AE_;
   private String spr_u00A9_;
   private int spr_u2019_ = -1;
   private String spr_u00B6_;
   private Date spr_u201C_;
   private long spr_u2018_;
   private Date spr_u2020_;
   private Date spr_u2026_;
   private String spr_u203C_;
   public final long spr_u201D_;
   public final sprkaq spr_u2031_;

   public com.spire.presentation.packages.spruop spr_u2500_() {
      com.spire.presentation.packages.spruop recoveredValue0 = this.spr_u25A2__u2536_();
      com.spire.presentation.packages.spruop recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprecq recoveredValue2 = ((com.spire.presentation.packages.spruop)(recoveredValue0)).spr_u2031_;
      if (recoveredValue2 == null) {
         return (com.spire.presentation.packages.spruop)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprecq recoveredValue3 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
         com.spire.presentation.packages.sprugq recoveredValue4 = ((com.spire.presentation.packages.sprecq)(recoveredValue3)).spr_u258B__u2533_();
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprugq)(recoveredValue4)).spr_u25D0__u2534_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.spruop)(recoveredValue1);
         } else {
            com.spire.presentation.packages.spruop recoveredValue7 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(null), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
            return (com.spire.presentation.packages.spruop)(recoveredValue7);
         }
      }
   }

   public sprfxp(long i, sprecq sprecq, sprkaq sprkaq) {
      this.spr_u201D_ = i;
      this.spr_u2022_ = sprecq;
      this.spr_u2031_ = sprkaq;
      if (sprkaq != null) {
         sprycq sprycq = sprkaq.spr_u2546__u2533_/* $VF was: spr╆┳ */();
         int j = 0;
         int k = sprycq.spr_u2339_/* $VF was: spr⌹ */();

         for (int l = j; l < k; l = ++j) {
            String s = sprycq.spr_u2525__u2533_/* $VF was: spr┥┳ */(j);
            String s1 = sprycq.spr_u21C6__u2533_/* $VF was: spr⇆┳ */(j);
            if ("Date".equalsIgnoreCase(s)) {
               this.spr_u2020_ = sprdvp.spr_u251E__u2512_/* $VF was: spr┞┒ */(s1);
               this.spr_u00B6_ = s1;
            } else if (sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("qnD\u007fFsG").equalsIgnoreCase(s)) {
               this.spr_u201C_ = sprdvp.spr_u251E__u2512_/* $VF was: spr┞┒ */(s1);
            } else if (sprixl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003Z<Obv _&]&^+").equalsIgnoreCase(s)) {
               this.spr_u2026_ = sprdvp.spr_u251E__u2512_/* $VF was: spr┞┒ */(s1);
               this.spr_u00A9_ = s1;
            } else if (sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("S`wS").equalsIgnoreCase(s)) {
               this.spr_u203C_ = s1;
            } else if (sprixl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\\*").equalsIgnoreCase(s)) {
               this.spr_u2019_ = sprotp.spr_u250F__u2536_/* $VF was: spr┏┶ */(s1, -1);
            } else if (sprevp.spr_u2018_.equalsIgnoreCase(s)) {
               this.spr_u2018_ = Long.parseLong(s1);
            } else if (sprevp.spr_u201D_.equalsIgnoreCase(s)) {
               this.spr_u00AE_ = Long.parseLong(s1);
            }
         }
      }
   }

   private com.spire.presentation.packages.spruop spr_u25A2__u2536_() {
      com.spire.presentation.packages.sprkaq recoveredValue0 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
      if (!(recoveredValue0 != null)) {
         com.spire.presentation.packages.spruop recoveredValue3 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_)), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
         return (com.spire.presentation.packages.spruop)(recoveredValue3);
      }
      com.spire.presentation.packages.sprecq recoveredValue4 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprecq)(recoveredValue4)).spr_u203B__u2533_();
      if ((recoveredValue5 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprkaq recoveredValue6 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
         com.spire.presentation.packages.sprecq recoveredValue7 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
         boolean recoveredValue8 = com.spire.presentation.packages.spruop.spr_u258A__u2536_((com.spire.presentation.packages.sprkaq)(recoveredValue6), (com.spire.presentation.packages.sprecq)(recoveredValue7));
         if (!((recoveredValue8 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.spruop recoveredValue11 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_)), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
            return (com.spire.presentation.packages.spruop)(recoveredValue11);
         }
         com.spire.presentation.packages.sprecq recoveredValue12 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
         com.spire.presentation.packages.sprugq recoveredValue13 = ((com.spire.presentation.packages.sprecq)(recoveredValue12)).spr_u258B__u2533_();
         com.spire.presentation.packages.sprugq recoveredValue14 = recoveredValue13;
         boolean recoveredValue15 = ((com.spire.presentation.packages.sprugq)(recoveredValue13)).spr_u253C__u2534_();
         if ((recoveredValue15 ? 1 : 0) != 0) {
            com.spire.presentation.packages.spruop recoveredValue18 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_)), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
            return (com.spire.presentation.packages.spruop)(recoveredValue18);
         } else {
            com.spire.presentation.packages.sprecq recoveredValue19 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
            boolean recoveredValue20 = com.spire.presentation.packages.sprfxp.spr_u25CF__u2536_((com.spire.presentation.packages.sprecq)(recoveredValue19));
            if (!((recoveredValue20 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.spruop recoveredValue23 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_)), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
               return (com.spire.presentation.packages.spruop)(recoveredValue23);
            }
            long recoveredValue24 = this.spr_u233C__u2536_();
            long recoveredValue25 = recoveredValue24;
            long recoveredValue26 = this.spr_u2578__u2536_();
            long recoveredValue27 = recoveredValue26;
            int recoveredValue28 = ((com.spire.presentation.packages.sprugq)(recoveredValue14)).spr_u25A4__u2532_();
            long recoveredValue38;
            joinrecoveredValue29: {
      if (recoveredValue28 == -1) {
               recoveredValue38 = (long)(recoveredValue27);
               break joinrecoveredValue29;
            } else {
               java.util.concurrent.TimeUnit recoveredValue31 = java.util.concurrent.TimeUnit.SECONDS;
               int recoveredValue32 = ((com.spire.presentation.packages.sprugq)(recoveredValue14)).spr_u25A4__u2532_();
               long recoveredValue33 = (long)(recoveredValue32);
               long recoveredValue34 = ((java.util.concurrent.TimeUnit)(recoveredValue31)).toMillis((long)(recoveredValue33));
               long recoveredValue35 = java.lang.Math.min((long)(recoveredValue27), (long)(recoveredValue34));
               long recoveredValue36 = recoveredValue35;
               recoveredValue38 = (long)(recoveredValue36);
               break joinrecoveredValue29;
            }
            }
            long recoveredValue39 = 0L;
            int recoveredValue40 = ((com.spire.presentation.packages.sprugq)(recoveredValue14)).spr_u2158__u2533_();
            long recoveredValue49;
            joinrecoveredValue41: {
      if (recoveredValue40 == -1) {
               recoveredValue49 = (long)(recoveredValue39);
               break joinrecoveredValue41;
            } else {
               java.util.concurrent.TimeUnit recoveredValue43 = java.util.concurrent.TimeUnit.SECONDS;
               int recoveredValue44 = ((com.spire.presentation.packages.sprugq)(recoveredValue14)).spr_u2158__u2533_();
               long recoveredValue45 = (long)(recoveredValue44);
               long recoveredValue46 = ((java.util.concurrent.TimeUnit)(recoveredValue43)).toMillis((long)(recoveredValue45));
               long recoveredValue47 = recoveredValue46;
               recoveredValue49 = (long)(recoveredValue47);
               break joinrecoveredValue41;
            }
            }
            long recoveredValue50 = 0L;
            com.spire.presentation.packages.sprkaq recoveredValue51 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
            com.spire.presentation.packages.sprugq recoveredValue52 = ((com.spire.presentation.packages.sprkaq)(recoveredValue51)).spr_u258B__u2533_();
            com.spire.presentation.packages.sprugq recoveredValue53 = recoveredValue52;
            boolean recoveredValue54 = ((com.spire.presentation.packages.sprugq)(recoveredValue52)).spr_u257E__u2532_();
            long recoveredValue65;
            joinrecoveredValue55: {
      if ((recoveredValue54 ? 1 : 0) != 0) {
               recoveredValue65 = (long)(recoveredValue50);
               break joinrecoveredValue55;
            } else {
               int recoveredValue57 = ((com.spire.presentation.packages.sprugq)(recoveredValue14)).spr_u2109__u2533_();
               if (recoveredValue57 == -1) {
                  recoveredValue65 = (long)(recoveredValue50);
                  break joinrecoveredValue55;
               } else {
                  java.util.concurrent.TimeUnit recoveredValue59 = java.util.concurrent.TimeUnit.SECONDS;
                  int recoveredValue60 = ((com.spire.presentation.packages.sprugq)(recoveredValue14)).spr_u2109__u2533_();
                  long recoveredValue61 = (long)(recoveredValue60);
                  long recoveredValue62 = ((java.util.concurrent.TimeUnit)(recoveredValue59)).toMillis((long)(recoveredValue61));
                  long recoveredValue63 = recoveredValue62;
                  recoveredValue65 = (long)(recoveredValue63);
                  break joinrecoveredValue55;
               }
            }
            }
            boolean recoveredValue66 = ((com.spire.presentation.packages.sprugq)(recoveredValue53)).spr_u253C__u2534_();
            if ((recoveredValue66 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprecq recoveredValue67 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
               com.spire.presentation.packages.sprcbq recoveredValue68 = ((com.spire.presentation.packages.sprecq)(recoveredValue67)).spr_u2444__u2533_();
               com.spire.presentation.packages.sprcbq recoveredValue69 = recoveredValue68;
               java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u203C_;
               joinrecoveredValue71: {
         if (recoveredValue70 == null) {
                  java.util.Date recoveredValue72 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2026_;
                  if (recoveredValue72 == null) {
                     java.util.Date recoveredValue73 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
                     joinrecoveredValue74: {
               if (recoveredValue73 == null) {
                        
                        break joinrecoveredValue74;
                     } else {
                        java.lang.String recoveredValue76 = "\u0006]bv _&]&^+\u0016\u001cR!X*";
                        java.lang.String recoveredValue77 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue76));
                        java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprcbq recoveredValue79 = ((com.spire.presentation.packages.sprcbq)(recoveredValue69)).spr_u2500__u2534_((java.lang.String)(recoveredValue77), (java.lang.String)(recoveredValue78));
                        
                        break joinrecoveredValue74;
                     }
                     }
                     
                     break joinrecoveredValue71;
                  } else {
                     java.lang.String recoveredValue82 = "}p\u0019[[r]p]sP;g\u007fZuQ";
                     java.lang.String recoveredValue83 = com.spire.presentation.packages.sprnuc.spr_u2156__u201C_((java.lang.String)(recoveredValue82));
                     java.lang.String recoveredValue84 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprcbq recoveredValue85 = ((com.spire.presentation.packages.sprcbq)(recoveredValue69)).spr_u2500__u2534_((java.lang.String)(recoveredValue83), (java.lang.String)(recoveredValue84));
                     
                     break joinrecoveredValue71;
                  }
               } else {
                  java.lang.String recoveredValue87 = "\u0006]bu U*\u0016\u0002Z;X'";
                  java.lang.String recoveredValue88 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue87));
                  java.lang.String recoveredValue89 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprcbq recoveredValue90 = ((com.spire.presentation.packages.sprcbq)(recoveredValue69)).spr_u2500__u2534_((java.lang.String)(recoveredValue88), (java.lang.String)(recoveredValue89));
                  
                  break joinrecoveredValue71;
               }
               }
               com.spire.presentation.packages.sprecq recoveredValue92 = ((com.spire.presentation.packages.sprcbq)(recoveredValue69)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprecq recoveredValue93 = recoveredValue92;
               boolean recoveredValue94 = com.spire.presentation.packages.sprfxp.spr_u25CF__u2536_((com.spire.presentation.packages.sprecq)(recoveredValue92));
               if ((recoveredValue94 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spruop recoveredValue96 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(recoveredValue93), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue96);
               } else {
                  com.spire.presentation.packages.spruop recoveredValue98 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(recoveredValue93), (com.spire.presentation.packages.sprkaq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_)), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue98);
               }
            } else {
               long recoveredValue99 = (recoveredValue25 + recoveredValue49);
               long recoveredValue100 = (recoveredValue38 + recoveredValue65);
               int recoveredValue101 = (recoveredValue99 > recoveredValue100 ? 1 : recoveredValue99 == recoveredValue100 ? 0 : -1);
               if (!(recoveredValue101 >= 0)) {
                  com.spire.presentation.packages.sprkaq recoveredValue102 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprmfq recoveredValue103 = ((com.spire.presentation.packages.sprkaq)(recoveredValue102)).spr_u2444__u2533_();
                  com.spire.presentation.packages.sprmfq recoveredValue104 = recoveredValue103;
                  long recoveredValue105 = (recoveredValue25 + recoveredValue49);
                  int recoveredValue106 = (recoveredValue105 > recoveredValue38 ? 1 : recoveredValue105 == recoveredValue38 ? 0 : -1);
                  joinrecoveredValue107: {
            if (recoveredValue106 < 0) {
                     
                     break joinrecoveredValue107;
                  } else {
                     java.lang.String recoveredValue109 = "Warning";
                     java.lang.String recoveredValue110 = "~\n\u007f\u001b\u0007O;K\u001ai\u0003x U!^,O&T!\u001bmi*H?T!H*\u001b&HoH;Z#^m";
                     java.lang.String recoveredValue111 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue110));
                     com.spire.presentation.packages.sprmfq recoveredValue112 = ((com.spire.presentation.packages.sprmfq)(recoveredValue104)).spr_u250F__u2446_((java.lang.String)(recoveredValue109), (java.lang.String)(recoveredValue111));
                     
                     break joinrecoveredValue107;
                  }
                  }
                  long recoveredValue114 = 86400000L;
                  int recoveredValue115 = (recoveredValue25 > recoveredValue114 ? 1 : recoveredValue25 == recoveredValue114 ? 0 : -1);
                  joinrecoveredValue116: {
            if (recoveredValue115 <= 0) {
                     
                     break joinrecoveredValue116;
                  } else {
                     boolean recoveredValue118 = this.spr_u2120__u2536_();
                     if ((recoveredValue118 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue116;
                     } else {
                        java.lang.String recoveredValue120 = "Warning";
                        java.lang.String recoveredValue121 = "'\u0005%\u0014^@bDCfZwyZxQu@\u007f[x\u00144|sAd]e@\u007fW6QnD\u007fFw@\u007f[x\u0016";
                        java.lang.String recoveredValue122 = com.spire.presentation.packages.sprnuc.spr_u2156__u201C_((java.lang.String)(recoveredValue121));
                        com.spire.presentation.packages.sprmfq recoveredValue123 = ((com.spire.presentation.packages.sprmfq)(recoveredValue104)).spr_u250F__u2446_((java.lang.String)(recoveredValue120), (java.lang.String)(recoveredValue122));
                        
                        break joinrecoveredValue116;
                     }
                  }
                  }
                  com.spire.presentation.packages.spruop recoveredValue127 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(null), (com.spire.presentation.packages.sprkaq)((((com.spire.presentation.packages.sprmfq)(recoveredValue104)).spr_u2535__u2013_())), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue127);
               }
               com.spire.presentation.packages.sprecq recoveredValue128 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
               com.spire.presentation.packages.sprcbq recoveredValue129 = ((com.spire.presentation.packages.sprecq)(recoveredValue128)).spr_u2444__u2533_();
               com.spire.presentation.packages.sprcbq recoveredValue130 = recoveredValue129;
               java.lang.String recoveredValue131 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u203C_;
               joinrecoveredValue132: {
         if (recoveredValue131 == null) {
                  java.util.Date recoveredValue133 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2026_;
                  if (recoveredValue133 == null) {
                     java.util.Date recoveredValue134 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
                     joinrecoveredValue135: {
               if (recoveredValue134 == null) {
                        
                        break joinrecoveredValue135;
                     } else {
                        java.lang.String recoveredValue137 = "\u0006]bv _&]&^+\u0016\u001cR!X*";
                        java.lang.String recoveredValue138 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue137));
                        java.lang.String recoveredValue139 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprcbq recoveredValue140 = ((com.spire.presentation.packages.sprcbq)(recoveredValue130)).spr_u2500__u2534_((java.lang.String)(recoveredValue138), (java.lang.String)(recoveredValue139));
                        
                        break joinrecoveredValue135;
                     }
                     }
                     
                     break joinrecoveredValue132;
                  } else {
                     java.lang.String recoveredValue143 = "}p\u0019[[r]p]sP;g\u007fZuQ";
                     java.lang.String recoveredValue144 = com.spire.presentation.packages.sprnuc.spr_u2156__u201C_((java.lang.String)(recoveredValue143));
                     java.lang.String recoveredValue145 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprcbq recoveredValue146 = ((com.spire.presentation.packages.sprcbq)(recoveredValue130)).spr_u2500__u2534_((java.lang.String)(recoveredValue144), (java.lang.String)(recoveredValue145));
                     
                     break joinrecoveredValue132;
                  }
               } else {
                  java.lang.String recoveredValue148 = "\u0006]bu U*\u0016\u0002Z;X'";
                  java.lang.String recoveredValue149 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue148));
                  java.lang.String recoveredValue150 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprcbq recoveredValue151 = ((com.spire.presentation.packages.sprcbq)(recoveredValue130)).spr_u2500__u2534_((java.lang.String)(recoveredValue149), (java.lang.String)(recoveredValue150));
                  
                  break joinrecoveredValue132;
               }
               }
               com.spire.presentation.packages.sprecq recoveredValue153 = ((com.spire.presentation.packages.sprcbq)(recoveredValue130)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprecq recoveredValue154 = recoveredValue153;
               boolean recoveredValue155 = com.spire.presentation.packages.sprfxp.spr_u25CF__u2536_((com.spire.presentation.packages.sprecq)(recoveredValue153));
               if ((recoveredValue155 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spruop recoveredValue157 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(recoveredValue154), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue157);
               } else {
                  com.spire.presentation.packages.spruop recoveredValue159 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(recoveredValue154), (com.spire.presentation.packages.sprkaq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_)), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue159);
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprkaq recoveredValue160 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
         com.spire.presentation.packages.spreeq recoveredValue161 = ((com.spire.presentation.packages.sprkaq)(recoveredValue160)).spr_u2023__u2533_();
         if (!(recoveredValue161 != null)) {
            com.spire.presentation.packages.spruop recoveredValue164 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_)), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
            return (com.spire.presentation.packages.spruop)(recoveredValue164);
         }
         com.spire.presentation.packages.sprkaq recoveredValue165 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
         com.spire.presentation.packages.sprecq recoveredValue166 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
         boolean recoveredValue167 = com.spire.presentation.packages.spruop.spr_u258A__u2536_((com.spire.presentation.packages.sprkaq)(recoveredValue165), (com.spire.presentation.packages.sprecq)(recoveredValue166));
         if (!((recoveredValue167 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.spruop recoveredValue170 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_)), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
            return (com.spire.presentation.packages.spruop)(recoveredValue170);
         }
         com.spire.presentation.packages.sprecq recoveredValue171 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
         com.spire.presentation.packages.sprugq recoveredValue172 = ((com.spire.presentation.packages.sprecq)(recoveredValue171)).spr_u258B__u2533_();
         com.spire.presentation.packages.sprugq recoveredValue173 = recoveredValue172;
         boolean recoveredValue174 = ((com.spire.presentation.packages.sprugq)(recoveredValue172)).spr_u253C__u2534_();
         if ((recoveredValue174 ? 1 : 0) != 0) {
            com.spire.presentation.packages.spruop recoveredValue177 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_)), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
            return (com.spire.presentation.packages.spruop)(recoveredValue177);
         } else {
            com.spire.presentation.packages.sprecq recoveredValue178 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
            boolean recoveredValue179 = com.spire.presentation.packages.sprfxp.spr_u25CF__u2536_((com.spire.presentation.packages.sprecq)(recoveredValue178));
            if (!((recoveredValue179 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.spruop recoveredValue182 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_)), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
               return (com.spire.presentation.packages.spruop)(recoveredValue182);
            }
            long recoveredValue183 = this.spr_u233C__u2536_();
            long recoveredValue184 = recoveredValue183;
            long recoveredValue185 = this.spr_u2578__u2536_();
            long recoveredValue186 = recoveredValue185;
            int recoveredValue187 = ((com.spire.presentation.packages.sprugq)(recoveredValue173)).spr_u25A4__u2532_();
            long recoveredValue197;
            joinrecoveredValue188: {
      if (recoveredValue187 == -1) {
               recoveredValue197 = (long)(recoveredValue186);
               break joinrecoveredValue188;
            } else {
               java.util.concurrent.TimeUnit recoveredValue190 = java.util.concurrent.TimeUnit.SECONDS;
               int recoveredValue191 = ((com.spire.presentation.packages.sprugq)(recoveredValue173)).spr_u25A4__u2532_();
               long recoveredValue192 = (long)(recoveredValue191);
               long recoveredValue193 = ((java.util.concurrent.TimeUnit)(recoveredValue190)).toMillis((long)(recoveredValue192));
               long recoveredValue194 = java.lang.Math.min((long)(recoveredValue186), (long)(recoveredValue193));
               long recoveredValue195 = recoveredValue194;
               recoveredValue197 = (long)(recoveredValue195);
               break joinrecoveredValue188;
            }
            }
            long recoveredValue198 = 0L;
            int recoveredValue199 = ((com.spire.presentation.packages.sprugq)(recoveredValue173)).spr_u2158__u2533_();
            long recoveredValue208;
            joinrecoveredValue200: {
      if (recoveredValue199 == -1) {
               recoveredValue208 = (long)(recoveredValue198);
               break joinrecoveredValue200;
            } else {
               java.util.concurrent.TimeUnit recoveredValue202 = java.util.concurrent.TimeUnit.SECONDS;
               int recoveredValue203 = ((com.spire.presentation.packages.sprugq)(recoveredValue173)).spr_u2158__u2533_();
               long recoveredValue204 = (long)(recoveredValue203);
               long recoveredValue205 = ((java.util.concurrent.TimeUnit)(recoveredValue202)).toMillis((long)(recoveredValue204));
               long recoveredValue206 = recoveredValue205;
               recoveredValue208 = (long)(recoveredValue206);
               break joinrecoveredValue200;
            }
            }
            long recoveredValue209 = 0L;
            com.spire.presentation.packages.sprkaq recoveredValue210 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
            com.spire.presentation.packages.sprugq recoveredValue211 = ((com.spire.presentation.packages.sprkaq)(recoveredValue210)).spr_u258B__u2533_();
            com.spire.presentation.packages.sprugq recoveredValue212 = recoveredValue211;
            boolean recoveredValue213 = ((com.spire.presentation.packages.sprugq)(recoveredValue211)).spr_u257E__u2532_();
            long recoveredValue224;
            joinrecoveredValue214: {
      if ((recoveredValue213 ? 1 : 0) != 0) {
               recoveredValue224 = (long)(recoveredValue209);
               break joinrecoveredValue214;
            } else {
               int recoveredValue216 = ((com.spire.presentation.packages.sprugq)(recoveredValue173)).spr_u2109__u2533_();
               if (recoveredValue216 == -1) {
                  recoveredValue224 = (long)(recoveredValue209);
                  break joinrecoveredValue214;
               } else {
                  java.util.concurrent.TimeUnit recoveredValue218 = java.util.concurrent.TimeUnit.SECONDS;
                  int recoveredValue219 = ((com.spire.presentation.packages.sprugq)(recoveredValue173)).spr_u2109__u2533_();
                  long recoveredValue220 = (long)(recoveredValue219);
                  long recoveredValue221 = ((java.util.concurrent.TimeUnit)(recoveredValue218)).toMillis((long)(recoveredValue220));
                  long recoveredValue222 = recoveredValue221;
                  recoveredValue224 = (long)(recoveredValue222);
                  break joinrecoveredValue214;
               }
            }
            }
            boolean recoveredValue225 = ((com.spire.presentation.packages.sprugq)(recoveredValue212)).spr_u253C__u2534_();
            if ((recoveredValue225 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprecq recoveredValue226 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
               com.spire.presentation.packages.sprcbq recoveredValue227 = ((com.spire.presentation.packages.sprecq)(recoveredValue226)).spr_u2444__u2533_();
               com.spire.presentation.packages.sprcbq recoveredValue228 = recoveredValue227;
               java.lang.String recoveredValue229 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u203C_;
               joinrecoveredValue230: {
         if (recoveredValue229 == null) {
                  java.util.Date recoveredValue231 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2026_;
                  if (recoveredValue231 == null) {
                     java.util.Date recoveredValue232 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
                     joinrecoveredValue233: {
               if (recoveredValue232 == null) {
                        
                        break joinrecoveredValue233;
                     } else {
                        java.lang.String recoveredValue235 = "\u0006]bv _&]&^+\u0016\u001cR!X*";
                        java.lang.String recoveredValue236 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue235));
                        java.lang.String recoveredValue237 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprcbq recoveredValue238 = ((com.spire.presentation.packages.sprcbq)(recoveredValue228)).spr_u2500__u2534_((java.lang.String)(recoveredValue236), (java.lang.String)(recoveredValue237));
                        
                        break joinrecoveredValue233;
                     }
                     }
                     
                     break joinrecoveredValue230;
                  } else {
                     java.lang.String recoveredValue241 = "}p\u0019[[r]p]sP;g\u007fZuQ";
                     java.lang.String recoveredValue242 = com.spire.presentation.packages.sprnuc.spr_u2156__u201C_((java.lang.String)(recoveredValue241));
                     java.lang.String recoveredValue243 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprcbq recoveredValue244 = ((com.spire.presentation.packages.sprcbq)(recoveredValue228)).spr_u2500__u2534_((java.lang.String)(recoveredValue242), (java.lang.String)(recoveredValue243));
                     
                     break joinrecoveredValue230;
                  }
               } else {
                  java.lang.String recoveredValue246 = "\u0006]bu U*\u0016\u0002Z;X'";
                  java.lang.String recoveredValue247 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue246));
                  java.lang.String recoveredValue248 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprcbq recoveredValue249 = ((com.spire.presentation.packages.sprcbq)(recoveredValue228)).spr_u2500__u2534_((java.lang.String)(recoveredValue247), (java.lang.String)(recoveredValue248));
                  
                  break joinrecoveredValue230;
               }
               }
               com.spire.presentation.packages.sprecq recoveredValue251 = ((com.spire.presentation.packages.sprcbq)(recoveredValue228)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprecq recoveredValue252 = recoveredValue251;
               boolean recoveredValue253 = com.spire.presentation.packages.sprfxp.spr_u25CF__u2536_((com.spire.presentation.packages.sprecq)(recoveredValue251));
               if ((recoveredValue253 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spruop recoveredValue255 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(recoveredValue252), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue255);
               } else {
                  com.spire.presentation.packages.spruop recoveredValue257 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(recoveredValue252), (com.spire.presentation.packages.sprkaq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_)), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue257);
               }
            } else {
               long recoveredValue258 = (recoveredValue184 + recoveredValue208);
               long recoveredValue259 = (recoveredValue197 + recoveredValue224);
               int recoveredValue260 = (recoveredValue258 > recoveredValue259 ? 1 : recoveredValue258 == recoveredValue259 ? 0 : -1);
               if (!(recoveredValue260 >= 0)) {
                  com.spire.presentation.packages.sprkaq recoveredValue261 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprmfq recoveredValue262 = ((com.spire.presentation.packages.sprkaq)(recoveredValue261)).spr_u2444__u2533_();
                  com.spire.presentation.packages.sprmfq recoveredValue263 = recoveredValue262;
                  long recoveredValue264 = (recoveredValue184 + recoveredValue208);
                  int recoveredValue265 = (recoveredValue264 > recoveredValue197 ? 1 : recoveredValue264 == recoveredValue197 ? 0 : -1);
                  joinrecoveredValue266: {
            if (recoveredValue265 < 0) {
                     
                     break joinrecoveredValue266;
                  } else {
                     java.lang.String recoveredValue268 = "Warning";
                     java.lang.String recoveredValue269 = "~\n\u007f\u001b\u0007O;K\u001ai\u0003x U!^,O&T!\u001bmi*H?T!H*\u001b&HoH;Z#^m";
                     java.lang.String recoveredValue270 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue269));
                     com.spire.presentation.packages.sprmfq recoveredValue271 = ((com.spire.presentation.packages.sprmfq)(recoveredValue263)).spr_u250F__u2446_((java.lang.String)(recoveredValue268), (java.lang.String)(recoveredValue270));
                     
                     break joinrecoveredValue266;
                  }
                  }
                  long recoveredValue273 = 86400000L;
                  int recoveredValue274 = (recoveredValue184 > recoveredValue273 ? 1 : recoveredValue184 == recoveredValue273 ? 0 : -1);
                  joinrecoveredValue275: {
            if (recoveredValue274 <= 0) {
                     
                     break joinrecoveredValue275;
                  } else {
                     boolean recoveredValue277 = this.spr_u2120__u2536_();
                     if ((recoveredValue277 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue275;
                     } else {
                        java.lang.String recoveredValue279 = "Warning";
                        java.lang.String recoveredValue280 = "'\u0005%\u0014^@bDCfZwyZxQu@\u007f[x\u00144|sAd]e@\u007fW6QnD\u007fFw@\u007f[x\u0016";
                        java.lang.String recoveredValue281 = com.spire.presentation.packages.sprnuc.spr_u2156__u201C_((java.lang.String)(recoveredValue280));
                        com.spire.presentation.packages.sprmfq recoveredValue282 = ((com.spire.presentation.packages.sprmfq)(recoveredValue263)).spr_u250F__u2446_((java.lang.String)(recoveredValue279), (java.lang.String)(recoveredValue281));
                        
                        break joinrecoveredValue275;
                     }
                  }
                  }
                  com.spire.presentation.packages.spruop recoveredValue286 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(null), (com.spire.presentation.packages.sprkaq)((((com.spire.presentation.packages.sprmfq)(recoveredValue263)).spr_u2535__u2013_())), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue286);
               }
               com.spire.presentation.packages.sprecq recoveredValue287 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2022_;
               com.spire.presentation.packages.sprcbq recoveredValue288 = ((com.spire.presentation.packages.sprecq)(recoveredValue287)).spr_u2444__u2533_();
               com.spire.presentation.packages.sprcbq recoveredValue289 = recoveredValue288;
               java.lang.String recoveredValue290 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u203C_;
               joinrecoveredValue291: {
         if (recoveredValue290 == null) {
                  java.util.Date recoveredValue292 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2026_;
                  if (recoveredValue292 == null) {
                     java.util.Date recoveredValue293 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
                     joinrecoveredValue294: {
               if (recoveredValue293 == null) {
                        
                        break joinrecoveredValue294;
                     } else {
                        java.lang.String recoveredValue296 = "\u0006]bv _&]&^+\u0016\u001cR!X*";
                        java.lang.String recoveredValue297 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue296));
                        java.lang.String recoveredValue298 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprcbq recoveredValue299 = ((com.spire.presentation.packages.sprcbq)(recoveredValue289)).spr_u2500__u2534_((java.lang.String)(recoveredValue297), (java.lang.String)(recoveredValue298));
                        
                        break joinrecoveredValue294;
                     }
                     }
                     
                     break joinrecoveredValue291;
                  } else {
                     java.lang.String recoveredValue302 = "}p\u0019[[r]p]sP;g\u007fZuQ";
                     java.lang.String recoveredValue303 = com.spire.presentation.packages.sprnuc.spr_u2156__u201C_((java.lang.String)(recoveredValue302));
                     java.lang.String recoveredValue304 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00A9_;
                     com.spire.presentation.packages.sprcbq recoveredValue305 = ((com.spire.presentation.packages.sprcbq)(recoveredValue289)).spr_u2500__u2534_((java.lang.String)(recoveredValue303), (java.lang.String)(recoveredValue304));
                     
                     break joinrecoveredValue291;
                  }
               } else {
                  java.lang.String recoveredValue307 = "\u0006]bu U*\u0016\u0002Z;X'";
                  java.lang.String recoveredValue308 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue307));
                  java.lang.String recoveredValue309 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprcbq recoveredValue310 = ((com.spire.presentation.packages.sprcbq)(recoveredValue289)).spr_u2500__u2534_((java.lang.String)(recoveredValue308), (java.lang.String)(recoveredValue309));
                  
                  break joinrecoveredValue291;
               }
               }
               com.spire.presentation.packages.sprecq recoveredValue312 = ((com.spire.presentation.packages.sprcbq)(recoveredValue289)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprecq recoveredValue313 = recoveredValue312;
               boolean recoveredValue314 = com.spire.presentation.packages.sprfxp.spr_u25CF__u2536_((com.spire.presentation.packages.sprecq)(recoveredValue312));
               if ((recoveredValue314 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spruop recoveredValue316 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(recoveredValue313), (com.spire.presentation.packages.sprkaq)(null), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue316);
               } else {
                  com.spire.presentation.packages.spruop recoveredValue318 = new com.spire.presentation.packages.spruop((com.spire.presentation.packages.sprecq)(recoveredValue313), (com.spire.presentation.packages.sprkaq)((((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_)), (com.spire.presentation.packages.sprwup)(null));
                  return (com.spire.presentation.packages.spruop)(recoveredValue318);
               }
            }
         }
      }
   }

   private long spr_u2578__u2536_() {
      com.spire.presentation.packages.sprkaq recoveredValue0 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
      com.spire.presentation.packages.sprugq recoveredValue1 = ((com.spire.presentation.packages.sprkaq)(recoveredValue0)).spr_u258B__u2533_();
      com.spire.presentation.packages.sprugq recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprugq)(recoveredValue1)).spr_u25A4__u2532_();
      if (!(recoveredValue3 == -1)) {
         java.util.concurrent.TimeUnit recoveredValue4 = java.util.concurrent.TimeUnit.SECONDS;
         int recoveredValue5 = ((com.spire.presentation.packages.sprugq)(recoveredValue2)).spr_u25A4__u2532_();
         long recoveredValue6 = (long)(recoveredValue5);
         long recoveredValue7 = ((java.util.concurrent.TimeUnit)(recoveredValue4)).toMillis((long)(recoveredValue6));
         return (long)(recoveredValue7);
      }
      java.util.Date recoveredValue8 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u201C_;
      if (!(recoveredValue8 == null)) {
         java.util.Date recoveredValue9 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
         if (recoveredValue9 == null) {
            long recoveredValue10 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue11 = recoveredValue10;
            java.util.Date recoveredValue12 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u201C_;
            long recoveredValue13 = ((java.util.Date)(recoveredValue12)).getTime();
            long recoveredValue14 = (recoveredValue13 - recoveredValue11);
            long recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (recoveredValue14 > 0L ? 1 : recoveredValue14 == 0L ? 0 : -1);
            if (!(recoveredValue16 <= 0)) {
               return (long)(recoveredValue15);
            }
            return (long)(0L);
         } else {
            java.util.Date recoveredValue17 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
            long recoveredValue18 = ((java.util.Date)(recoveredValue17)).getTime();
            long recoveredValue19 = recoveredValue18;
            java.util.Date recoveredValue20 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u201C_;
            long recoveredValue21 = ((java.util.Date)(recoveredValue20)).getTime();
            long recoveredValue22 = (recoveredValue21 - recoveredValue19);
            long recoveredValue23 = recoveredValue22;
            int recoveredValue24 = (recoveredValue22 > 0L ? 1 : recoveredValue22 == 0L ? 0 : -1);
            if (!(recoveredValue24 <= 0)) {
               return (long)(recoveredValue23);
            }
            return (long)(0L);
         }
      }
      java.util.Date recoveredValue25 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2026_;
      if (recoveredValue25 == null) {
         return (long)(0L);
      } else {
         com.spire.presentation.packages.sprkaq recoveredValue26 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
         com.spire.presentation.packages.sprecq recoveredValue27 = ((com.spire.presentation.packages.sprkaq)(recoveredValue26)).spr_u2120__u00AE_();
         com.spire.presentation.packages.sprehq recoveredValue28 = ((com.spire.presentation.packages.sprecq)(recoveredValue27)).spr_u258C__u2533_();
         java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprehq)(recoveredValue28)).spr_u2328__u2533_();
         if (!(recoveredValue29 != null)) {
            java.util.Date recoveredValue30 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
            if (recoveredValue30 == null) {
               long recoveredValue31 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2018_;
               long recoveredValue32 = recoveredValue31;
               java.util.Date recoveredValue33 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2026_;
               long recoveredValue34 = ((java.util.Date)(recoveredValue33)).getTime();
               long recoveredValue35 = (recoveredValue32 - recoveredValue34);
               long recoveredValue36 = recoveredValue35;
               int recoveredValue37 = (recoveredValue35 > 0L ? 1 : recoveredValue35 == 0L ? 0 : -1);
               if (!(recoveredValue37 <= 0)) {
                  long recoveredValue38 = (recoveredValue36 / 10L);
                  return (long)(recoveredValue38);
               }
               return (long)(0L);
            } else {
               java.util.Date recoveredValue39 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
               long recoveredValue40 = ((java.util.Date)(recoveredValue39)).getTime();
               long recoveredValue41 = recoveredValue40;
               java.util.Date recoveredValue42 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2026_;
               long recoveredValue43 = ((java.util.Date)(recoveredValue42)).getTime();
               long recoveredValue44 = (recoveredValue41 - recoveredValue43);
               long recoveredValue45 = recoveredValue44;
               int recoveredValue46 = (recoveredValue44 > 0L ? 1 : recoveredValue44 == 0L ? 0 : -1);
               if (!(recoveredValue46 <= 0)) {
                  long recoveredValue47 = (recoveredValue45 / 10L);
                  return (long)(recoveredValue47);
               }
               return (long)(0L);
            }
         }
         return (long)(0L);
      }
   }

   private long spr_u233C__u2536_() {
      java.util.Date recoveredValue0 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
      if (recoveredValue0 == null) {
         long recoveredValue1 = 0L;
         int recoveredValue2 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2019_;
         if (recoveredValue2 == -1) {
            long recoveredValue3 = recoveredValue1;
            long recoveredValue4 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue5 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2018_;
            long recoveredValue6 = (recoveredValue4 - recoveredValue5);
            long recoveredValue7 = recoveredValue6;
            long recoveredValue8 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u201D_;
            long recoveredValue9 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue10 = (recoveredValue8 - recoveredValue9);
            long recoveredValue11 = recoveredValue10;
            long recoveredValue12 = (recoveredValue3 + recoveredValue7);
            long recoveredValue13 = (recoveredValue12 + recoveredValue11);
            return (long)(recoveredValue13);
         } else {
            java.util.concurrent.TimeUnit recoveredValue14 = java.util.concurrent.TimeUnit.SECONDS;
            int recoveredValue15 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2019_;
            long recoveredValue16 = (long)(recoveredValue15);
            long recoveredValue17 = ((java.util.concurrent.TimeUnit)(recoveredValue14)).toMillis((long)(recoveredValue16));
            long recoveredValue18 = java.lang.Math.max((long)(recoveredValue1), (long)(recoveredValue17));
            long recoveredValue19 = recoveredValue18;
            long recoveredValue20 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue21 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2018_;
            long recoveredValue22 = (recoveredValue20 - recoveredValue21);
            long recoveredValue23 = recoveredValue22;
            long recoveredValue24 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u201D_;
            long recoveredValue25 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue26 = (recoveredValue24 - recoveredValue25);
            long recoveredValue27 = recoveredValue26;
            long recoveredValue28 = (recoveredValue19 + recoveredValue23);
            long recoveredValue29 = (recoveredValue28 + recoveredValue27);
            return (long)(recoveredValue29);
         }
      } else {
         long recoveredValue30 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
         java.util.Date recoveredValue31 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2020_;
         long recoveredValue32 = ((java.util.Date)(recoveredValue31)).getTime();
         long recoveredValue33 = (recoveredValue30 - recoveredValue32);
         long recoveredValue34 = java.lang.Math.max((long)(0L), (long)(recoveredValue33));
         long recoveredValue35 = recoveredValue34;
         int recoveredValue36 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2019_;
         if (recoveredValue36 == -1) {
            long recoveredValue37 = recoveredValue35;
            long recoveredValue38 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue39 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2018_;
            long recoveredValue40 = (recoveredValue38 - recoveredValue39);
            long recoveredValue41 = recoveredValue40;
            long recoveredValue42 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u201D_;
            long recoveredValue43 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue44 = (recoveredValue42 - recoveredValue43);
            long recoveredValue45 = recoveredValue44;
            long recoveredValue46 = (recoveredValue37 + recoveredValue41);
            long recoveredValue47 = (recoveredValue46 + recoveredValue45);
            return (long)(recoveredValue47);
         } else {
            java.util.concurrent.TimeUnit recoveredValue48 = java.util.concurrent.TimeUnit.SECONDS;
            int recoveredValue49 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2019_;
            long recoveredValue50 = (long)(recoveredValue49);
            long recoveredValue51 = ((java.util.concurrent.TimeUnit)(recoveredValue48)).toMillis((long)(recoveredValue50));
            long recoveredValue52 = java.lang.Math.max((long)(recoveredValue35), (long)(recoveredValue51));
            long recoveredValue53 = recoveredValue52;
            long recoveredValue54 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue55 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2018_;
            long recoveredValue56 = (recoveredValue54 - recoveredValue55);
            long recoveredValue57 = recoveredValue56;
            long recoveredValue58 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u201D_;
            long recoveredValue59 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u00AE_;
            long recoveredValue60 = (recoveredValue58 - recoveredValue59);
            long recoveredValue61 = recoveredValue60;
            long recoveredValue62 = (recoveredValue53 + recoveredValue57);
            long recoveredValue63 = (recoveredValue62 + recoveredValue61);
            return (long)(recoveredValue63);
         }
      }
   }

   private boolean spr_u2120__u2536_() {
      com.spire.presentation.packages.sprkaq recoveredValue0 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u2031_;
      com.spire.presentation.packages.sprugq recoveredValue1 = ((com.spire.presentation.packages.sprkaq)(recoveredValue0)).spr_u258B__u2533_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprugq)(recoveredValue1)).spr_u25A4__u2532_();
      if (recoveredValue2 != -1) {
         return ((0 & 1) != 0);
      } else {
         java.util.Date recoveredValue3 = ((com.spire.presentation.packages.sprfxp)(this)).spr_u201C_;
         if (!(recoveredValue3 != null)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }

   private static boolean spr_u25CF__u2536_(com.spire.presentation.packages.sprecq arg0) {
      java.lang.String recoveredValue0 = "\u0006]bv _&]&^+\u0016\u001cR!X*";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprecq)(arg0)).spr_u2540__u2533_((java.lang.String)(recoveredValue1));
      if (recoveredValue2 != null) {
         return ((1 & 1) != 0);
      } else {
         java.lang.String recoveredValue3 = "}p\u0019X[xQ;yw@u\\";
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprnuc.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
         java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprecq)(arg0)).spr_u2540__u2533_((java.lang.String)(recoveredValue4));
         if (!(recoveredValue5 == null)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }
}
