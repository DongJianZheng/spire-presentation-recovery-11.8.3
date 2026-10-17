package com.spire.presentation.packages;

@sprtea
public class sprknn {
   private static final int spr_u00A9_ = 33;
   private byte[] spr_u2019_;
   private static final String spr_u00B6_ = "<~";
   private boolean spr_u201C_;
   private boolean spr_u2018_;
   private long spr_u2020_;
   private static final String spr_u2026_ = "~>";
   private static final int spr_u203C_ = 75;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @sprtea
   public static java.lang.String spr_u2031__u250C_(byte[] arg0, boolean arg1, boolean arg2) {
      com.spire.presentation.packages.sprknn recoveredValue1 = new com.spire.presentation.packages.sprknn((boolean)(arg1), (boolean)(arg2));
      java.lang.String recoveredValue2 = recoveredValue1.spr_u251C__u201D_((byte[])(arg0));
      return (java.lang.String)(recoveredValue2);
   }


   private sprknn(boolean arg0, boolean arg1) {
      super();
      byte[] recoveredValue0 = new byte[5];
      this.spr_u2019_ = recoveredValue0;
      byte[] recoveredValue1 = new byte[4];
      this.spr_u2031_ = recoveredValue1;
      this.spr_u2018_ = arg0;
      this.spr_u201C_ = arg1;
      return;
   }

   private java.lang.String spr_u251C__u201D_(byte[] arg0) {
      java.lang.StringBuilder recoveredValue8 = new java.lang.StringBuilder((int)((((arg0.length) * ((((((com.spire.presentation.packages.sprknn)(this)).spr_u2019_).length) / ((((com.spire.presentation.packages.sprknn)(this)).spr_u2031_).length)))))));
      java.lang.StringBuilder recoveredValue9 = recoveredValue8;
      ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_ = 0;
      boolean recoveredValue10 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2018_;
      if ((recoveredValue10 ? 1 : 0) == 0) {
         int recoveredValue11 = 0;
         ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = 0L;
         byte[] recoveredValue12 = arg0;
         int recoveredValue13 = arg0.length;
         int recoveredValue14 = recoveredValue13;
         int recoveredValue15 = 0;
         int recoveredValue16 = (int)(recoveredValue11);
         int recoveredValue17 = (int)(recoveredValue15);
         int recoveredValue18 = (int)(0);
         looprecoveredValue19: while (true) {
            if (recoveredValue18 >= recoveredValue14) {
               if (recoveredValue16 <= 0) {
                  boolean recoveredValue20 = ((com.spire.presentation.packages.sprknn)(this)).spr_u201C_;
                  if ((recoveredValue20 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
                     return (java.lang.String)(recoveredValue21);
                  } else {
                     java.lang.String recoveredValue22 = "~>";
                     this.spr_u2584__u250B_((java.lang.StringBuilder)(recoveredValue9), (java.lang.String)(recoveredValue22));
                     java.lang.String recoveredValue23 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
                     return (java.lang.String)(recoveredValue23);
                  }
               } else {
                  int recoveredValue24 = (recoveredValue16 + 1);
                  this.spr_u2594__u250B_((int)(recoveredValue24), (java.lang.StringBuilder)(recoveredValue9));
                  boolean recoveredValue25 = ((com.spire.presentation.packages.sprknn)(this)).spr_u201C_;
                  if ((recoveredValue25 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue26 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
                     return (java.lang.String)(recoveredValue26);
                  } else {
                     java.lang.String recoveredValue27 = "~>";
                     this.spr_u2584__u250B_((java.lang.StringBuilder)(recoveredValue9), (java.lang.String)(recoveredValue27));
                     java.lang.String recoveredValue28 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
                     return (java.lang.String)(recoveredValue28);
                  }
               }
            } else {
               byte recoveredValue29 = recoveredValue12[recoveredValue17];
               byte recoveredValue30 = recoveredValue29;
               byte[] recoveredValue31 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2031_;
               int recoveredValue32 = recoveredValue31.length;
               int recoveredValue33 = (recoveredValue32 - 1);
               if (recoveredValue16 < recoveredValue33) {
                  long recoveredValue34 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_;
                  int recoveredValue35 = (recoveredValue30 & 255);
                  int recoveredValue36 = (recoveredValue16 * 8);
                  int recoveredValue37 = (24 - recoveredValue36);
                  int recoveredValue38 = (recoveredValue35 << recoveredValue37);
                  int recoveredValue39 = recoveredValue16 + (1);
                  long recoveredValue40 = (long)(recoveredValue38);
                  long recoveredValue41 = (recoveredValue34 | recoveredValue40);
                  ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = recoveredValue41;
                  int recoveredValue42 = recoveredValue17 + (1);
                  int recoveredValue43 = (int)(recoveredValue39);
                  int recoveredValue44 = (int)(recoveredValue42);
                  int recoveredValue45 = (int)(recoveredValue42);
                  recoveredValue16 = recoveredValue43;
                  recoveredValue17 = recoveredValue44;
                  recoveredValue18 = recoveredValue45;
                  continue looprecoveredValue19;
               } else {
                  long recoveredValue46 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_;
                  int recoveredValue47 = (recoveredValue30 & 255);
                  long recoveredValue48 = (long)(recoveredValue47);
                  long recoveredValue49 = (recoveredValue46 | recoveredValue48);
                  ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = recoveredValue49;
                  long recoveredValue50 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_;
                  long recoveredValue51 = (recoveredValue50 & 4294967295L);
                  int recoveredValue52 = (recoveredValue51 > 0L ? 1 : recoveredValue51 == 0L ? 0 : -1);
                  if (recoveredValue52 != 0) {
                     this.spr_u215C__u250B_((java.lang.StringBuilder)(recoveredValue9));
                     ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = 0L;
                     int recoveredValue53 = 0;
                     int recoveredValue54 = recoveredValue17 + (1);
                     int recoveredValue55 = (int)(recoveredValue53);
                     int recoveredValue56 = (int)(recoveredValue54);
                     int recoveredValue57 = (int)(recoveredValue54);
                     recoveredValue16 = recoveredValue55;
                     recoveredValue17 = recoveredValue56;
                     recoveredValue18 = recoveredValue57;
                     continue looprecoveredValue19;
                  } else {
                     this.spr_u2503__u250C_((java.lang.StringBuilder)(recoveredValue9), (char)((char)(122)));
                     ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = 0L;
                     int recoveredValue58 = 0;
                     int recoveredValue59 = recoveredValue17 + (1);
                     int recoveredValue60 = (int)(recoveredValue58);
                     int recoveredValue61 = (int)(recoveredValue59);
                     int recoveredValue62 = (int)(recoveredValue59);
                     recoveredValue16 = recoveredValue60;
                     recoveredValue17 = recoveredValue61;
                     recoveredValue18 = recoveredValue62;
                     continue looprecoveredValue19;
                  }
               }
            }
         }
      } else {
         java.lang.String recoveredValue63 = "<~";
         this.spr_u2584__u250B_((java.lang.StringBuilder)(recoveredValue9), (java.lang.String)(recoveredValue63));
         int recoveredValue64 = 0;
         ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = 0L;
         byte[] recoveredValue65 = arg0;
         int recoveredValue66 = arg0.length;
         int recoveredValue67 = recoveredValue66;
         int recoveredValue68 = 0;
         int recoveredValue69 = (int)(recoveredValue64);
         int recoveredValue70 = (int)(recoveredValue68);
         int recoveredValue71 = (int)(0);
         looprecoveredValue72: while (true) {
            if (recoveredValue71 >= recoveredValue67) {
               if (recoveredValue69 <= 0) {
                  boolean recoveredValue73 = ((com.spire.presentation.packages.sprknn)(this)).spr_u201C_;
                  if ((recoveredValue73 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue74 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
                     return (java.lang.String)(recoveredValue74);
                  } else {
                     java.lang.String recoveredValue75 = "~>";
                     this.spr_u2584__u250B_((java.lang.StringBuilder)(recoveredValue9), (java.lang.String)(recoveredValue75));
                     java.lang.String recoveredValue76 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
                     return (java.lang.String)(recoveredValue76);
                  }
               } else {
                  int recoveredValue77 = (recoveredValue69 + 1);
                  this.spr_u2594__u250B_((int)(recoveredValue77), (java.lang.StringBuilder)(recoveredValue9));
                  boolean recoveredValue78 = ((com.spire.presentation.packages.sprknn)(this)).spr_u201C_;
                  if ((recoveredValue78 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
                     return (java.lang.String)(recoveredValue79);
                  } else {
                     java.lang.String recoveredValue80 = "~>";
                     this.spr_u2584__u250B_((java.lang.StringBuilder)(recoveredValue9), (java.lang.String)(recoveredValue80));
                     java.lang.String recoveredValue81 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
                     return (java.lang.String)(recoveredValue81);
                  }
               }
            } else {
               byte recoveredValue82 = recoveredValue65[recoveredValue70];
               byte recoveredValue83 = recoveredValue82;
               byte[] recoveredValue84 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2031_;
               int recoveredValue85 = recoveredValue84.length;
               int recoveredValue86 = (recoveredValue85 - 1);
               if (recoveredValue69 < recoveredValue86) {
                  long recoveredValue87 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_;
                  int recoveredValue88 = (recoveredValue83 & 255);
                  int recoveredValue89 = (recoveredValue69 * 8);
                  int recoveredValue90 = (24 - recoveredValue89);
                  int recoveredValue91 = (recoveredValue88 << recoveredValue90);
                  int recoveredValue92 = recoveredValue69 + (1);
                  long recoveredValue93 = (long)(recoveredValue91);
                  long recoveredValue94 = (recoveredValue87 | recoveredValue93);
                  ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = recoveredValue94;
                  int recoveredValue95 = recoveredValue70 + (1);
                  int recoveredValue96 = (int)(recoveredValue92);
                  int recoveredValue97 = (int)(recoveredValue95);
                  int recoveredValue98 = (int)(recoveredValue95);
                  recoveredValue69 = recoveredValue96;
                  recoveredValue70 = recoveredValue97;
                  recoveredValue71 = recoveredValue98;
                  continue looprecoveredValue72;
               } else {
                  long recoveredValue99 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_;
                  int recoveredValue100 = (recoveredValue83 & 255);
                  long recoveredValue101 = (long)(recoveredValue100);
                  long recoveredValue102 = (recoveredValue99 | recoveredValue101);
                  ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = recoveredValue102;
                  long recoveredValue103 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_;
                  long recoveredValue104 = (recoveredValue103 & 4294967295L);
                  int recoveredValue105 = (recoveredValue104 > 0L ? 1 : recoveredValue104 == 0L ? 0 : -1);
                  if (recoveredValue105 != 0) {
                     this.spr_u215C__u250B_((java.lang.StringBuilder)(recoveredValue9));
                     ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = 0L;
                     int recoveredValue106 = 0;
                     int recoveredValue107 = recoveredValue70 + (1);
                     int recoveredValue108 = (int)(recoveredValue106);
                     int recoveredValue109 = (int)(recoveredValue107);
                     int recoveredValue110 = (int)(recoveredValue107);
                     recoveredValue69 = recoveredValue108;
                     recoveredValue70 = recoveredValue109;
                     recoveredValue71 = recoveredValue110;
                     continue looprecoveredValue72;
                  } else {
                     this.spr_u2503__u250C_((java.lang.StringBuilder)(recoveredValue9), (char)((char)(122)));
                     ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = 0L;
                     int recoveredValue111 = 0;
                     int recoveredValue112 = recoveredValue70 + (1);
                     int recoveredValue113 = (int)(recoveredValue111);
                     int recoveredValue114 = (int)(recoveredValue112);
                     int recoveredValue115 = (int)(recoveredValue112);
                     recoveredValue69 = recoveredValue113;
                     recoveredValue70 = recoveredValue114;
                     recoveredValue71 = recoveredValue115;
                     continue looprecoveredValue72;
                  }
               }
            }
         }
      }
   }

   private void spr_u2503__u250C_(java.lang.StringBuilder arg0, char arg1) {
      java.lang.StringBuilder recoveredValue0 = ((java.lang.StringBuilder)(arg0)).append((char)(arg1));
      int recoveredValue1 = ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_;
      int recoveredValue2 = (recoveredValue1 + 1);
      ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_;
      if (recoveredValue3 < 75) {
         return;
      } else {
         java.lang.String recoveredValue4 = "\r\n";
         ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_ = 0;
         java.lang.StringBuilder recoveredValue5 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue4));
         return;
      }
   }

   private void spr_u2584__u250B_(java.lang.StringBuilder arg0, java.lang.String arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_;
      int recoveredValue1 = ((java.lang.String)(arg1)).length();
      int recoveredValue2 = (recoveredValue0 + recoveredValue1);
      if (recoveredValue2 <= 75) {
         int recoveredValue3 = ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_;
         int recoveredValue4 = ((java.lang.String)(arg1)).length();
         int recoveredValue5 = (recoveredValue3 + recoveredValue4);
         ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_ = recoveredValue5;
         java.lang.StringBuilder recoveredValue6 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg0), (java.lang.String)(arg1));
         return;
      } else {
         ((com.spire.presentation.packages.sprknn)(this)).spr_u201D_ = 0;
         java.lang.String recoveredValue7 = "\r\n";
         java.lang.StringBuilder recoveredValue8 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg0), (java.lang.String)(recoveredValue7));
         java.lang.StringBuilder recoveredValue9 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(arg0), (java.lang.String)(arg1));
         return;
      }
   }

   private void spr_u215C__u250B_(java.lang.StringBuilder arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2019_;
      int recoveredValue1 = recoveredValue0.length;
      this.spr_u2594__u250B_((int)(recoveredValue1), (java.lang.StringBuilder)(arg0));
      return;
   }

   private void spr_u2594__u250B_(int arg0, java.lang.StringBuilder arg1) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2019_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(recoveredValue2);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 < 0) {
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= arg0) {
                  return;
               } else {
                  byte[] recoveredValue11 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2019_;
                  byte recoveredValue12 = recoveredValue11[recoveredValue8];
                  int recoveredValue13 = recoveredValue8 + (1);
                  int recoveredValue14 = (recoveredValue12 & 255);
                  char recoveredValue15 = (char)(recoveredValue14);
                  this.spr_u2503__u250C_((java.lang.StringBuilder)(arg1), (char)(recoveredValue15));
                  int recoveredValue16 = (int)(recoveredValue13);
                  int recoveredValue17 = (int)(recoveredValue13);
                  recoveredValue8 = recoveredValue16;
                  recoveredValue9 = recoveredValue17;
                  continue looprecoveredValue10;
               }
            }
         } else {
            byte[] recoveredValue18 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2019_;
            long recoveredValue19 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_;
            long recoveredValue20 = (recoveredValue19 & 4294967295L);
            long recoveredValue21 = (recoveredValue20 % 85L);
            long recoveredValue22 = (recoveredValue21 + 33L);
            int recoveredValue23 = (int)(recoveredValue22);
            byte recoveredValue24 = (byte)(recoveredValue23);
            recoveredValue18[recoveredValue4] = recoveredValue24;
            long recoveredValue25 = ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_;
            long recoveredValue26 = (recoveredValue25 & 4294967295L);
            int recoveredValue27 = recoveredValue4 + (-1);
            long recoveredValue28 = (recoveredValue26 / 85L);
            ((com.spire.presentation.packages.sprknn)(this)).spr_u2020_ = recoveredValue28;
            int recoveredValue29 = (int)(recoveredValue27);
            int recoveredValue30 = (int)(recoveredValue27);
            recoveredValue4 = recoveredValue29;
            recoveredValue5 = recoveredValue30;
            continue looprecoveredValue6;
         }
      }
   }
}
