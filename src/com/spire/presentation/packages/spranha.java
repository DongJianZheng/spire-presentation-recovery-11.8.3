package com.spire.presentation.packages;

import java.math.BigInteger;

public class spranha {
   private int spr_u2026_;
   private int spr_u203C_;
   private String spr_u201D_;
   private int spr_u2031_ = 0;

   public boolean spr_u250E__u21C6__uFEFF__u2014_/* $VF was: spr┎⇆﻿— */(boolean i, sprfoha[] asprfoha) {
      int k = 0;
      sprfoha.spr_u201D_.spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(asprfoha[0]);
      this.spr_u258C__u21C7__uFEFF__u2014_/* $VF was: spr▌⇇﻿— */();
      boolean flag = this.spr_u250B__u21C7__uFEFF__u2014_/* $VF was: spr┋⇇﻿— */();
      int j = this.spr_u2527__u21C7__uFEFF__u2014_/* $VF was: spr┧⇇﻿— */(false);
      spranha spranha;
      if (this.spr_u2156__u21C7__uFEFF__u2014_/* $VF was: spr⅖⇇﻿— */()) {
         spranha = this;
         k = this.spr_u2527__u21C7__uFEFF__u2014_/* $VF was: spr┧⇇﻿— */(true);
      } else {
         if (!this.spr_u2592__u21C7__uFEFF__u2014_/* $VF was: spr▒⇇﻿— */()) {
            k = j;
            j = 0;
         }

         spranha = this;
      }

      spranha.spr_u2501__u21C6__uFEFF__u2014_/* $VF was: spr━⇆﻿— */(false);
      int k1 = this.spr_u2031_;
      int l = this.spr_u2527__u21C7__uFEFF__u2014_/* $VF was: spr┧⇇﻿— */(true);
      int i1 = 0;
      if (k1 < this.spr_u2031_) {
         this.spr_u2501__u21C6__uFEFF__u2014_/* $VF was: spr━⇆﻿— */(true);
         i1 = this.spr_u2527__u21C7__uFEFF__u2014_/* $VF was: spr┧⇇﻿— */(true);
      }

      long j1;
      if (this.spr_u2156__u21C7__uFEFF__u2014_/* $VF was: spr⅖⇇﻿— */()) {
         spranha = this;
         j1 = this.spr_u2159__u21C7__uFEFF__u2014_/* $VF was: spr⅙⇇﻿— */();
      } else {
         j1 = 0L;
         spranha = this;
      }

      spranha.spr_u258C__u21C7__uFEFF__u2014_/* $VF was: spr▌⇇﻿— */();
      if (!this.spr_u2592__u21C7__uFEFF__u2014_/* $VF was: spr▒⇇﻿— */()) {
         this.spr_u2514__u21C6__uFEFF__u2014_/* $VF was: spr└⇆﻿— */(1);
      }

      if (!this.spr_u2154__u21C7__uFEFF__u2014_/* $VF was: spr⅔⇇﻿— */(k, l, i1, (boolean)i)) {
         return false;
      } else {
         long l1 = 0L;
         long[] along1 = new long[1];
         boolean flag2 = true;
         along1[0] = l1;
         long[] along = along1;
         boolean flag1 = !sprfoha.spr_u2514__u21C7__uFEFF__u2014_/* $VF was: spr└⇇﻿— */(j, k, l, i1, 0, false, along);
         l1 = along[0];
         if (flag1) {
            return false;
         } else {
            BigInteger biginteger = BigInteger.valueOf(j1);
            BigInteger biginteger1 = BigInteger.valueOf(l1);
            if ((flag ? (biginteger1 = biginteger1.negate().subtract(biginteger)) : (biginteger1 = biginteger1.add(biginteger)))
                     .compareTo(BigInteger.valueOf(Long.MAX_VALUE))
                  <= 0
               && biginteger1.compareTo(BigInteger.valueOf(Long.MIN_VALUE)) >= 0) {
               l1 = biginteger1.longValue();
               boolean flag3 = false;
               asprfoha[0] = new sprfoha(l1);
               return true;
            } else if (i) {
               return false;
            } else {
               throw new sprskia();
            }
         }
      }
   }

   public spranha(String s) {
      this.spr_u201D_ = s;
      this.spr_u2026_ = this.spr_u201D_.length();
   }

   public boolean spr_u2592__u21C7__uFEFF__u2014_/* $VF was: spr▒⇇﻿— */() {
      return this.spr_u2031_ >= this.spr_u2026_;
   }

   private int spr_u2527__u21C7__uFEFF__u2014_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         long recoveredValue0 = 0L;
         int recoveredValue1 = 0;
         long recoveredValue2 = (long)(recoveredValue0);
         int recoveredValue3 = (int)(recoveredValue1);
         com.spire.presentation.packages.spranha recoveredValue4 = (com.spire.presentation.packages.spranha)(this);
         looprecoveredValue5: while (true) {
            boolean recoveredValue6 = ((com.spire.presentation.packages.spranha)(recoveredValue4)).spr_u2592__u21C7__uFEFF__u2014_();
            if ((recoveredValue6 ? 1 : 0) != 0) {
               if ((arg0 ? 1 : 0) != 0) {
                  int recoveredValue7 = (int)(recoveredValue2);
                  return (int)(recoveredValue7);
               } else {
                  if (recoveredValue3 != 0) {
                     int recoveredValue8 = (int)(recoveredValue2);
                     return (int)(recoveredValue8);
                  } else {
                     this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
                     int recoveredValue9 = (int)(recoveredValue2);
                     return (int)(recoveredValue9);
                  }
               }
            } else {
               java.lang.String recoveredValue10 = ((com.spire.presentation.packages.spranha)(this)).spr_u201D_;
               int recoveredValue11 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
               boolean recoveredValue12 = com.spire.presentation.packages.sprmbka.spr_u2154__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue10), (int)(recoveredValue11));
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  if ((arg0 ? 1 : 0) != 0) {
                     int recoveredValue13 = (int)(recoveredValue2);
                     return (int)(recoveredValue13);
                  } else {
                     if (recoveredValue3 != 0) {
                        int recoveredValue14 = (int)(recoveredValue2);
                        return (int)(recoveredValue14);
                     } else {
                        this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
                        int recoveredValue15 = (int)(recoveredValue2);
                        return (int)(recoveredValue15);
                     }
                  }
               } else {
                  long recoveredValue16 = (recoveredValue2 * 10L);
                  java.lang.String recoveredValue17 = ((com.spire.presentation.packages.spranha)(this)).spr_u201D_;
                  int recoveredValue18 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
                  char recoveredValue19 = ((java.lang.String)(recoveredValue17)).charAt((int)(recoveredValue18));
                  long recoveredValue20 = (long)(recoveredValue19);
                  long recoveredValue21 = (recoveredValue16 + recoveredValue20);
                  long recoveredValue22 = (recoveredValue21 - 48L);
                  long recoveredValue23 = recoveredValue22;
                  int recoveredValue24 = (recoveredValue22 > 2147483647L ? 1 : recoveredValue22 == 2147483647L ? 0 : -1);
                  if (recoveredValue24 <= 0) {
                     int recoveredValue25 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
                     int recoveredValue26 = recoveredValue3 + (1);
                     int recoveredValue27 = (recoveredValue25 + 1);
                     ((com.spire.presentation.packages.spranha)(this)).spr_u2031_ = recoveredValue27;
                     long recoveredValue28 = (long)(recoveredValue23);
                     int recoveredValue29 = (int)(recoveredValue26);
                     com.spire.presentation.packages.spranha recoveredValue30 = (com.spire.presentation.packages.spranha)(this);
                     recoveredValue2 = recoveredValue28;
                     recoveredValue3 = recoveredValue29;
                     recoveredValue4 = recoveredValue30;
                     continue looprecoveredValue5;
                  } else {
                     this.spr_u2514__u21C6__uFEFF__u2014_((int)(2));
                     if ((arg0 ? 1 : 0) != 0) {
                        int recoveredValue31 = (int)(recoveredValue23);
                        return (int)(recoveredValue31);
                     } else {
                        if (recoveredValue3 != 0) {
                           int recoveredValue32 = (int)(recoveredValue23);
                           return (int)(recoveredValue32);
                        } else {
                           this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
                           int recoveredValue33 = (int)(recoveredValue23);
                           return (int)(recoveredValue33);
                        }
                     }
                  }
               }
            }
         }
      } else {
         boolean recoveredValue34 = ((com.spire.presentation.packages.spranha)(this)).spr_u2592__u21C7__uFEFF__u2014_();
         if ((recoveredValue34 ? 1 : 0) == 0) {
            long recoveredValue35 = 0L;
            int recoveredValue36 = 0;
            long recoveredValue37 = (long)(recoveredValue35);
            int recoveredValue38 = (int)(recoveredValue36);
            com.spire.presentation.packages.spranha recoveredValue39 = (com.spire.presentation.packages.spranha)(this);
            looprecoveredValue40: while (true) {
               boolean recoveredValue41 = ((com.spire.presentation.packages.spranha)(recoveredValue39)).spr_u2592__u21C7__uFEFF__u2014_();
               if ((recoveredValue41 ? 1 : 0) != 0) {
                  if ((arg0 ? 1 : 0) != 0) {
                     int recoveredValue42 = (int)(recoveredValue37);
                     return (int)(recoveredValue42);
                  } else {
                     if (recoveredValue38 != 0) {
                        int recoveredValue43 = (int)(recoveredValue37);
                        return (int)(recoveredValue43);
                     } else {
                        this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
                        int recoveredValue44 = (int)(recoveredValue37);
                        return (int)(recoveredValue44);
                     }
                  }
               } else {
                  java.lang.String recoveredValue45 = ((com.spire.presentation.packages.spranha)(this)).spr_u201D_;
                  int recoveredValue46 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
                  boolean recoveredValue47 = com.spire.presentation.packages.sprmbka.spr_u2154__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue45), (int)(recoveredValue46));
                  if ((recoveredValue47 ? 1 : 0) == 0) {
                     if ((arg0 ? 1 : 0) != 0) {
                        int recoveredValue48 = (int)(recoveredValue37);
                        return (int)(recoveredValue48);
                     } else {
                        if (recoveredValue38 != 0) {
                           int recoveredValue49 = (int)(recoveredValue37);
                           return (int)(recoveredValue49);
                        } else {
                           this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
                           int recoveredValue50 = (int)(recoveredValue37);
                           return (int)(recoveredValue50);
                        }
                     }
                  } else {
                     long recoveredValue51 = (recoveredValue37 * 10L);
                     java.lang.String recoveredValue52 = ((com.spire.presentation.packages.spranha)(this)).spr_u201D_;
                     int recoveredValue53 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
                     char recoveredValue54 = ((java.lang.String)(recoveredValue52)).charAt((int)(recoveredValue53));
                     long recoveredValue55 = (long)(recoveredValue54);
                     long recoveredValue56 = (recoveredValue51 + recoveredValue55);
                     long recoveredValue57 = (recoveredValue56 - 48L);
                     long recoveredValue58 = recoveredValue57;
                     int recoveredValue59 = (recoveredValue57 > 2147483647L ? 1 : recoveredValue57 == 2147483647L ? 0 : -1);
                     if (recoveredValue59 <= 0) {
                        int recoveredValue60 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
                        int recoveredValue61 = recoveredValue38 + (1);
                        int recoveredValue62 = (recoveredValue60 + 1);
                        ((com.spire.presentation.packages.spranha)(this)).spr_u2031_ = recoveredValue62;
                        long recoveredValue63 = (long)(recoveredValue58);
                        int recoveredValue64 = (int)(recoveredValue61);
                        com.spire.presentation.packages.spranha recoveredValue65 = (com.spire.presentation.packages.spranha)(this);
                        recoveredValue37 = recoveredValue63;
                        recoveredValue38 = recoveredValue64;
                        recoveredValue39 = recoveredValue65;
                        continue looprecoveredValue40;
                     } else {
                        this.spr_u2514__u21C6__uFEFF__u2014_((int)(2));
                        if ((arg0 ? 1 : 0) != 0) {
                           int recoveredValue66 = (int)(recoveredValue58);
                           return (int)(recoveredValue66);
                        } else {
                           if (recoveredValue38 != 0) {
                              int recoveredValue67 = (int)(recoveredValue58);
                              return (int)(recoveredValue67);
                           } else {
                              this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
                              int recoveredValue68 = (int)(recoveredValue58);
                              return (int)(recoveredValue68);
                           }
                        }
                     }
                  }
               }
            }
         } else {
            return (int)(0);
         }
      }
   }

   private void spr_u2514__u21C6__uFEFF__u2014_(int arg0) {
      if (this.spr_u203C_ == 0) {
         this.spr_u203C_ = arg0;
      }
   }

   private boolean spr_u2156__u21C7__uFEFF__u2014_() {
      if (this.spr_u2592__u21C7__uFEFF__u2014_()) {
         return false;
      } else if (this.spr_u201D_.charAt(this.spr_u2031_) == '.') {
         ++this.spr_u2031_;
         return true;
      } else {
         return false;
      }
   }

   private void spr_u2501__u21C6__uFEFF__u2014_(boolean arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spranha)(this)).spr_u2592__u21C7__uFEFF__u2014_();
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return;
      } else {
         java.lang.String recoveredValue1 = this.spr_u201D_;
         int recoveredValue2 = this.spr_u2031_;
         char recoveredValue3 = ((java.lang.String)(recoveredValue1)).charAt((int)(recoveredValue2));
         if (recoveredValue3 != 58) {
            if ((arg0 ? 1 : 0) != 0) {
               return;
            } else {
               this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
               return;
            }
         } else {
            int recoveredValue4 = this.spr_u2031_;
            int recoveredValue5 = (recoveredValue4 + 1);
            this.spr_u2031_ = recoveredValue5;
            return;
         }
      }
   }

   private boolean spr_u250B__u21C7__uFEFF__u2014_() {
      int recoveredValue0 = 0;
      boolean recoveredValue1 = ((com.spire.presentation.packages.spranha)(this)).spr_u2592__u21C7__uFEFF__u2014_();
      if ((recoveredValue1 ? 1 : 0) != 0) {
         return ((recoveredValue0 & 1) != 0);
      } else {
         java.lang.String recoveredValue2 = this.spr_u201D_;
         int recoveredValue3 = this.spr_u2031_;
         char recoveredValue4 = ((java.lang.String)(recoveredValue2)).charAt((int)(recoveredValue3));
         if (recoveredValue4 != 45) {
            return ((recoveredValue0 & 1) != 0);
         } else {
            int recoveredValue5 = 1;
            int recoveredValue6 = this.spr_u2031_;
            int recoveredValue7 = (recoveredValue6 + 1);
            this.spr_u2031_ = recoveredValue7;
            return ((recoveredValue5 & 1) != 0);
         }
      }
   }

   private boolean spr_u2154__u21C7__uFEFF__u2014_(int arg0, int arg1, int arg2, boolean arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.spranha)(this)).spr_u203C_;
      if (recoveredValue0 == 2) {
         if (!((arg3 ? 1 : 0) == 0)) {
            return ((0 & 1) != 0);
         }
         com.spire.presentation.packages.sprskia recoveredValue4 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprzgn.spr_u2156__u201C_((java.lang.String)(("paOnUf]/MfTj\u0019kX{X!"))))));
         throw recoveredValue4;
      } else {
         if (arg0 > 23) {
            if (!((arg3 ? 1 : 0) == 0)) {
               return ((0 & 1) != 0);
            }
            com.spire.presentation.packages.sprskia recoveredValue8 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprzgn.spr_u2156__u201C_((java.lang.String)(("paOnUf]/MfTj\u0019kX{X!"))))));
            throw recoveredValue8;
         } else {
            if (arg1 > 59) {
               if (!((arg3 ? 1 : 0) == 0)) {
                  return ((0 & 1) != 0);
               }
               com.spire.presentation.packages.sprskia recoveredValue12 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprzgn.spr_u2156__u201C_((java.lang.String)(("paOnUf]/MfTj\u0019kX{X!"))))));
               throw recoveredValue12;
            } else {
               if (!(arg2 <= 59)) {
                  if (!((arg3 ? 1 : 0) == 0)) {
                     return ((0 & 1) != 0);
                  }
                  com.spire.presentation.packages.sprskia recoveredValue16 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprzgn.spr_u2156__u201C_((java.lang.String)(("paOnUf]/MfTj\u0019kX{X!"))))));
                  throw recoveredValue16;
               }
               int recoveredValue17 = ((com.spire.presentation.packages.spranha)(this)).spr_u203C_;
               if (!(recoveredValue17 != 1)) {
                  if (!((arg3 ? 1 : 0) == 0)) {
                     return ((0 & 1) != 0);
                  }
                  com.spire.presentation.packages.sprrpha recoveredValue21 = new com.spire.presentation.packages.sprrpha((java.lang.String)((com.spire.presentation.packages.sprsap.spr_u2156__u201C_((java.lang.String)(("`R_]EUM\u001cOS[QHH\tZFN\th@QLoY]G\u0012y][OL\u0012"))))));
                  throw recoveredValue21;
               }
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private void spr_u258C__u21C7__uFEFF__u2014_() {
      com.spire.presentation.packages.spranha recoveredValue0 = (com.spire.presentation.packages.spranha)(this);
      looprecoveredValue1: while (true) {
         boolean recoveredValue2 = ((com.spire.presentation.packages.spranha)(recoveredValue0)).spr_u2592__u21C7__uFEFF__u2014_();
         if ((recoveredValue2 ? 1 : 0) != 0) {
            return;
         } else {
            java.lang.String recoveredValue3 = ((com.spire.presentation.packages.spranha)(this)).spr_u201D_;
            int recoveredValue4 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
            boolean recoveredValue5 = com.spire.presentation.packages.sprmbka.spr_u251F__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue3), (int)(recoveredValue4));
            if ((recoveredValue5 ? 1 : 0) == 0) {
               return;
            } else {
               int recoveredValue6 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
               int recoveredValue7 = (recoveredValue6 + 1);
               ((com.spire.presentation.packages.spranha)(this)).spr_u2031_ = recoveredValue7;
               com.spire.presentation.packages.spranha recoveredValue8 = (com.spire.presentation.packages.spranha)(this);
               recoveredValue0 = recoveredValue8;
               continue looprecoveredValue1;
            }
         }
      }
   }

   private long spr_u2159__u21C7__uFEFF__u2014_() {
      long recoveredValue0 = 1000000L;
      long recoveredValue1 = 0L;
      int recoveredValue2 = 0;
      long recoveredValue3 = (long)(recoveredValue0);
      long recoveredValue4 = (long)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      long recoveredValue6 = (long)(recoveredValue0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = (recoveredValue6 > 0L ? 1 : recoveredValue6 == 0L ? 0 : -1);
         if (recoveredValue8 <= 0) {
            if (recoveredValue5 != 0) {
               return (long)(recoveredValue4);
            } else {
               this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
               return (long)(recoveredValue4);
            }
         } else {
            boolean recoveredValue9 = ((com.spire.presentation.packages.spranha)(this)).spr_u2592__u21C7__uFEFF__u2014_();
            if ((recoveredValue9 ? 1 : 0) != 0) {
               if (recoveredValue5 != 0) {
                  return (long)(recoveredValue4);
               } else {
                  this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
                  return (long)(recoveredValue4);
               }
            } else {
               java.lang.String recoveredValue10 = ((com.spire.presentation.packages.spranha)(this)).spr_u201D_;
               int recoveredValue11 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
               boolean recoveredValue12 = com.spire.presentation.packages.sprmbka.spr_u2154__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue10), (int)(recoveredValue11));
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  if (recoveredValue5 != 0) {
                     return (long)(recoveredValue4);
                  } else {
                     this.spr_u2514__u21C6__uFEFF__u2014_((int)(1));
                     return (long)(recoveredValue4);
                  }
               } else {
                  java.lang.String recoveredValue13 = ((com.spire.presentation.packages.spranha)(this)).spr_u201D_;
                  int recoveredValue14 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
                  char recoveredValue15 = ((java.lang.String)(recoveredValue13)).charAt((int)(recoveredValue14));
                  int recoveredValue16 = (recoveredValue15 - 48);
                  long recoveredValue17 = (long)(recoveredValue16);
                  long recoveredValue18 = (recoveredValue17 * recoveredValue3);
                  long recoveredValue19 = (recoveredValue4 + recoveredValue18);
                  long recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = ((com.spire.presentation.packages.spranha)(this)).spr_u2031_;
                  int recoveredValue22 = (recoveredValue21 + 1);
                  ((com.spire.presentation.packages.spranha)(this)).spr_u2031_ = recoveredValue22;
                  long recoveredValue23 = (recoveredValue3 / 10L);
                  long recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = 1;
                  long recoveredValue26 = (long)(recoveredValue24);
                  long recoveredValue27 = (long)(recoveredValue20);
                  int recoveredValue28 = (int)(recoveredValue25);
                  long recoveredValue29 = (long)(recoveredValue24);
                  recoveredValue3 = recoveredValue26;
                  recoveredValue4 = recoveredValue27;
                  recoveredValue5 = recoveredValue28;
                  recoveredValue6 = recoveredValue29;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }
}
