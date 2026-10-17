package com.spire.presentation.packages;

public class sprkqia {
   private boolean spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private sprwvn spr_u2018_;
   public sprykia spr_u2020_;
   private int spr_u2026_;
   private sprghha spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u215F__u00A9_(byte[] arg0, int arg1, int arg2) {
      if (arg1 >= arg2) {
         return;
      } else {
         int[] recoveredValue0 = new int[1];
         recoveredValue0[0] = arg1;
         int[] recoveredValue1 = recoveredValue0;
         this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(recoveredValue1), (int)(arg2));
         int recoveredValue2 = recoveredValue0[0];
         int recoveredValue3 = recoveredValue2;
         return;
      }
   }

   public int spr_u2586__u00AC_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = this.spr_u2581__u2326__uFEFF__u2014_((byte[])(arg0), (int)(arg1), (int)(arg2));
      return (int)(recoveredValue0);
   }

   public static String spr_u2109__u2326__uFEFF__u2014_/* $VF was: spr℉⌦﻿— */(String s) {
      int i;
      return (i = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ';')) == -1 ? s : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i);
   }

   public int spr_u2339__u2326__uFEFF__u2014_/* $VF was: spr⌹⌦﻿— */() {
      return this.spr_u2019_ - this.spr_u2026_;
   }

   public boolean spr_u233A__u2326__uFEFF__u2014_/* $VF was: spr⌺⌦﻿— */() {
      return this.spr_u2026_ != this.spr_u2019_ || this.spr_u2019_ != 0 || this.spr_u201D_ != 0;
   }

   public void spr_u2543__u215C_/* $VF was: spr╃⅜ */() {
      this.spr_u2019_ = -1;
      this.spr_u2026_ = 0;
      this.spr_u201C_ = 0;
      this.spr_u2018_.clear();
   }

   public boolean spr_u2585__u224C__uFEFF__u2014_/* $VF was: spr▅≌﻿— */() {
      int i = this.spr_u2018_.size();

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         sprauia sprauia;
         if ((sprauia = (sprauia)this.spr_u2018_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j)) != null
            && sprauia.spr_u2031_ != null
            && sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprauia.spr_u2031_).spr_u2031__u2013_/* $VF was: spr‱– */() > 0
            && sprauia.spr_u201D_ < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprauia.spr_u2031_).spr_u2031__u2013_/* $VF was: spr‱– */()) {
            if (this.spr_u201D_ != 1) {
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public int spr_u2532__u2326__uFEFF__u2014_/* $VF was: spr┲⌦﻿— */() {
      return this.spr_u201C_;
   }

   public static void spr_u2594__u2326__uFEFF__u2014_/* $VF was: spr▔⌦﻿— */(String s) {
      throw new sproeia(s, null, 11, null);
   }

   public sprkqia(byte[] abyte, int i, int j, sprykia sprykia) {
      this(sprykia);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
   }

   public void spr_u2536__u2326__uFEFF__u2014_/* $VF was: spr┶⌦﻿— */(byte[] abyte, int i, int j, int[] aint) {
      if (i + aint[0] > 0) {
         this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, i + aint[0]);
      }

      aint[0] = this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
   }

   public sprkqia(sprykia sprykia) {
      this.spr_u2020_ = sprykia;
      this.spr_u203C_ = new sprghha();
      this.spr_u2018_ = new sprwvn();
      this.spr_u2019_ = -1;
      this.spr_u201C_ = 0;
   }

   private int spr_u2581__u2326__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2018_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(recoveredValue0)).size();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue2) {
            return (int)(recoveredValue5);
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2018_;
            java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(recoveredValue9)).spr_u232C__u00A9_((int)(recoveredValue6));
            com.spire.presentation.packages.sprauia recoveredValue11 = (com.spire.presentation.packages.sprauia)(recoveredValue10);
            com.spire.presentation.packages.sprauia recoveredValue12 = recoveredValue11;
            if (recoveredValue11 != null) {
               int recoveredValue13 = ((com.spire.presentation.packages.sprauia)(recoveredValue12)).spr_u201D_;
               byte[] recoveredValue14 = ((com.spire.presentation.packages.sprauia)(recoveredValue12)).spr_u2031_;
               com.spire.presentation.packages.sprvvja recoveredValue15 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue14));
               int recoveredValue16 = ((com.spire.presentation.packages.sprvvja)(recoveredValue15)).spr_u2031__u2013_();
               if (recoveredValue13 != recoveredValue16) {
                  int recoveredValue17 = (arg1 + recoveredValue5);
                  int recoveredValue18 = (arg2 - recoveredValue5);
                  int recoveredValue19 = ((com.spire.presentation.packages.sprauia)(recoveredValue12)).spr_u2586__u00AC_((byte[])(arg0), (int)(recoveredValue17), (int)(recoveredValue18));
                  int recoveredValue20 = (recoveredValue5 + recoveredValue19);
                  int recoveredValue21 = recoveredValue20;
                  if (recoveredValue20 != arg2) {
                     int recoveredValue22 = recoveredValue6 + (1);
                     int recoveredValue23 = (int)(recoveredValue21);
                     int recoveredValue24 = (int)(recoveredValue22);
                     int recoveredValue25 = (int)(recoveredValue22);
                     recoveredValue5 = recoveredValue23;
                     recoveredValue6 = recoveredValue24;
                     recoveredValue7 = recoveredValue25;
                     continue looprecoveredValue8;
                  } else {
                     return (int)(recoveredValue21);
                  }
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2018_;
                  ((com.spire.presentation.packages.sprwvn)(recoveredValue26)).spr_u2500__u00AC_((int)(recoveredValue6), (java.lang.Object)(null));
                  int recoveredValue27 = recoveredValue6 + (1);
                  int recoveredValue28 = (int)(recoveredValue5);
                  int recoveredValue29 = (int)(recoveredValue27);
                  int recoveredValue30 = (int)(recoveredValue27);
                  recoveredValue5 = recoveredValue28;
                  recoveredValue6 = recoveredValue29;
                  recoveredValue7 = recoveredValue30;
                  continue looprecoveredValue8;
               }
            } else {
               int recoveredValue31 = recoveredValue6 + (1);
               int recoveredValue32 = (int)(recoveredValue5);
               int recoveredValue33 = (int)(recoveredValue31);
               int recoveredValue34 = (int)(recoveredValue31);
               recoveredValue5 = recoveredValue32;
               recoveredValue6 = recoveredValue33;
               recoveredValue7 = recoveredValue34;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private void spr_u224B__u232B__uFEFF__u2014_(byte[] arg0, int[] arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
      if (recoveredValue0 != 0) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
         if (recoveredValue1 != 1) {
            int recoveredValue2 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
            if (recoveredValue2 != 2) {
               int recoveredValue3 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
               if (recoveredValue3 != 3) {
                  int recoveredValue4 = arg1[0];
                  if (recoveredValue4 >= arg2) {
                     return;
                  } else {
                     this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                     return;
                  }
               } else {
                  int recoveredValue5 = arg1[0];
                  if (recoveredValue5 >= arg2) {
                     int recoveredValue6 = arg1[0];
                     if (recoveredValue6 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue7 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue7;
                     int recoveredValue8 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (!(recoveredValue8 != 3)) {
                        return;
                     }
                     com.spire.presentation.packages.sprghha recoveredValue9 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprghha)(recoveredValue9)).spr_u215B__u2505_((int)(0));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                     int recoveredValue10 = arg1[0];
                     if (recoveredValue10 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue11 = arg1[0];
               if (recoveredValue11 >= arg2) {
                  int recoveredValue12 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (recoveredValue12 != 3) {
                     int recoveredValue13 = arg1[0];
                     if (recoveredValue13 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue14 = arg1[0];
                     if (recoveredValue14 >= arg2) {
                        int recoveredValue15 = arg1[0];
                        if (recoveredValue15 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue16 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue16;
                        int recoveredValue17 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                        if (!(recoveredValue17 != 3)) {
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue18 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprghha)(recoveredValue18)).spr_u215B__u2505_((int)(0));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                        int recoveredValue19 = arg1[0];
                        if (recoveredValue19 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue20 = this.spr_u21AE__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                  ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue20;
                  int recoveredValue21 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (!(recoveredValue21 != 2)) {
                     return;
                  }
                  ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                  int recoveredValue22 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (recoveredValue22 != 3) {
                     int recoveredValue23 = arg1[0];
                     if (recoveredValue23 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue24 = arg1[0];
                     if (recoveredValue24 >= arg2) {
                        int recoveredValue25 = arg1[0];
                        if (recoveredValue25 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue26 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue26;
                        int recoveredValue27 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                        if (!(recoveredValue27 != 3)) {
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue28 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprghha)(recoveredValue28)).spr_u215B__u2505_((int)(0));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                        int recoveredValue29 = arg1[0];
                        if (recoveredValue29 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue30 = arg1[0];
            if (recoveredValue30 >= arg2) {
               int recoveredValue31 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
               if (recoveredValue31 != 2) {
                  int recoveredValue32 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (recoveredValue32 != 3) {
                     int recoveredValue33 = arg1[0];
                     if (recoveredValue33 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue34 = arg1[0];
                     if (recoveredValue34 >= arg2) {
                        int recoveredValue35 = arg1[0];
                        if (recoveredValue35 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue36 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue36;
                        int recoveredValue37 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                        if (!(recoveredValue37 != 3)) {
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue38 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprghha)(recoveredValue38)).spr_u215B__u2505_((int)(0));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                        int recoveredValue39 = arg1[0];
                        if (recoveredValue39 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue40 = arg1[0];
                  if (recoveredValue40 >= arg2) {
                     int recoveredValue41 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (recoveredValue41 != 3) {
                        int recoveredValue42 = arg1[0];
                        if (recoveredValue42 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue43 = arg1[0];
                        if (recoveredValue43 >= arg2) {
                           int recoveredValue44 = arg1[0];
                           if (recoveredValue44 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        } else {
                           int recoveredValue45 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue45;
                           int recoveredValue46 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                           if (!(recoveredValue46 != 3)) {
                              return;
                           }
                           com.spire.presentation.packages.sprghha recoveredValue47 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sprghha)(recoveredValue47)).spr_u215B__u2505_((int)(0));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                           int recoveredValue48 = arg1[0];
                           if (recoveredValue48 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        }
                     }
                  } else {
                     int recoveredValue49 = this.spr_u21AE__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue49;
                     int recoveredValue50 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (!(recoveredValue50 != 2)) {
                        return;
                     }
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                     int recoveredValue51 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (recoveredValue51 != 3) {
                        int recoveredValue52 = arg1[0];
                        if (recoveredValue52 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue53 = arg1[0];
                        if (recoveredValue53 >= arg2) {
                           int recoveredValue54 = arg1[0];
                           if (recoveredValue54 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        } else {
                           int recoveredValue55 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue55;
                           int recoveredValue56 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                           if (!(recoveredValue56 != 3)) {
                              return;
                           }
                           com.spire.presentation.packages.sprghha recoveredValue57 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sprghha)(recoveredValue57)).spr_u215B__u2505_((int)(0));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                           int recoveredValue58 = arg1[0];
                           if (recoveredValue58 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue59 = this.spr_u224C__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
               ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue59;
               int recoveredValue60 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
               if (!(recoveredValue60 != 1)) {
                  return;
               }
               int recoveredValue61 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
               if (recoveredValue61 != 2) {
                  int recoveredValue62 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (recoveredValue62 != 3) {
                     int recoveredValue63 = arg1[0];
                     if (recoveredValue63 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue64 = arg1[0];
                     if (recoveredValue64 >= arg2) {
                        int recoveredValue65 = arg1[0];
                        if (recoveredValue65 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue66 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue66;
                        int recoveredValue67 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                        if (!(recoveredValue67 != 3)) {
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue68 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprghha)(recoveredValue68)).spr_u215B__u2505_((int)(0));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                        int recoveredValue69 = arg1[0];
                        if (recoveredValue69 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue70 = arg1[0];
                  if (recoveredValue70 >= arg2) {
                     int recoveredValue71 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (recoveredValue71 != 3) {
                        int recoveredValue72 = arg1[0];
                        if (recoveredValue72 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue73 = arg1[0];
                        if (recoveredValue73 >= arg2) {
                           int recoveredValue74 = arg1[0];
                           if (recoveredValue74 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        } else {
                           int recoveredValue75 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue75;
                           int recoveredValue76 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                           if (!(recoveredValue76 != 3)) {
                              return;
                           }
                           com.spire.presentation.packages.sprghha recoveredValue77 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sprghha)(recoveredValue77)).spr_u215B__u2505_((int)(0));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                           int recoveredValue78 = arg1[0];
                           if (recoveredValue78 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        }
                     }
                  } else {
                     int recoveredValue79 = this.spr_u21AE__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue79;
                     int recoveredValue80 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (!(recoveredValue80 != 2)) {
                        return;
                     }
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                     int recoveredValue81 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (recoveredValue81 != 3) {
                        int recoveredValue82 = arg1[0];
                        if (recoveredValue82 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue83 = arg1[0];
                        if (recoveredValue83 >= arg2) {
                           int recoveredValue84 = arg1[0];
                           if (recoveredValue84 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        } else {
                           int recoveredValue85 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue85;
                           int recoveredValue86 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                           if (!(recoveredValue86 != 3)) {
                              return;
                           }
                           com.spire.presentation.packages.sprghha recoveredValue87 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sprghha)(recoveredValue87)).spr_u215B__u2505_((int)(0));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                           int recoveredValue88 = arg1[0];
                           if (recoveredValue88 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue89 = this.spr_u2328__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
         ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue89;
         int recoveredValue90 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
         if (!(recoveredValue90 != 0)) {
            return;
         }
         com.spire.presentation.packages.sprghha recoveredValue91 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprghha)(recoveredValue91)).spr_u215B__u2505_((int)(0));
         ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
         ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
         int recoveredValue92 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
         if (recoveredValue92 != 1) {
            int recoveredValue93 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
            if (recoveredValue93 != 2) {
               int recoveredValue94 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
               if (recoveredValue94 != 3) {
                  int recoveredValue95 = arg1[0];
                  if (recoveredValue95 >= arg2) {
                     return;
                  } else {
                     this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                     return;
                  }
               } else {
                  int recoveredValue96 = arg1[0];
                  if (recoveredValue96 >= arg2) {
                     int recoveredValue97 = arg1[0];
                     if (recoveredValue97 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue98 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue98;
                     int recoveredValue99 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (!(recoveredValue99 != 3)) {
                        return;
                     }
                     com.spire.presentation.packages.sprghha recoveredValue100 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u215B__u2505_((int)(0));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                     int recoveredValue101 = arg1[0];
                     if (recoveredValue101 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  }
               }
            } else {
               int recoveredValue102 = arg1[0];
               if (recoveredValue102 >= arg2) {
                  int recoveredValue103 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (recoveredValue103 != 3) {
                     int recoveredValue104 = arg1[0];
                     if (recoveredValue104 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue105 = arg1[0];
                     if (recoveredValue105 >= arg2) {
                        int recoveredValue106 = arg1[0];
                        if (recoveredValue106 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue107 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue107;
                        int recoveredValue108 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                        if (!(recoveredValue108 != 3)) {
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue109 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprghha)(recoveredValue109)).spr_u215B__u2505_((int)(0));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                        int recoveredValue110 = arg1[0];
                        if (recoveredValue110 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue111 = this.spr_u21AE__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                  ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue111;
                  int recoveredValue112 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (!(recoveredValue112 != 2)) {
                     return;
                  }
                  ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                  int recoveredValue113 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (recoveredValue113 != 3) {
                     int recoveredValue114 = arg1[0];
                     if (recoveredValue114 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue115 = arg1[0];
                     if (recoveredValue115 >= arg2) {
                        int recoveredValue116 = arg1[0];
                        if (recoveredValue116 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue117 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue117;
                        int recoveredValue118 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                        if (!(recoveredValue118 != 3)) {
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue119 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprghha)(recoveredValue119)).spr_u215B__u2505_((int)(0));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                        int recoveredValue120 = arg1[0];
                        if (recoveredValue120 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue121 = arg1[0];
            if (recoveredValue121 >= arg2) {
               int recoveredValue122 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
               if (recoveredValue122 != 2) {
                  int recoveredValue123 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (recoveredValue123 != 3) {
                     int recoveredValue124 = arg1[0];
                     if (recoveredValue124 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue125 = arg1[0];
                     if (recoveredValue125 >= arg2) {
                        int recoveredValue126 = arg1[0];
                        if (recoveredValue126 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue127 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue127;
                        int recoveredValue128 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                        if (!(recoveredValue128 != 3)) {
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue129 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprghha)(recoveredValue129)).spr_u215B__u2505_((int)(0));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                        int recoveredValue130 = arg1[0];
                        if (recoveredValue130 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue131 = arg1[0];
                  if (recoveredValue131 >= arg2) {
                     int recoveredValue132 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (recoveredValue132 != 3) {
                        int recoveredValue133 = arg1[0];
                        if (recoveredValue133 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue134 = arg1[0];
                        if (recoveredValue134 >= arg2) {
                           int recoveredValue135 = arg1[0];
                           if (recoveredValue135 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        } else {
                           int recoveredValue136 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue136;
                           int recoveredValue137 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                           if (!(recoveredValue137 != 3)) {
                              return;
                           }
                           com.spire.presentation.packages.sprghha recoveredValue138 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sprghha)(recoveredValue138)).spr_u215B__u2505_((int)(0));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                           int recoveredValue139 = arg1[0];
                           if (recoveredValue139 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        }
                     }
                  } else {
                     int recoveredValue140 = this.spr_u21AE__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue140;
                     int recoveredValue141 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (!(recoveredValue141 != 2)) {
                        return;
                     }
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                     int recoveredValue142 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (recoveredValue142 != 3) {
                        int recoveredValue143 = arg1[0];
                        if (recoveredValue143 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue144 = arg1[0];
                        if (recoveredValue144 >= arg2) {
                           int recoveredValue145 = arg1[0];
                           if (recoveredValue145 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        } else {
                           int recoveredValue146 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue146;
                           int recoveredValue147 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                           if (!(recoveredValue147 != 3)) {
                              return;
                           }
                           com.spire.presentation.packages.sprghha recoveredValue148 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sprghha)(recoveredValue148)).spr_u215B__u2505_((int)(0));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                           int recoveredValue149 = arg1[0];
                           if (recoveredValue149 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue150 = this.spr_u224C__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
               ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue150;
               int recoveredValue151 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
               if (!(recoveredValue151 != 1)) {
                  return;
               }
               int recoveredValue152 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
               if (recoveredValue152 != 2) {
                  int recoveredValue153 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                  if (recoveredValue153 != 3) {
                     int recoveredValue154 = arg1[0];
                     if (recoveredValue154 >= arg2) {
                        return;
                     } else {
                        this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        return;
                     }
                  } else {
                     int recoveredValue155 = arg1[0];
                     if (recoveredValue155 >= arg2) {
                        int recoveredValue156 = arg1[0];
                        if (recoveredValue156 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue157 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue157;
                        int recoveredValue158 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                        if (!(recoveredValue158 != 3)) {
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue159 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        ((com.spire.presentation.packages.sprghha)(recoveredValue159)).spr_u215B__u2505_((int)(0));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                        int recoveredValue160 = arg1[0];
                        if (recoveredValue160 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     }
                  }
               } else {
                  int recoveredValue161 = arg1[0];
                  if (recoveredValue161 >= arg2) {
                     int recoveredValue162 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (recoveredValue162 != 3) {
                        int recoveredValue163 = arg1[0];
                        if (recoveredValue163 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue164 = arg1[0];
                        if (recoveredValue164 >= arg2) {
                           int recoveredValue165 = arg1[0];
                           if (recoveredValue165 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        } else {
                           int recoveredValue166 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue166;
                           int recoveredValue167 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                           if (!(recoveredValue167 != 3)) {
                              return;
                           }
                           com.spire.presentation.packages.sprghha recoveredValue168 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sprghha)(recoveredValue168)).spr_u215B__u2505_((int)(0));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                           int recoveredValue169 = arg1[0];
                           if (recoveredValue169 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        }
                     }
                  } else {
                     int recoveredValue170 = this.spr_u21AE__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue170;
                     int recoveredValue171 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (!(recoveredValue171 != 2)) {
                        return;
                     }
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                     int recoveredValue172 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                     if (recoveredValue172 != 3) {
                        int recoveredValue173 = arg1[0];
                        if (recoveredValue173 >= arg2) {
                           return;
                        } else {
                           this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           return;
                        }
                     } else {
                        int recoveredValue174 = arg1[0];
                        if (recoveredValue174 >= arg2) {
                           int recoveredValue175 = arg1[0];
                           if (recoveredValue175 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        } else {
                           int recoveredValue176 = this.spr_u257A__u2326__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_ = recoveredValue176;
                           int recoveredValue177 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201D_;
                           if (!(recoveredValue177 != 3)) {
                              return;
                           }
                           com.spire.presentation.packages.sprghha recoveredValue178 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           ((com.spire.presentation.packages.sprghha)(recoveredValue178)).spr_u215B__u2505_((int)(0));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((0 & 1) != 0);
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((0 & 1) != 0);
                           int recoveredValue179 = arg1[0];
                           if (recoveredValue179 >= arg2) {
                              return;
                           } else {
                              this.spr_u224B__u232B__uFEFF__u2014_((byte[])(arg0), (int[])(arg1), (int)(arg2));
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int spr_u224C__u232B__uFEFF__u2014_(byte[] arg0, int[] arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
      if (!(recoveredValue0 != 0)) {
         return (int)(2);
      }
      int recoveredValue1 = arg1[0];
      int recoveredValue2 = (arg2 - recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_;
      int recoveredValue5 = (recoveredValue2 + recoveredValue4);
      int recoveredValue6 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
      if (recoveredValue5 <= recoveredValue6) {
         byte[] recoveredValue7 = new byte[recoveredValue3];
         byte[] recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprvvja recoveredValue9 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
         int recoveredValue10 = arg1[0];
         com.spire.presentation.packages.sprvvja recoveredValue11 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue8));
         com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue9), (int)(recoveredValue10), (com.spire.presentation.packages.sprvvja)(recoveredValue11), (int)(0), (int)(recoveredValue3));
         com.spire.presentation.packages.sprwvn recoveredValue12 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2018_;
         com.spire.presentation.packages.sprauia recoveredValue14 = new com.spire.presentation.packages.sprauia((byte[])(recoveredValue8));
         int recoveredValue15 = ((com.spire.presentation.packages.sprwvn)(recoveredValue12)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue14));
         int recoveredValue16 = arg1[0];
         int recoveredValue17 = (recoveredValue16 + recoveredValue3);
         arg1[0] = recoveredValue17;
         int recoveredValue18 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_;
         int recoveredValue19 = (recoveredValue18 + recoveredValue3);
         ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_ = recoveredValue19;
         int recoveredValue20 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201C_;
         int recoveredValue21 = (recoveredValue20 + recoveredValue3);
         ((com.spire.presentation.packages.sprkqia)(this)).spr_u201C_ = recoveredValue21;
         int recoveredValue22 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_;
         int recoveredValue23 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
         if (!(recoveredValue22 != recoveredValue23)) {
            return (int)(2);
         }
         return (int)(1);
      } else {
         int recoveredValue24 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
         int recoveredValue25 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_;
         int recoveredValue26 = (recoveredValue24 - recoveredValue25);
         int recoveredValue27 = recoveredValue26;
         byte[] recoveredValue28 = new byte[recoveredValue27];
         byte[] recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sprvvja recoveredValue30 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
         int recoveredValue31 = arg1[0];
         com.spire.presentation.packages.sprvvja recoveredValue32 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue29));
         com.spire.presentation.packages.sprkgka.spr_u2594__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue30), (int)(recoveredValue31), (com.spire.presentation.packages.sprvvja)(recoveredValue32), (int)(0), (int)(recoveredValue27));
         com.spire.presentation.packages.sprwvn recoveredValue33 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2018_;
         com.spire.presentation.packages.sprauia recoveredValue35 = new com.spire.presentation.packages.sprauia((byte[])(recoveredValue29));
         int recoveredValue36 = ((com.spire.presentation.packages.sprwvn)(recoveredValue33)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue35));
         int recoveredValue37 = arg1[0];
         int recoveredValue38 = (recoveredValue37 + recoveredValue27);
         arg1[0] = recoveredValue38;
         int recoveredValue39 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_;
         int recoveredValue40 = (recoveredValue39 + recoveredValue27);
         ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_ = recoveredValue40;
         int recoveredValue41 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u201C_;
         int recoveredValue42 = (recoveredValue41 + recoveredValue27);
         ((com.spire.presentation.packages.sprkqia)(this)).spr_u201C_ = recoveredValue42;
         int recoveredValue43 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_;
         int recoveredValue44 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
         if (!(recoveredValue43 != recoveredValue44)) {
            return (int)(2);
         }
         return (int)(1);
      }
   }

   private int spr_u21AE__u2326__uFEFF__u2014_(byte[] arg0, int[] arg1, int arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_;
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return (int)(0);
         } else {
            int recoveredValue2 = arg1[0];
            int recoveredValue3 = (recoveredValue2 + 1);
            arg1[0] = recoveredValue3;
            byte recoveredValue4 = arg0[recoveredValue2];
            java.lang.Byte recoveredValue5 = java.lang.Byte.valueOf((byte)(recoveredValue4));
            char recoveredValue6 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue5), (int)(6));
            if (recoveredValue6 == 10) {
               return (int)(0);
            } else {
               java.lang.String recoveredValue7 = "\u0017a\"|1m;w59\u000ew";
               java.lang.String recoveredValue8 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
               com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue8));
               return (int)(0);
            }
         }
      } else {
         int recoveredValue9 = arg1[0];
         int recoveredValue10 = (recoveredValue9 + 1);
         arg1[0] = recoveredValue10;
         byte recoveredValue11 = arg0[recoveredValue9];
         java.lang.Byte recoveredValue12 = java.lang.Byte.valueOf((byte)(recoveredValue11));
         char recoveredValue13 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue12), (int)(6));
         if (recoveredValue13 == 13) {
            ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((1 & 1) != 0);
            int recoveredValue14 = arg1[0];
            if (!(recoveredValue14 != arg2)) {
               return (int)(2);
            }
            boolean recoveredValue15 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_;
            if ((recoveredValue15 ? 1 : 0) == 0) {
               return (int)(0);
            } else {
               int recoveredValue16 = arg1[0];
               int recoveredValue17 = (recoveredValue16 + 1);
               arg1[0] = recoveredValue17;
               byte recoveredValue18 = arg0[recoveredValue16];
               java.lang.Byte recoveredValue19 = java.lang.Byte.valueOf((byte)(recoveredValue18));
               char recoveredValue20 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue19), (int)(6));
               if (recoveredValue20 == 10) {
                  return (int)(0);
               } else {
                  java.lang.String recoveredValue21 = "\u0017a\"|1m;w59\u000ew";
                  java.lang.String recoveredValue22 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
                  com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue22));
                  return (int)(0);
               }
            }
         } else {
            java.lang.String recoveredValue23 = "G$r9a(k2e|^.";
            java.lang.String recoveredValue24 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
            com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue24));
            ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((1 & 1) != 0);
            int recoveredValue25 = arg1[0];
            if (!(recoveredValue25 != arg2)) {
               return (int)(2);
            }
            boolean recoveredValue26 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_;
            if ((recoveredValue26 ? 1 : 0) == 0) {
               return (int)(0);
            } else {
               int recoveredValue27 = arg1[0];
               int recoveredValue28 = (recoveredValue27 + 1);
               arg1[0] = recoveredValue28;
               byte recoveredValue29 = arg0[recoveredValue27];
               java.lang.Byte recoveredValue30 = java.lang.Byte.valueOf((byte)(recoveredValue29));
               char recoveredValue31 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue30), (int)(6));
               if (recoveredValue31 == 10) {
                  return (int)(0);
               } else {
                  java.lang.String recoveredValue32 = "\u0017a\"|1m;w59\u000ew";
                  java.lang.String recoveredValue33 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
                  com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue33));
                  return (int)(0);
               }
            }
         }
      }
   }

   private int spr_u2328__u232B__uFEFF__u2014_(byte[] arg0, int[] arg1, int arg2) {
      ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_ = 0;
      ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_ = 0;
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      looprecoveredValue2: while (true) {
         int recoveredValue3 = (int)(recoveredValue1);
         int[] recoveredValue4 = (int[])(arg1);
         looprecoveredValue5: while (true) {
            int recoveredValue6 = recoveredValue4[0];
            if (recoveredValue6 >= arg2) {
               boolean recoveredValue7 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_;
               if ((recoveredValue7 ? 1 : 0) == 0) {
                  int recoveredValue8 = arg1[0];
                  joinrecoveredValue9: {
            if (recoveredValue8 >= arg2) {
                     
                     break joinrecoveredValue9;
                  } else {
                     java.lang.String recoveredValue11 = "\u001fp!j;w59\u000ew";
                     java.lang.String recoveredValue12 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
                     com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue12));
                     
                     break joinrecoveredValue9;
                  }
                  }
                  try {
                     com.spire.presentation.packages.sprghha recoveredValue14 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                     int recoveredValue15 = ((com.spire.presentation.packages.sprghha)(recoveredValue14)).spr_u2031__u2013_();
                     joinrecoveredValue16: {
               if (recoveredValue15 <= 0) {
                        
                        break joinrecoveredValue16;
                     } else {
                        com.spire.presentation.packages.sprghha recoveredValue18 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        java.lang.String recoveredValue19 = ((com.spire.presentation.packages.sprghha)(recoveredValue18)).toString();
                        java.lang.String recoveredValue20 = com.spire.presentation.packages.sprkqia.spr_u2109__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue19));
                        int recoveredValue21 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue20), (int)(515));
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_ = recoveredValue21;
                        
                        break joinrecoveredValue16;
                     }
                     }
                     return (int)(0);
                  } catch (java.lang.RuntimeException recoveredValue23) {
                     java.lang.String recoveredValue24 = "A=l2m(\",c.q9\"?j)l7\"/k&gr";
                     java.lang.String recoveredValue25 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue24));
                     com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue25));
                     return (int)(0);
                  }
               } else {
                  if (!(recoveredValue3 == 10)) {
                     int recoveredValue26 = arg1[0];
                     joinrecoveredValue27: {
               if (recoveredValue26 >= arg2) {
                        
                        break joinrecoveredValue27;
                     } else {
                        java.lang.String recoveredValue29 = "\u001fp!j;w59\u000ew";
                        java.lang.String recoveredValue30 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
                        com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue30));
                        
                        break joinrecoveredValue27;
                     }
                     }
                     try {
                        com.spire.presentation.packages.sprghha recoveredValue32 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        int recoveredValue33 = ((com.spire.presentation.packages.sprghha)(recoveredValue32)).spr_u2031__u2013_();
                        joinrecoveredValue34: {
                  if (recoveredValue33 <= 0) {
                           
                           break joinrecoveredValue34;
                        } else {
                           com.spire.presentation.packages.sprghha recoveredValue36 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           java.lang.String recoveredValue37 = ((com.spire.presentation.packages.sprghha)(recoveredValue36)).toString();
                           java.lang.String recoveredValue38 = com.spire.presentation.packages.sprkqia.spr_u2109__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue37));
                           int recoveredValue39 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue38), (int)(515));
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_ = recoveredValue39;
                           
                           break joinrecoveredValue34;
                        }
                        }
                        return (int)(0);
                     } catch (java.lang.RuntimeException recoveredValue41) {
                        java.lang.String recoveredValue42 = "A=l2m(\",c.q9\"?j)l7\"/k&gr";
                        java.lang.String recoveredValue43 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
                        com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue43));
                        return (int)(0);
                     }
                  }
                  ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_ = 0;
                  tryExitrecoveredValue44: {
            try {
                     com.spire.presentation.packages.sprghha recoveredValue45 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                     java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprghha)(recoveredValue45)).toString();
                     java.lang.String recoveredValue47 = com.spire.presentation.packages.sprkqia.spr_u2109__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue46));
                     int recoveredValue48 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue47), (int)(515));
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_ = recoveredValue48;
                     
                     break tryExitrecoveredValue44;
                  } catch (java.lang.RuntimeException recoveredValue50) {
                     java.lang.String recoveredValue51 = "\u0011x<w=mri3k!|rz:l<rrj;c77";
                     java.lang.String recoveredValue52 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue51));
                     com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue52));
                     int recoveredValue53 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
                     if (!(recoveredValue53 != 0)) {
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00B6_ = 2;
                        return (int)(3);
                     }
                     return (int)(1);
                  }
                  }
                  int recoveredValue54 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
                  if (!(recoveredValue54 != 0)) {
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u00B6_ = 2;
                     return (int)(3);
                  }
                  return (int)(1);
               }
            } else {
               int recoveredValue55 = arg1[0];
               int recoveredValue56 = (recoveredValue55 + 1);
               arg1[0] = recoveredValue56;
               byte recoveredValue57 = arg0[recoveredValue55];
               java.lang.Byte recoveredValue58 = java.lang.Byte.valueOf((byte)(recoveredValue57));
               char recoveredValue59 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue58), (int)(6));
               char recoveredValue60 = recoveredValue59;
               if (recoveredValue59 != 13) {
                  boolean recoveredValue61 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_;
                  if ((recoveredValue61 ? 1 : 0) == 0) {
                     joinrecoveredValue62: {
               if (recoveredValue60 != 32) {
                        
                        break joinrecoveredValue62;
                     } else {
                        ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((1 & 1) != 0);
                        
                        break joinrecoveredValue62;
                     }
                     }
                     boolean recoveredValue65 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_;
                     joinrecoveredValue66: {
               if ((recoveredValue65 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue66;
                     } else {
                        com.spire.presentation.packages.sprghha recoveredValue68 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprghha recoveredValue69 = ((com.spire.presentation.packages.sprghha)(recoveredValue68)).spr_u257D__u2523_((char)(recoveredValue60));
                        
                        break joinrecoveredValue66;
                     }
                     }
                     com.spire.presentation.packages.sprghha recoveredValue71 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                     int recoveredValue72 = ((com.spire.presentation.packages.sprghha)(recoveredValue71)).spr_u2031__u2013_();
                     if (recoveredValue72 <= 20) {
                        int recoveredValue73 = (int)(recoveredValue60);
                        recoveredValue1 = recoveredValue73;
                        continue looprecoveredValue2;
                     } else {
                        java.lang.String recoveredValue74 = "a4w2i|q5x9\"(m3\"0m2er";
                        java.lang.String recoveredValue75 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue74));
                        com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue75));
                        int recoveredValue76 = (int)(recoveredValue60);
                        int[] recoveredValue77 = (int[])(arg1);
                        recoveredValue3 = recoveredValue76;
                        recoveredValue4 = recoveredValue77;
                        continue looprecoveredValue5;
                     }
                  } else {
                     if (recoveredValue60 != 10) {
                        joinrecoveredValue78: {
                  if (recoveredValue60 != 32) {
                           
                           break joinrecoveredValue78;
                        } else {
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_ = ((1 & 1) != 0);
                           
                           break joinrecoveredValue78;
                        }
                        }
                        boolean recoveredValue81 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u00A9_;
                        joinrecoveredValue82: {
                  if ((recoveredValue81 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue82;
                        } else {
                           com.spire.presentation.packages.sprghha recoveredValue84 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                           com.spire.presentation.packages.sprghha recoveredValue85 = ((com.spire.presentation.packages.sprghha)(recoveredValue84)).spr_u257D__u2523_((char)(recoveredValue60));
                           
                           break joinrecoveredValue82;
                        }
                        }
                        com.spire.presentation.packages.sprghha recoveredValue87 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                        int recoveredValue88 = ((com.spire.presentation.packages.sprghha)(recoveredValue87)).spr_u2031__u2013_();
                        if (recoveredValue88 <= 20) {
                           int recoveredValue89 = (int)(recoveredValue60);
                           recoveredValue1 = recoveredValue89;
                           continue looprecoveredValue2;
                        } else {
                           java.lang.String recoveredValue90 = "a4w2i|q5x9\"(m3\"0m2er";
                           java.lang.String recoveredValue91 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue90));
                           com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue91));
                           int recoveredValue92 = (int)(recoveredValue60);
                           int[] recoveredValue93 = (int[])(arg1);
                           recoveredValue3 = recoveredValue92;
                           recoveredValue4 = recoveredValue93;
                           continue looprecoveredValue5;
                        }
                     } else {
                        boolean recoveredValue94 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_;
                        if ((recoveredValue94 ? 1 : 0) == 0) {
                           int recoveredValue95 = arg1[0];
                           joinrecoveredValue96: {
                     if (recoveredValue95 >= arg2) {
                              
                              break joinrecoveredValue96;
                           } else {
                              java.lang.String recoveredValue98 = "\u001fp!j;w59\u000ew";
                              java.lang.String recoveredValue99 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue98));
                              com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue99));
                              
                              break joinrecoveredValue96;
                           }
                           }
                           try {
                              com.spire.presentation.packages.sprghha recoveredValue101 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                              int recoveredValue102 = ((com.spire.presentation.packages.sprghha)(recoveredValue101)).spr_u2031__u2013_();
                              joinrecoveredValue103: {
                        if (recoveredValue102 <= 0) {
                                 
                                 break joinrecoveredValue103;
                              } else {
                                 com.spire.presentation.packages.sprghha recoveredValue105 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 java.lang.String recoveredValue106 = ((com.spire.presentation.packages.sprghha)(recoveredValue105)).toString();
                                 java.lang.String recoveredValue107 = com.spire.presentation.packages.sprkqia.spr_u2109__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue106));
                                 int recoveredValue108 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue107), (int)(515));
                                 ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_ = recoveredValue108;
                                 
                                 break joinrecoveredValue103;
                              }
                              }
                              return (int)(0);
                           } catch (java.lang.RuntimeException recoveredValue110) {
                              java.lang.String recoveredValue111 = "A=l2m(\",c.q9\"?j)l7\"/k&gr";
                              java.lang.String recoveredValue112 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue111));
                              com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue112));
                              return (int)(0);
                           }
                        } else {
                           if (!(recoveredValue60 == 10)) {
                              int recoveredValue113 = arg1[0];
                              joinrecoveredValue114: {
                        if (recoveredValue113 >= arg2) {
                                 
                                 break joinrecoveredValue114;
                              } else {
                                 java.lang.String recoveredValue116 = "\u001fp!j;w59\u000ew";
                                 java.lang.String recoveredValue117 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue116));
                                 com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue117));
                                 
                                 break joinrecoveredValue114;
                              }
                              }
                              try {
                                 com.spire.presentation.packages.sprghha recoveredValue119 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue120 = ((com.spire.presentation.packages.sprghha)(recoveredValue119)).spr_u2031__u2013_();
                                 joinrecoveredValue121: {
                           if (recoveredValue120 <= 0) {
                                    
                                    break joinrecoveredValue121;
                                 } else {
                                    com.spire.presentation.packages.sprghha recoveredValue123 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    java.lang.String recoveredValue124 = ((com.spire.presentation.packages.sprghha)(recoveredValue123)).toString();
                                    java.lang.String recoveredValue125 = com.spire.presentation.packages.sprkqia.spr_u2109__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue124));
                                    int recoveredValue126 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue125), (int)(515));
                                    ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_ = recoveredValue126;
                                    
                                    break joinrecoveredValue121;
                                 }
                                 }
                                 return (int)(0);
                              } catch (java.lang.RuntimeException recoveredValue128) {
                                 java.lang.String recoveredValue129 = "A=l2m(\",c.q9\"?j)l7\"/k&gr";
                                 java.lang.String recoveredValue130 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue129));
                                 com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue130));
                                 return (int)(0);
                              }
                           }
                           ((com.spire.presentation.packages.sprkqia)(this)).spr_u2026_ = 0;
                           tryExitrecoveredValue131: {
                     try {
                              com.spire.presentation.packages.sprghha recoveredValue132 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                              java.lang.String recoveredValue133 = ((com.spire.presentation.packages.sprghha)(recoveredValue132)).toString();
                              java.lang.String recoveredValue134 = com.spire.presentation.packages.sprkqia.spr_u2109__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue133));
                              int recoveredValue135 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue134), (int)(515));
                              ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_ = recoveredValue135;
                              
                              break tryExitrecoveredValue131;
                           } catch (java.lang.RuntimeException recoveredValue137) {
                              java.lang.String recoveredValue138 = "\u0011x<w=mri3k!|rz:l<rrj;c77";
                              java.lang.String recoveredValue139 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue138));
                              com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue139));
                              int recoveredValue140 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
                              if (!(recoveredValue140 != 0)) {
                                 ((com.spire.presentation.packages.sprkqia)(this)).spr_u00B6_ = 2;
                                 return (int)(3);
                              }
                              return (int)(1);
                           }
                           }
                           int recoveredValue141 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2019_;
                           if (!(recoveredValue141 != 0)) {
                              ((com.spire.presentation.packages.sprkqia)(this)).spr_u00B6_ = 2;
                              return (int)(3);
                           }
                           return (int)(1);
                        }
                     }
                  }
               } else {
                  boolean recoveredValue142 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_;
                  joinrecoveredValue143: {
            if ((recoveredValue142 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue143;
                  } else {
                     java.lang.String recoveredValue145 = "`9\u0011Kr\u007f=l<}";
                     java.lang.String recoveredValue146 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue145));
                     com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue146));
                     
                     break joinrecoveredValue143;
                  }
                  }
                  ((com.spire.presentation.packages.sprkqia)(this)).spr_u2031_ = ((1 & 1) != 0);
                  int recoveredValue148 = (int)(recoveredValue60);
                  int[] recoveredValue149 = (int[])(arg1);
                  recoveredValue3 = recoveredValue148;
                  recoveredValue4 = recoveredValue149;
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }

   private int spr_u257A__u2326__uFEFF__u2014_(byte[] arg0, int[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u00B6_;
      joinrecoveredValue2: {
if (recoveredValue1 != 2) {
         
         break joinrecoveredValue2;
      } else {
         int recoveredValue4 = arg1[0];
         byte recoveredValue5 = arg0[recoveredValue4];
         java.lang.Byte recoveredValue6 = java.lang.Byte.valueOf((byte)(recoveredValue5));
         char recoveredValue7 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue6), (int)(6));
         if (recoveredValue7 != 13) {
            
            break joinrecoveredValue2;
         } else {
            com.spire.presentation.packages.sprghha recoveredValue9 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
            int recoveredValue10 = ((com.spire.presentation.packages.sprghha)(recoveredValue9)).spr_u2031__u2013_();
            if (recoveredValue10 != 0) {
               
               break joinrecoveredValue2;
            } else {
               int recoveredValue12 = arg1[0];
               int recoveredValue13 = (recoveredValue12 + 1);
               arg1[0] = recoveredValue13;
               int recoveredValue14 = arg1[0];
               joinrecoveredValue15: {
         if (recoveredValue14 >= arg2) {
                  
                  break joinrecoveredValue15;
               } else {
                  int recoveredValue17 = arg1[0];
                  byte recoveredValue18 = arg0[recoveredValue17];
                  java.lang.Byte recoveredValue19 = java.lang.Byte.valueOf((byte)(recoveredValue18));
                  char recoveredValue20 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue19), (int)(6));
                  if (!(recoveredValue20 != 10)) {
                     int recoveredValue21 = arg1[0];
                     int recoveredValue22 = (recoveredValue21 + 1);
                     arg1[0] = recoveredValue22;
                     return (int)(0);
                  }
                  
                  break joinrecoveredValue15;
               }
               }
               int recoveredValue24 = arg1[0];
               int recoveredValue25 = (recoveredValue24 - 1);
               arg1[0] = recoveredValue25;
               
               break joinrecoveredValue2;
            }
         }
      }
      }
      int recoveredValue27 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u00B6_;
      int recoveredValue28 = recoveredValue27;
      java.lang.String recoveredValue29 = "Q\bQ";
      java.lang.String recoveredValue30 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
      java.lang.String recoveredValue31 = recoveredValue30;
      int recoveredValue32 = (int)(recoveredValue0);
      int recoveredValue33 = (int)(recoveredValue28);
      looprecoveredValue34: while (true) {
         int recoveredValue35 = (int)(recoveredValue32);
         int recoveredValue36 = (int)(recoveredValue33);
         int[] recoveredValue37 = (int[])(arg1);
         looprecoveredValue38: while (true) {
            int recoveredValue39 = recoveredValue37[0];
            if (recoveredValue39 >= arg2) {
               if (!(recoveredValue36 >= 4)) {
                  ((com.spire.presentation.packages.sprkqia)(this)).spr_u00B6_ = recoveredValue36;
                  int recoveredValue40 = arg1[0];
                  joinrecoveredValue41: {
            if (recoveredValue40 >= arg2) {
                     
                     break joinrecoveredValue41;
                  } else {
                     java.lang.String recoveredValue43 = "G.p3p|p9c8k2e|v.c5n9pr";
                     java.lang.String recoveredValue44 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
                     com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue44));
                     
                     break joinrecoveredValue41;
                  }
                  }
                  return (int)(3);
               }
               com.spire.presentation.packages.sprihja recoveredValue49 = new com.spire.presentation.packages.sprihja((java.lang.String)((((com.spire.presentation.packages.sprghha)((((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_))).toString())));
               com.spire.presentation.packages.sprihja recoveredValue50 = recoveredValue49;
               com.spire.presentation.packages.sprihja recoveredValue51 = (com.spire.presentation.packages.sprihja)(recoveredValue49);
               looprecoveredValue52: while (true) {
                  java.lang.String recoveredValue53 = ((com.spire.presentation.packages.sprihja)(recoveredValue51)).spr_u3004__u233A_();
                  java.lang.String recoveredValue54 = recoveredValue53;
                  if (recoveredValue53 == null) {
                     return (int)(0);
                  } else {
                     java.lang.String recoveredValue55 = "";
                     boolean recoveredValue56 = ((java.lang.String)(recoveredValue55)).equals((java.lang.Object)(recoveredValue54));
                     if ((recoveredValue56 ? 1 : 0) != 0) {
                        return (int)(0);
                     } else {
                        com.spire.presentation.packages.sprykia recoveredValue57 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2020_;
                        ((com.spire.presentation.packages.sprykia)(recoveredValue57)).spr_u2518__uFEFF__u2014_((java.lang.String)(recoveredValue54));
                        com.spire.presentation.packages.sprihja recoveredValue58 = (com.spire.presentation.packages.sprihja)(recoveredValue50);
                        recoveredValue51 = recoveredValue58;
                        continue looprecoveredValue52;
                     }
                  }
               }
            } else {
               if (recoveredValue36 >= 4) {
                  if (!(recoveredValue36 >= 4)) {
                     ((com.spire.presentation.packages.sprkqia)(this)).spr_u00B6_ = recoveredValue36;
                     int recoveredValue59 = arg1[0];
                     joinrecoveredValue60: {
               if (recoveredValue59 >= arg2) {
                        
                        break joinrecoveredValue60;
                     } else {
                        java.lang.String recoveredValue62 = "G.p3p|p9c8k2e|v.c5n9pr";
                        java.lang.String recoveredValue63 = com.spire.presentation.packages.sprmln.spr_u2156__u201C_((java.lang.String)(recoveredValue62));
                        com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue63));
                        
                        break joinrecoveredValue60;
                     }
                     }
                     return (int)(3);
                  }
                  com.spire.presentation.packages.sprihja recoveredValue68 = new com.spire.presentation.packages.sprihja((java.lang.String)((((com.spire.presentation.packages.sprghha)((((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_))).toString())));
                  com.spire.presentation.packages.sprihja recoveredValue69 = recoveredValue68;
                  com.spire.presentation.packages.sprihja recoveredValue70 = (com.spire.presentation.packages.sprihja)(recoveredValue68);
                  looprecoveredValue71: while (true) {
                     java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprihja)(recoveredValue70)).spr_u3004__u233A_();
                     java.lang.String recoveredValue73 = recoveredValue72;
                     if (recoveredValue72 == null) {
                        return (int)(0);
                     } else {
                        java.lang.String recoveredValue74 = "";
                        boolean recoveredValue75 = ((java.lang.String)(recoveredValue74)).equals((java.lang.Object)(recoveredValue73));
                        if ((recoveredValue75 ? 1 : 0) != 0) {
                           return (int)(0);
                        } else {
                           com.spire.presentation.packages.sprykia recoveredValue76 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u2020_;
                           ((com.spire.presentation.packages.sprykia)(recoveredValue76)).spr_u2518__uFEFF__u2014_((java.lang.String)(recoveredValue73));
                           com.spire.presentation.packages.sprihja recoveredValue77 = (com.spire.presentation.packages.sprihja)(recoveredValue69);
                           recoveredValue70 = recoveredValue77;
                           continue looprecoveredValue71;
                        }
                     }
                  }
               } else {
                  int recoveredValue78 = arg1[0];
                  int recoveredValue79 = (recoveredValue78 + 1);
                  arg1[0] = recoveredValue79;
                  byte recoveredValue80 = arg0[recoveredValue78];
                  java.lang.Byte recoveredValue81 = java.lang.Byte.valueOf((byte)(recoveredValue80));
                  char recoveredValue82 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue81), (int)(6));
                  char recoveredValue83 = recoveredValue82;
                  if (recoveredValue36 == 0) {
                     if (recoveredValue83 != 13) {
                        if (recoveredValue36 == 1) {
                           if (recoveredValue83 != 10) {
                              if (recoveredValue36 <= 0) {
                                 int recoveredValue84 = (int)(recoveredValue83);
                                 int recoveredValue85 = (int)(recoveredValue36);
                                 recoveredValue32 = recoveredValue84;
                                 recoveredValue33 = recoveredValue85;
                                 continue looprecoveredValue34;
                              } else {
                                 com.spire.presentation.packages.sprghha recoveredValue86 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 com.spire.presentation.packages.sprghha recoveredValue87 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue88 = ((com.spire.presentation.packages.sprghha)(recoveredValue87)).spr_u2031__u2013_();
                                 int recoveredValue93;
                                 joinrecoveredValue89: {
                           if (recoveredValue88 != 0) {
                                    recoveredValue93 = (int)(recoveredValue36);
                                    break joinrecoveredValue89;
                                 } else {
                                    int recoveredValue91 = (recoveredValue36 - 2);
                                    recoveredValue93 = (int)(recoveredValue91);
                                    break joinrecoveredValue89;
                                 }
                                 }
                                 java.lang.String recoveredValue94 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue93));
                                 com.spire.presentation.packages.sprghha recoveredValue95 = ((com.spire.presentation.packages.sprghha)(recoveredValue86)).spr_u253F__u2523_((java.lang.String)(recoveredValue94));
                                 int recoveredValue96 = 0;
                                 com.spire.presentation.packages.sprghha recoveredValue97 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue98 = ((com.spire.presentation.packages.sprghha)(recoveredValue97)).spr_u2031__u2013_();
                                 if (recoveredValue98 <= 4196) {
                                    int recoveredValue99 = (int)(recoveredValue83);
                                    int recoveredValue100 = (int)(recoveredValue96);
                                    recoveredValue32 = recoveredValue99;
                                    recoveredValue33 = recoveredValue100;
                                    continue looprecoveredValue34;
                                 } else {
                                    java.lang.String recoveredValue101 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                    java.lang.String recoveredValue102 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue101));
                                    com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue102));
                                    int recoveredValue103 = (int)(recoveredValue83);
                                    int recoveredValue104 = (int)(recoveredValue96);
                                    int[] recoveredValue105 = (int[])(arg1);
                                    recoveredValue35 = recoveredValue103;
                                    recoveredValue36 = recoveredValue104;
                                    recoveredValue37 = recoveredValue105;
                                    continue looprecoveredValue38;
                                 }
                              }
                           } else {
                              int recoveredValue106 = recoveredValue36 + (1);
                              int recoveredValue107 = (int)(recoveredValue83);
                              int recoveredValue108 = (int)(recoveredValue106);
                              int[] recoveredValue109 = (int[])(arg1);
                              recoveredValue35 = recoveredValue107;
                              recoveredValue36 = recoveredValue108;
                              recoveredValue37 = recoveredValue109;
                              continue looprecoveredValue38;
                           }
                        } else {
                           if (recoveredValue36 != 3) {
                              if (recoveredValue36 <= 0) {
                                 int recoveredValue110 = (int)(recoveredValue83);
                                 int recoveredValue111 = (int)(recoveredValue36);
                                 recoveredValue32 = recoveredValue110;
                                 recoveredValue33 = recoveredValue111;
                                 continue looprecoveredValue34;
                              } else {
                                 com.spire.presentation.packages.sprghha recoveredValue112 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 com.spire.presentation.packages.sprghha recoveredValue113 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue114 = ((com.spire.presentation.packages.sprghha)(recoveredValue113)).spr_u2031__u2013_();
                                 int recoveredValue119;
                                 joinrecoveredValue115: {
                           if (recoveredValue114 != 0) {
                                    recoveredValue119 = (int)(recoveredValue36);
                                    break joinrecoveredValue115;
                                 } else {
                                    int recoveredValue117 = (recoveredValue36 - 2);
                                    recoveredValue119 = (int)(recoveredValue117);
                                    break joinrecoveredValue115;
                                 }
                                 }
                                 java.lang.String recoveredValue120 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue119));
                                 com.spire.presentation.packages.sprghha recoveredValue121 = ((com.spire.presentation.packages.sprghha)(recoveredValue112)).spr_u253F__u2523_((java.lang.String)(recoveredValue120));
                                 int recoveredValue122 = 0;
                                 com.spire.presentation.packages.sprghha recoveredValue123 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue124 = ((com.spire.presentation.packages.sprghha)(recoveredValue123)).spr_u2031__u2013_();
                                 if (recoveredValue124 <= 4196) {
                                    int recoveredValue125 = (int)(recoveredValue83);
                                    int recoveredValue126 = (int)(recoveredValue122);
                                    recoveredValue32 = recoveredValue125;
                                    recoveredValue33 = recoveredValue126;
                                    continue looprecoveredValue34;
                                 } else {
                                    java.lang.String recoveredValue127 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                    java.lang.String recoveredValue128 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue127));
                                    com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue128));
                                    int recoveredValue129 = (int)(recoveredValue83);
                                    int recoveredValue130 = (int)(recoveredValue122);
                                    int[] recoveredValue131 = (int[])(arg1);
                                    recoveredValue35 = recoveredValue129;
                                    recoveredValue36 = recoveredValue130;
                                    recoveredValue37 = recoveredValue131;
                                    continue looprecoveredValue38;
                                 }
                              }
                           } else {
                              if (recoveredValue83 != 10) {
                                 if (recoveredValue36 <= 0) {
                                    int recoveredValue132 = (int)(recoveredValue83);
                                    int recoveredValue133 = (int)(recoveredValue36);
                                    recoveredValue32 = recoveredValue132;
                                    recoveredValue33 = recoveredValue133;
                                    continue looprecoveredValue34;
                                 } else {
                                    com.spire.presentation.packages.sprghha recoveredValue134 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    com.spire.presentation.packages.sprghha recoveredValue135 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    int recoveredValue136 = ((com.spire.presentation.packages.sprghha)(recoveredValue135)).spr_u2031__u2013_();
                                    int recoveredValue141;
                                    joinrecoveredValue137: {
                              if (recoveredValue136 != 0) {
                                       recoveredValue141 = (int)(recoveredValue36);
                                       break joinrecoveredValue137;
                                    } else {
                                       int recoveredValue139 = (recoveredValue36 - 2);
                                       recoveredValue141 = (int)(recoveredValue139);
                                       break joinrecoveredValue137;
                                    }
                                    }
                                    java.lang.String recoveredValue142 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue141));
                                    com.spire.presentation.packages.sprghha recoveredValue143 = ((com.spire.presentation.packages.sprghha)(recoveredValue134)).spr_u253F__u2523_((java.lang.String)(recoveredValue142));
                                    int recoveredValue144 = 0;
                                    com.spire.presentation.packages.sprghha recoveredValue145 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    int recoveredValue146 = ((com.spire.presentation.packages.sprghha)(recoveredValue145)).spr_u2031__u2013_();
                                    if (recoveredValue146 <= 4196) {
                                       int recoveredValue147 = (int)(recoveredValue83);
                                       int recoveredValue148 = (int)(recoveredValue144);
                                       recoveredValue32 = recoveredValue147;
                                       recoveredValue33 = recoveredValue148;
                                       continue looprecoveredValue34;
                                    } else {
                                       java.lang.String recoveredValue149 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                       java.lang.String recoveredValue150 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue149));
                                       com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue150));
                                       int recoveredValue151 = (int)(recoveredValue83);
                                       int recoveredValue152 = (int)(recoveredValue144);
                                       int[] recoveredValue153 = (int[])(arg1);
                                       recoveredValue35 = recoveredValue151;
                                       recoveredValue36 = recoveredValue152;
                                       recoveredValue37 = recoveredValue153;
                                       continue looprecoveredValue38;
                                    }
                                 }
                              } else {
                                 int recoveredValue154 = recoveredValue36 + (1);
                                 int recoveredValue155 = (int)(recoveredValue83);
                                 int recoveredValue156 = (int)(recoveredValue154);
                                 int[] recoveredValue157 = (int[])(arg1);
                                 recoveredValue35 = recoveredValue155;
                                 recoveredValue36 = recoveredValue156;
                                 recoveredValue37 = recoveredValue157;
                                 continue looprecoveredValue38;
                              }
                           }
                        }
                     } else {
                        int recoveredValue158 = recoveredValue36 + (1);
                        int recoveredValue159 = (int)(recoveredValue83);
                        int recoveredValue160 = (int)(recoveredValue158);
                        int[] recoveredValue161 = (int[])(arg1);
                        recoveredValue35 = recoveredValue159;
                        recoveredValue36 = recoveredValue160;
                        recoveredValue37 = recoveredValue161;
                        continue looprecoveredValue38;
                     }
                  } else {
                     if (recoveredValue36 != 2) {
                        if (recoveredValue36 == 1) {
                           if (recoveredValue83 != 10) {
                              if (recoveredValue36 <= 0) {
                                 int recoveredValue162 = (int)(recoveredValue83);
                                 int recoveredValue163 = (int)(recoveredValue36);
                                 recoveredValue32 = recoveredValue162;
                                 recoveredValue33 = recoveredValue163;
                                 continue looprecoveredValue34;
                              } else {
                                 com.spire.presentation.packages.sprghha recoveredValue164 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 com.spire.presentation.packages.sprghha recoveredValue165 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue166 = ((com.spire.presentation.packages.sprghha)(recoveredValue165)).spr_u2031__u2013_();
                                 int recoveredValue171;
                                 joinrecoveredValue167: {
                           if (recoveredValue166 != 0) {
                                    recoveredValue171 = (int)(recoveredValue36);
                                    break joinrecoveredValue167;
                                 } else {
                                    int recoveredValue169 = (recoveredValue36 - 2);
                                    recoveredValue171 = (int)(recoveredValue169);
                                    break joinrecoveredValue167;
                                 }
                                 }
                                 java.lang.String recoveredValue172 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue171));
                                 com.spire.presentation.packages.sprghha recoveredValue173 = ((com.spire.presentation.packages.sprghha)(recoveredValue164)).spr_u253F__u2523_((java.lang.String)(recoveredValue172));
                                 int recoveredValue174 = 0;
                                 com.spire.presentation.packages.sprghha recoveredValue175 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue176 = ((com.spire.presentation.packages.sprghha)(recoveredValue175)).spr_u2031__u2013_();
                                 if (recoveredValue176 <= 4196) {
                                    int recoveredValue177 = (int)(recoveredValue83);
                                    int recoveredValue178 = (int)(recoveredValue174);
                                    recoveredValue32 = recoveredValue177;
                                    recoveredValue33 = recoveredValue178;
                                    continue looprecoveredValue34;
                                 } else {
                                    java.lang.String recoveredValue179 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                    java.lang.String recoveredValue180 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue179));
                                    com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue180));
                                    int recoveredValue181 = (int)(recoveredValue83);
                                    int recoveredValue182 = (int)(recoveredValue174);
                                    int[] recoveredValue183 = (int[])(arg1);
                                    recoveredValue35 = recoveredValue181;
                                    recoveredValue36 = recoveredValue182;
                                    recoveredValue37 = recoveredValue183;
                                    continue looprecoveredValue38;
                                 }
                              }
                           } else {
                              int recoveredValue184 = recoveredValue36 + (1);
                              int recoveredValue185 = (int)(recoveredValue83);
                              int recoveredValue186 = (int)(recoveredValue184);
                              int[] recoveredValue187 = (int[])(arg1);
                              recoveredValue35 = recoveredValue185;
                              recoveredValue36 = recoveredValue186;
                              recoveredValue37 = recoveredValue187;
                              continue looprecoveredValue38;
                           }
                        } else {
                           if (recoveredValue36 != 3) {
                              if (recoveredValue36 <= 0) {
                                 int recoveredValue188 = (int)(recoveredValue83);
                                 int recoveredValue189 = (int)(recoveredValue36);
                                 recoveredValue32 = recoveredValue188;
                                 recoveredValue33 = recoveredValue189;
                                 continue looprecoveredValue34;
                              } else {
                                 com.spire.presentation.packages.sprghha recoveredValue190 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 com.spire.presentation.packages.sprghha recoveredValue191 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue192 = ((com.spire.presentation.packages.sprghha)(recoveredValue191)).spr_u2031__u2013_();
                                 int recoveredValue197;
                                 joinrecoveredValue193: {
                           if (recoveredValue192 != 0) {
                                    recoveredValue197 = (int)(recoveredValue36);
                                    break joinrecoveredValue193;
                                 } else {
                                    int recoveredValue195 = (recoveredValue36 - 2);
                                    recoveredValue197 = (int)(recoveredValue195);
                                    break joinrecoveredValue193;
                                 }
                                 }
                                 java.lang.String recoveredValue198 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue197));
                                 com.spire.presentation.packages.sprghha recoveredValue199 = ((com.spire.presentation.packages.sprghha)(recoveredValue190)).spr_u253F__u2523_((java.lang.String)(recoveredValue198));
                                 int recoveredValue200 = 0;
                                 com.spire.presentation.packages.sprghha recoveredValue201 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                 int recoveredValue202 = ((com.spire.presentation.packages.sprghha)(recoveredValue201)).spr_u2031__u2013_();
                                 if (recoveredValue202 <= 4196) {
                                    int recoveredValue203 = (int)(recoveredValue83);
                                    int recoveredValue204 = (int)(recoveredValue200);
                                    recoveredValue32 = recoveredValue203;
                                    recoveredValue33 = recoveredValue204;
                                    continue looprecoveredValue34;
                                 } else {
                                    java.lang.String recoveredValue205 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                    java.lang.String recoveredValue206 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue205));
                                    com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue206));
                                    int recoveredValue207 = (int)(recoveredValue83);
                                    int recoveredValue208 = (int)(recoveredValue200);
                                    int[] recoveredValue209 = (int[])(arg1);
                                    recoveredValue35 = recoveredValue207;
                                    recoveredValue36 = recoveredValue208;
                                    recoveredValue37 = recoveredValue209;
                                    continue looprecoveredValue38;
                                 }
                              }
                           } else {
                              if (recoveredValue83 != 10) {
                                 if (recoveredValue36 <= 0) {
                                    int recoveredValue210 = (int)(recoveredValue83);
                                    int recoveredValue211 = (int)(recoveredValue36);
                                    recoveredValue32 = recoveredValue210;
                                    recoveredValue33 = recoveredValue211;
                                    continue looprecoveredValue34;
                                 } else {
                                    com.spire.presentation.packages.sprghha recoveredValue212 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    com.spire.presentation.packages.sprghha recoveredValue213 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    int recoveredValue214 = ((com.spire.presentation.packages.sprghha)(recoveredValue213)).spr_u2031__u2013_();
                                    int recoveredValue219;
                                    joinrecoveredValue215: {
                              if (recoveredValue214 != 0) {
                                       recoveredValue219 = (int)(recoveredValue36);
                                       break joinrecoveredValue215;
                                    } else {
                                       int recoveredValue217 = (recoveredValue36 - 2);
                                       recoveredValue219 = (int)(recoveredValue217);
                                       break joinrecoveredValue215;
                                    }
                                    }
                                    java.lang.String recoveredValue220 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue219));
                                    com.spire.presentation.packages.sprghha recoveredValue221 = ((com.spire.presentation.packages.sprghha)(recoveredValue212)).spr_u253F__u2523_((java.lang.String)(recoveredValue220));
                                    int recoveredValue222 = 0;
                                    com.spire.presentation.packages.sprghha recoveredValue223 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    int recoveredValue224 = ((com.spire.presentation.packages.sprghha)(recoveredValue223)).spr_u2031__u2013_();
                                    if (recoveredValue224 <= 4196) {
                                       int recoveredValue225 = (int)(recoveredValue83);
                                       int recoveredValue226 = (int)(recoveredValue222);
                                       recoveredValue32 = recoveredValue225;
                                       recoveredValue33 = recoveredValue226;
                                       continue looprecoveredValue34;
                                    } else {
                                       java.lang.String recoveredValue227 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                       java.lang.String recoveredValue228 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue227));
                                       com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue228));
                                       int recoveredValue229 = (int)(recoveredValue83);
                                       int recoveredValue230 = (int)(recoveredValue222);
                                       int[] recoveredValue231 = (int[])(arg1);
                                       recoveredValue35 = recoveredValue229;
                                       recoveredValue36 = recoveredValue230;
                                       recoveredValue37 = recoveredValue231;
                                       continue looprecoveredValue38;
                                    }
                                 }
                              } else {
                                 int recoveredValue232 = recoveredValue36 + (1);
                                 int recoveredValue233 = (int)(recoveredValue83);
                                 int recoveredValue234 = (int)(recoveredValue232);
                                 int[] recoveredValue235 = (int[])(arg1);
                                 recoveredValue35 = recoveredValue233;
                                 recoveredValue36 = recoveredValue234;
                                 recoveredValue37 = recoveredValue235;
                                 continue looprecoveredValue38;
                              }
                           }
                        }
                     } else {
                        if (recoveredValue83 != 13) {
                           if (recoveredValue36 == 1) {
                              if (recoveredValue83 != 10) {
                                 if (recoveredValue36 <= 0) {
                                    int recoveredValue236 = (int)(recoveredValue83);
                                    int recoveredValue237 = (int)(recoveredValue36);
                                    recoveredValue32 = recoveredValue236;
                                    recoveredValue33 = recoveredValue237;
                                    continue looprecoveredValue34;
                                 } else {
                                    com.spire.presentation.packages.sprghha recoveredValue238 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    com.spire.presentation.packages.sprghha recoveredValue239 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    int recoveredValue240 = ((com.spire.presentation.packages.sprghha)(recoveredValue239)).spr_u2031__u2013_();
                                    int recoveredValue245;
                                    joinrecoveredValue241: {
                              if (recoveredValue240 != 0) {
                                       recoveredValue245 = (int)(recoveredValue36);
                                       break joinrecoveredValue241;
                                    } else {
                                       int recoveredValue243 = (recoveredValue36 - 2);
                                       recoveredValue245 = (int)(recoveredValue243);
                                       break joinrecoveredValue241;
                                    }
                                    }
                                    java.lang.String recoveredValue246 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue245));
                                    com.spire.presentation.packages.sprghha recoveredValue247 = ((com.spire.presentation.packages.sprghha)(recoveredValue238)).spr_u253F__u2523_((java.lang.String)(recoveredValue246));
                                    int recoveredValue248 = 0;
                                    com.spire.presentation.packages.sprghha recoveredValue249 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    int recoveredValue250 = ((com.spire.presentation.packages.sprghha)(recoveredValue249)).spr_u2031__u2013_();
                                    if (recoveredValue250 <= 4196) {
                                       int recoveredValue251 = (int)(recoveredValue83);
                                       int recoveredValue252 = (int)(recoveredValue248);
                                       recoveredValue32 = recoveredValue251;
                                       recoveredValue33 = recoveredValue252;
                                       continue looprecoveredValue34;
                                    } else {
                                       java.lang.String recoveredValue253 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                       java.lang.String recoveredValue254 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue253));
                                       com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue254));
                                       int recoveredValue255 = (int)(recoveredValue83);
                                       int recoveredValue256 = (int)(recoveredValue248);
                                       int[] recoveredValue257 = (int[])(arg1);
                                       recoveredValue35 = recoveredValue255;
                                       recoveredValue36 = recoveredValue256;
                                       recoveredValue37 = recoveredValue257;
                                       continue looprecoveredValue38;
                                    }
                                 }
                              } else {
                                 int recoveredValue258 = recoveredValue36 + (1);
                                 int recoveredValue259 = (int)(recoveredValue83);
                                 int recoveredValue260 = (int)(recoveredValue258);
                                 int[] recoveredValue261 = (int[])(arg1);
                                 recoveredValue35 = recoveredValue259;
                                 recoveredValue36 = recoveredValue260;
                                 recoveredValue37 = recoveredValue261;
                                 continue looprecoveredValue38;
                              }
                           } else {
                              if (recoveredValue36 != 3) {
                                 if (recoveredValue36 <= 0) {
                                    int recoveredValue262 = (int)(recoveredValue83);
                                    int recoveredValue263 = (int)(recoveredValue36);
                                    recoveredValue32 = recoveredValue262;
                                    recoveredValue33 = recoveredValue263;
                                    continue looprecoveredValue34;
                                 } else {
                                    com.spire.presentation.packages.sprghha recoveredValue264 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    com.spire.presentation.packages.sprghha recoveredValue265 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    int recoveredValue266 = ((com.spire.presentation.packages.sprghha)(recoveredValue265)).spr_u2031__u2013_();
                                    int recoveredValue271;
                                    joinrecoveredValue267: {
                              if (recoveredValue266 != 0) {
                                       recoveredValue271 = (int)(recoveredValue36);
                                       break joinrecoveredValue267;
                                    } else {
                                       int recoveredValue269 = (recoveredValue36 - 2);
                                       recoveredValue271 = (int)(recoveredValue269);
                                       break joinrecoveredValue267;
                                    }
                                    }
                                    java.lang.String recoveredValue272 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue271));
                                    com.spire.presentation.packages.sprghha recoveredValue273 = ((com.spire.presentation.packages.sprghha)(recoveredValue264)).spr_u253F__u2523_((java.lang.String)(recoveredValue272));
                                    int recoveredValue274 = 0;
                                    com.spire.presentation.packages.sprghha recoveredValue275 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                    int recoveredValue276 = ((com.spire.presentation.packages.sprghha)(recoveredValue275)).spr_u2031__u2013_();
                                    if (recoveredValue276 <= 4196) {
                                       int recoveredValue277 = (int)(recoveredValue83);
                                       int recoveredValue278 = (int)(recoveredValue274);
                                       recoveredValue32 = recoveredValue277;
                                       recoveredValue33 = recoveredValue278;
                                       continue looprecoveredValue34;
                                    } else {
                                       java.lang.String recoveredValue279 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                       java.lang.String recoveredValue280 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue279));
                                       com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue280));
                                       int recoveredValue281 = (int)(recoveredValue83);
                                       int recoveredValue282 = (int)(recoveredValue274);
                                       int[] recoveredValue283 = (int[])(arg1);
                                       recoveredValue35 = recoveredValue281;
                                       recoveredValue36 = recoveredValue282;
                                       recoveredValue37 = recoveredValue283;
                                       continue looprecoveredValue38;
                                    }
                                 }
                              } else {
                                 if (recoveredValue83 != 10) {
                                    if (recoveredValue36 <= 0) {
                                       int recoveredValue284 = (int)(recoveredValue83);
                                       int recoveredValue285 = (int)(recoveredValue36);
                                       recoveredValue32 = recoveredValue284;
                                       recoveredValue33 = recoveredValue285;
                                       continue looprecoveredValue34;
                                    } else {
                                       com.spire.presentation.packages.sprghha recoveredValue286 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                       com.spire.presentation.packages.sprghha recoveredValue287 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                       int recoveredValue288 = ((com.spire.presentation.packages.sprghha)(recoveredValue287)).spr_u2031__u2013_();
                                       int recoveredValue293;
                                       joinrecoveredValue289: {
                                 if (recoveredValue288 != 0) {
                                          recoveredValue293 = (int)(recoveredValue36);
                                          break joinrecoveredValue289;
                                       } else {
                                          int recoveredValue291 = (recoveredValue36 - 2);
                                          recoveredValue293 = (int)(recoveredValue291);
                                          break joinrecoveredValue289;
                                       }
                                       }
                                       java.lang.String recoveredValue294 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue31), (int)(0), (int)(recoveredValue293));
                                       com.spire.presentation.packages.sprghha recoveredValue295 = ((com.spire.presentation.packages.sprghha)(recoveredValue286)).spr_u253F__u2523_((java.lang.String)(recoveredValue294));
                                       int recoveredValue296 = 0;
                                       com.spire.presentation.packages.sprghha recoveredValue297 = ((com.spire.presentation.packages.sprkqia)(this)).spr_u203C_;
                                       int recoveredValue298 = ((com.spire.presentation.packages.sprghha)(recoveredValue297)).spr_u2031__u2013_();
                                       if (recoveredValue298 <= 4196) {
                                          int recoveredValue299 = (int)(recoveredValue83);
                                          int recoveredValue300 = (int)(recoveredValue296);
                                          recoveredValue32 = recoveredValue299;
                                          recoveredValue33 = recoveredValue300;
                                          continue looprecoveredValue34;
                                       } else {
                                          java.lang.String recoveredValue301 = "\\ k=krk7x6p<~rm x;u7kr1&v=9>v<~{7";
                                          java.lang.String recoveredValue302 = com.spire.presentation.packages.sprimp.spr_u2156__u201C_((java.lang.String)(recoveredValue301));
                                          com.spire.presentation.packages.sprkqia.spr_u2594__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue302));
                                          int recoveredValue303 = (int)(recoveredValue83);
                                          int recoveredValue304 = (int)(recoveredValue296);
                                          int[] recoveredValue305 = (int[])(arg1);
                                          recoveredValue35 = recoveredValue303;
                                          recoveredValue36 = recoveredValue304;
                                          recoveredValue37 = recoveredValue305;
                                          continue looprecoveredValue38;
                                       }
                                    }
                                 } else {
                                    int recoveredValue306 = recoveredValue36 + (1);
                                    int recoveredValue307 = (int)(recoveredValue83);
                                    int recoveredValue308 = (int)(recoveredValue306);
                                    int[] recoveredValue309 = (int[])(arg1);
                                    recoveredValue35 = recoveredValue307;
                                    recoveredValue36 = recoveredValue308;
                                    recoveredValue37 = recoveredValue309;
                                    continue looprecoveredValue38;
                                 }
                              }
                           }
                        } else {
                           int recoveredValue310 = recoveredValue36 + (1);
                           int recoveredValue311 = (int)(recoveredValue83);
                           int recoveredValue312 = (int)(recoveredValue310);
                           int[] recoveredValue313 = (int[])(arg1);
                           recoveredValue35 = recoveredValue311;
                           recoveredValue36 = recoveredValue312;
                           recoveredValue37 = recoveredValue313;
                           continue looprecoveredValue38;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
