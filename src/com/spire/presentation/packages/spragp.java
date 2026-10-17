package com.spire.presentation.packages;


import com.spire.presentation.packages.spraaka;
import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprceka;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprhsh;
import com.spire.presentation.packages.sprhzja;
import com.spire.presentation.packages.sprknb;
import com.spire.presentation.packages.sprkq;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprmmia;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sprpwja;
import com.spire.presentation.packages.sprqaka;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprvz;
import com.spire.presentation.packages.sprweka;
import com.spire.presentation.packages.sprww;
import com.spire.presentation.packages.spryra;
import java.util.Comparator;

@sprrsa
public class spragp implements sprmy, sprkq {
   private Comparator spr_u2018_;
   private static final int spr_u2020_ = 16;
   private int spr_u2026_;
   public int spr_u203C_;
   public sprpwja[] spr_u201D_;
   private int spr_u2031_;

   private int spr_u25D0__u251F_/* $VF was: spr◐┟ */(Object object) {
      int low = 0;
      int high = this.spr_u2026_ - 1;
      Comparator comparator = this.spr_u2018_ == null ? sprhzja.spr_u203C_ : this.spr_u2018_;
      while (low <= high) {
         int mid = low + high >>> 1;
         int cmp = comparator.compare(this.spr_u201D_[mid].spr_u203C_, object);
         if (cmp == 0) return mid;
         if (cmp < 0) low = mid + 1; else high = mid - 1;
      }
      return ~low;
   }

   private Object spr_u201C__u251F_/* $VF was: spr“┟ */(Object object) {
      int index = this.spr_u25D0__u251F_(object);
      return index >= 0 ? this.spr_u201D_[index].spr_u2031_ : null;
   }

   private void spr_u2583__u251F_/* $VF was: spr▃┟ */(int capacity, boolean reset) {
      if (!reset && capacity < this.spr_u2031_) capacity = this.spr_u2031_;
      this.spr_u201D_ = spr_u203C__u251F_(capacity);
      this.spr_u2026_ = 0;
      if (reset) this.spr_u203C_ = 0;
   }

   private void spr_u2446__u2527_/* $VF was: spr⑆┧ */(int count, boolean copy) {
      sprpwja[] target = spr_u203C__u251F_(count);
      if (copy) spr_u2156__u251F_(this.spr_u201D_, 0, target, 0, Math.min(count, this.spr_u2026_));
      this.spr_u201D_ = target;
   }

   private void spr_u251A__u251F_/* $VF was: spr┚┟ */(Object key, Object value, boolean replace) {
      if (key == null) throw new sprkyja();
      int index = this.spr_u25D0__u251F_(key);
      if (index >= 0) {
         if (!replace) throw new sprquha();
         this.spr_u201D_[index].spr_u2031_ = value;
         this.spr_u203C_++;
         return;
      }
      index = ~index;
      this.spr_u2120__u2526_(this.spr_u2026_ + 1, index);
      this.spr_u201D_[index].spr_u203C_ = key;
      this.spr_u201D_[index].spr_u2031_ = value;
      this.spr_u2026_++;
      this.spr_u203C_++;
   }

   // Package bridge names used by the synchronized wrapper and present in the original class file.
   static int spr_u2534__u251F_(spragp map, Object key) {
      return map.spr_u25D0__u251F_(key);
   }

   static Object spr_u2523__u251F_(spragp map, Object key) {
      return map.spr_u201C__u251F_(key);
   }

   static void spr_u251E__u251F_(spragp map, Object key, Object value, boolean replace) {
      map.spr_u251A__u251F_(key, value, replace);
   }

      private void spr_u2120__u2526_(int arg0, int arg1) {
      com.spire.presentation.packages.sprpwja[] recoveredValue0 = ((com.spire.presentation.packages.spragp)(this)).spr_u201D_;
      com.spire.presentation.packages.sprpwja[] recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = null;
      int recoveredValue3 = ((com.spire.presentation.packages.spragp)(this)).spr_u232D__u2507_();
      int recoveredValue4 = recoveredValue3;
      if (arg1 < 0) {
         int recoveredValue5 = 0;
         if (arg0 <= recoveredValue4) {
            if (!(recoveredValue2 == null)) {
               if (recoveredValue5 == 0) {
                  int recoveredValue6 = ((com.spire.presentation.packages.spragp)(this)).size();
                  com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(0), (int)(recoveredValue6));
                  ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                  return;
               } else {
                  int recoveredValue7 = arg1;
                  if (arg1 <= 0) {
                     int recoveredValue8 = ((com.spire.presentation.packages.spragp)(this)).size();
                     int recoveredValue9 = (recoveredValue8 - arg1);
                     int recoveredValue10 = recoveredValue9;
                     if (recoveredValue9 <= 0) {
                        ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                        return;
                     } else {
                        int recoveredValue11 = (arg1 + 1);
                        com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(recoveredValue11), (int)(recoveredValue10));
                        ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(0), (int)(recoveredValue7));
                     int recoveredValue12 = ((com.spire.presentation.packages.spragp)(this)).size();
                     int recoveredValue13 = (recoveredValue12 - arg1);
                     int recoveredValue14 = recoveredValue13;
                     if (recoveredValue13 <= 0) {
                        ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                        return;
                     } else {
                        int recoveredValue15 = (arg1 + 1);
                        com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(recoveredValue15), (int)(recoveredValue14));
                        ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                        return;
                     }
                  }
               }
            }
            if (recoveredValue5 == 0) {
               return;
            } else {
               int recoveredValue16 = (arg1 + 1);
               int recoveredValue17 = ((com.spire.presentation.packages.spragp)(this)).size();
               int recoveredValue18 = (recoveredValue17 - arg1);
               com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(recoveredValue16), (int)(recoveredValue18));
               return;
            }
         } else {
            int recoveredValue19 = (arg0 << 1);
            com.spire.presentation.packages.sprpwja[] recoveredValue20 = com.spire.presentation.packages.spragp.spr_u203C__u251F_((int)(recoveredValue19));
            com.spire.presentation.packages.sprpwja[] recoveredValue21 = recoveredValue20;
            if (!(recoveredValue21 == null)) {
               if (recoveredValue5 == 0) {
                  int recoveredValue22 = ((com.spire.presentation.packages.spragp)(this)).size();
                  com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])(recoveredValue21), (int)(0), (int)(recoveredValue22));
                  ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue21;
                  return;
               } else {
                  int recoveredValue23 = arg1;
                  if (arg1 <= 0) {
                     int recoveredValue24 = ((com.spire.presentation.packages.spragp)(this)).size();
                     int recoveredValue25 = (recoveredValue24 - arg1);
                     int recoveredValue26 = recoveredValue25;
                     if (recoveredValue25 <= 0) {
                        ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue21;
                        return;
                     } else {
                        int recoveredValue27 = (arg1 + 1);
                        com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue21), (int)(recoveredValue27), (int)(recoveredValue26));
                        ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue21;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])(recoveredValue21), (int)(0), (int)(recoveredValue23));
                     int recoveredValue28 = ((com.spire.presentation.packages.spragp)(this)).size();
                     int recoveredValue29 = (recoveredValue28 - arg1);
                     int recoveredValue30 = recoveredValue29;
                     if (recoveredValue29 <= 0) {
                        ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue21;
                        return;
                     } else {
                        int recoveredValue31 = (arg1 + 1);
                        com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue21), (int)(recoveredValue31), (int)(recoveredValue30));
                        ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue21;
                        return;
                     }
                  }
               }
            }
            if (recoveredValue5 == 0) {
               return;
            } else {
               int recoveredValue32 = (arg1 + 1);
               int recoveredValue33 = ((com.spire.presentation.packages.spragp)(this)).size();
               int recoveredValue34 = (recoveredValue33 - arg1);
               com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(recoveredValue32), (int)(recoveredValue34));
               return;
            }
         }
      } else {
         int recoveredValue35 = ((com.spire.presentation.packages.spragp)(this)).size();
         if (arg1 >= recoveredValue35) {
            int recoveredValue36 = 0;
            if (arg0 <= recoveredValue4) {
               if (!(recoveredValue2 == null)) {
                  if (recoveredValue36 == 0) {
                     int recoveredValue37 = ((com.spire.presentation.packages.spragp)(this)).size();
                     com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(0), (int)(recoveredValue37));
                     ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                     return;
                  } else {
                     int recoveredValue38 = arg1;
                     if (arg1 <= 0) {
                        int recoveredValue39 = ((com.spire.presentation.packages.spragp)(this)).size();
                        int recoveredValue40 = (recoveredValue39 - arg1);
                        int recoveredValue41 = recoveredValue40;
                        if (recoveredValue40 <= 0) {
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                           return;
                        } else {
                           int recoveredValue42 = (arg1 + 1);
                           com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(recoveredValue42), (int)(recoveredValue41));
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(0), (int)(recoveredValue38));
                        int recoveredValue43 = ((com.spire.presentation.packages.spragp)(this)).size();
                        int recoveredValue44 = (recoveredValue43 - arg1);
                        int recoveredValue45 = recoveredValue44;
                        if (recoveredValue44 <= 0) {
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                           return;
                        } else {
                           int recoveredValue46 = (arg1 + 1);
                           com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(recoveredValue46), (int)(recoveredValue45));
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue36 == 0) {
                  return;
               } else {
                  int recoveredValue47 = (arg1 + 1);
                  int recoveredValue48 = ((com.spire.presentation.packages.spragp)(this)).size();
                  int recoveredValue49 = (recoveredValue48 - arg1);
                  com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(recoveredValue47), (int)(recoveredValue49));
                  return;
               }
            } else {
               int recoveredValue50 = (arg0 << 1);
               com.spire.presentation.packages.sprpwja[] recoveredValue51 = com.spire.presentation.packages.spragp.spr_u203C__u251F_((int)(recoveredValue50));
               com.spire.presentation.packages.sprpwja[] recoveredValue52 = recoveredValue51;
               if (!(recoveredValue52 == null)) {
                  if (recoveredValue36 == 0) {
                     int recoveredValue53 = ((com.spire.presentation.packages.spragp)(this)).size();
                     com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])(recoveredValue52), (int)(0), (int)(recoveredValue53));
                     ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue52;
                     return;
                  } else {
                     int recoveredValue54 = arg1;
                     if (arg1 <= 0) {
                        int recoveredValue55 = ((com.spire.presentation.packages.spragp)(this)).size();
                        int recoveredValue56 = (recoveredValue55 - arg1);
                        int recoveredValue57 = recoveredValue56;
                        if (recoveredValue56 <= 0) {
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue52;
                           return;
                        } else {
                           int recoveredValue58 = (arg1 + 1);
                           com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue52), (int)(recoveredValue58), (int)(recoveredValue57));
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue52;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])(recoveredValue52), (int)(0), (int)(recoveredValue54));
                        int recoveredValue59 = ((com.spire.presentation.packages.spragp)(this)).size();
                        int recoveredValue60 = (recoveredValue59 - arg1);
                        int recoveredValue61 = recoveredValue60;
                        if (recoveredValue60 <= 0) {
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue52;
                           return;
                        } else {
                           int recoveredValue62 = (arg1 + 1);
                           com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue52), (int)(recoveredValue62), (int)(recoveredValue61));
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue52;
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue36 == 0) {
                  return;
               } else {
                  int recoveredValue63 = (arg1 + 1);
                  int recoveredValue64 = ((com.spire.presentation.packages.spragp)(this)).size();
                  int recoveredValue65 = (recoveredValue64 - arg1);
                  com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(recoveredValue63), (int)(recoveredValue65));
                  return;
               }
            }
         } else {
            int recoveredValue66 = 1;
            if (arg0 <= recoveredValue4) {
               if (!(recoveredValue2 == null)) {
                  if (recoveredValue66 == 0) {
                     int recoveredValue67 = ((com.spire.presentation.packages.spragp)(this)).size();
                     com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(0), (int)(recoveredValue67));
                     ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                     return;
                  } else {
                     int recoveredValue68 = arg1;
                     if (arg1 <= 0) {
                        int recoveredValue69 = ((com.spire.presentation.packages.spragp)(this)).size();
                        int recoveredValue70 = (recoveredValue69 - arg1);
                        int recoveredValue71 = recoveredValue70;
                        if (recoveredValue70 <= 0) {
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                           return;
                        } else {
                           int recoveredValue72 = (arg1 + 1);
                           com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(recoveredValue72), (int)(recoveredValue71));
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(0), (int)(recoveredValue68));
                        int recoveredValue73 = ((com.spire.presentation.packages.spragp)(this)).size();
                        int recoveredValue74 = (recoveredValue73 - arg1);
                        int recoveredValue75 = recoveredValue74;
                        if (recoveredValue74 <= 0) {
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                           return;
                        } else {
                           int recoveredValue76 = (arg1 + 1);
                           com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])((com.spire.presentation.packages.sprpwja[])(recoveredValue2)), (int)(recoveredValue76), (int)(recoveredValue75));
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = (com.spire.presentation.packages.sprpwja[])(recoveredValue2);
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue66 == 0) {
                  return;
               } else {
                  int recoveredValue77 = (arg1 + 1);
                  int recoveredValue78 = ((com.spire.presentation.packages.spragp)(this)).size();
                  int recoveredValue79 = (recoveredValue78 - arg1);
                  com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(recoveredValue77), (int)(recoveredValue79));
                  return;
               }
            } else {
               int recoveredValue80 = (arg0 << 1);
               com.spire.presentation.packages.sprpwja[] recoveredValue81 = com.spire.presentation.packages.spragp.spr_u203C__u251F_((int)(recoveredValue80));
               com.spire.presentation.packages.sprpwja[] recoveredValue82 = recoveredValue81;
               if (!(recoveredValue82 == null)) {
                  if (recoveredValue66 == 0) {
                     int recoveredValue83 = ((com.spire.presentation.packages.spragp)(this)).size();
                     com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])(recoveredValue82), (int)(0), (int)(recoveredValue83));
                     ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue82;
                     return;
                  } else {
                     int recoveredValue84 = arg1;
                     if (arg1 <= 0) {
                        int recoveredValue85 = ((com.spire.presentation.packages.spragp)(this)).size();
                        int recoveredValue86 = (recoveredValue85 - arg1);
                        int recoveredValue87 = recoveredValue86;
                        if (recoveredValue86 <= 0) {
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue82;
                           return;
                        } else {
                           int recoveredValue88 = (arg1 + 1);
                           com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue82), (int)(recoveredValue88), (int)(recoveredValue87));
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue82;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(0), (com.spire.presentation.packages.sprpwja[])(recoveredValue82), (int)(0), (int)(recoveredValue84));
                        int recoveredValue89 = ((com.spire.presentation.packages.spragp)(this)).size();
                        int recoveredValue90 = (recoveredValue89 - arg1);
                        int recoveredValue91 = recoveredValue90;
                        if (recoveredValue90 <= 0) {
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue82;
                           return;
                        } else {
                           int recoveredValue92 = (arg1 + 1);
                           com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue82), (int)(recoveredValue92), (int)(recoveredValue91));
                           ((com.spire.presentation.packages.spragp)(this)).spr_u201D_ = recoveredValue82;
                           return;
                        }
                     }
                  }
               }
               if (recoveredValue66 == 0) {
                  return;
               } else {
                  int recoveredValue93 = (arg1 + 1);
                  int recoveredValue94 = ((com.spire.presentation.packages.spragp)(this)).size();
                  int recoveredValue95 = (recoveredValue94 - arg1);
                  com.spire.presentation.packages.spragp.spr_u2156__u251F_((com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(arg1), (com.spire.presentation.packages.sprpwja[])(recoveredValue1), (int)(recoveredValue93), (int)(recoveredValue95));
                  return;
               }
            }
         }
      }
   }


   @Override
   public sprtca iterator() {
      return (sprtca)this.spr_u222D__u00AC_();
   }

   @Override
   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(Object object) {
      if (null == object) {
         throw new sprkyja();
      }

      try {
         return this.spr_u25D0__u251F_/* $VF was: spr◐┟ */(object) >= 0;
      } catch (RuntimeException runtimeexception) {
         throw new IllegalStateException();
      }
   }

   public void spr_u2557__u251F_/* $VF was: spr╗┟ */(int i, Object object) {
      if (i >= 0 && i < this.size()) {
         this.spr_u201D_[i].spr_u2031_ = object;
      } else {
         throw new sprawja(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007_\nT\u0016\u0011\u0001D\u001a\u0011\u0001WNC\u000f_\tT"));
      }
   }

   public sprvz spr_u2519__u251F_/* $VF was: spr┙┟ */() {
      return new sprqaka(this);
   }

   public spragp(Comparator comparator, int i) {
      if (i < 0) {
         throw new sprawja(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"212\":5*"));
      }

      spragp spragp;
      if (i == 0) {
         spragp = this;
         this.spr_u2031_ = 0;
      } else {
         spragp = this;
         this.spr_u2031_ = 16;
      }

      spragp.spr_u2018_ = comparator;
      this.spr_u2583__u251F_/* $VF was: spr▃┟ */(i, true);
   }

   @Override
   public int size() {
      return this.spr_u2026_;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (null == sprvvja) {
         throw new sprkyja();
      }

      if (i < 0) {
         throw new sprawja();
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprquha(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fC\u001cP\u0017\u0011\u0007BN\\\u001b]\u001aXCU\u0007\\\u000b_\u001dX\u0001_\u000f]"));
      }

      if (i >= sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         throw new sprkyja(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("23! *\b=%69s( a436 '$!a')2/s.!a60& ?a'.s !328}\r6/45;"));
      }

      if (this.size() > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i) {
         throw new sprkyja(
            sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u007f\u0001ENT\u0000^\u001bV\u0006\u0011\u001dA\u000fR\u000b\u0011\u0007_NP\u001cC\u000fHNW\u001c^\u0003\u0011\u000fC\u001cP\u0017x\u0000U\u000bINE\u0001\u0011\u000b_\n\u0011\u0001WNP\u001cC\u000fH"
            )
         );
      }

      spryra iterator = this.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
      int j = i;

      for (; iterator.hasNext(); j++) {
         sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(iterator.spr_u2476__u2019_/* $VF was: spr⑶’ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(), j);
      }
   }

   @Override
   public void spr_u257A__u00AC_/* $VF was: spr╺¬ */(Object object, Object object1) {
      if (object == null) {
         throw new sprkyja();
      }

      if (this.spr_u232B__u00A9_/* $VF was: spr⌫© */()) {
         throw new sprmmia(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012<3'$7\r:2'a:2s\u00136 7a\u001c/?8}"));
      }

      if (this.spr_u25D0__u251F_/* $VF was: spr◐┟ */(object) < 0 && this.spr_u233E__u00A9_/* $VF was: spr⌾© */()) {
         throw new sprmmia(
            sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "z\u000bHN_\u0001ENW\u0001D\u0000UNP\u0000UNb\u0001C\u001aT\n}\u0007B\u001a\u0011\u0007BNW\u0007I\u000bUNB\u0007K\u000b\u001f"
            )
         );
      }

      this.spr_u251A__u251F_/* $VF was: spr┚┟ */(object, object1, true);
   }

   @Override
   public sprww spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new sprweka(this);
   }

   @Override
   public Object spr_u2447__u00A9_/* $VF was: spr⑇© */(Object object) {
      if (object == null) {
         throw new sprkyja();
      } else {
         return this.spr_u201C__u251F_/* $VF was: spr“┟ */(object);
      }
   }

   public void spr_u00A7__u250D_/* $VF was: spr§┍ */() {
      if (this.size() == 0) {
         this.spr_u2446__u2527_/* $VF was: spr⑆┧ */(this.spr_u2031_, false);
      } else {
         this.spr_u2446__u2527_/* $VF was: spr⑆┧ */(this.size(), true);
      }
   }

   public spragp() {
      this(null, 16);
   }

   @Override
   public void clear() {
      this.spr_u2031_ = 16;
      this.spr_u201D_ = spr_u203C__u251F_/* $VF was: spr‼┟ */(this.spr_u2031_);
      this.spr_u2026_ = 0;
      this.spr_u203C_++;
   }

   @Override
   public void spr_u2545__u00AC_/* $VF was: spr╅¬ */(Object object, Object object1) {
      this.spr_u251A__u251F_/* $VF was: spr┚┟ */(object, object1, false);
   }

   public int spr_u232D__u2507_/* $VF was: spr⌭┇ */() {
      return this.spr_u201D_.length;
   }

   public static spragp spr_u2019__u251F_/* $VF was: spr’┟ */(spragp spragp) {
      if (spragp == null) {
         throw new sprkyja(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003226a?( 5s( a=4?-}"));
      } else {
         return new sprceka(spragp);
      }
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public Object spr_u253C__u250D_/* $VF was: spr┼┍ */(int i) {
      if (i >= 0 && i < this.size()) {
         return this.spr_u201D_[i].spr_u2031_;
      } else {
         throw new sprawja(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007_\nT\u0016\u0011\u0001D\u001a\u0011\u0001WNC\u000f_\tT"));
      }
   }

   public boolean spr_u2543__u2525_/* $VF was: spr╃┥ */(Object object) {
      return this.spr_u3020__u2526_/* $VF was: spr〠┦ */(object) >= 0;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public spragp(int i) {
      this(null, i);
   }

   public void spr_u233E__u2507_/* $VF was: spr⌾┇ */(int i) {
      int j = this.spr_u201D_.length;
      if (this.spr_u2026_ > i) {
         throw new sprawja(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rP\u001eP\rX\u001aHNE\u0001^NB\u0003P\u0002]"));
      }

      if (i == 0) {
         sprpwja[] asprpwja2 = spr_u203C__u251F_/* $VF was: spr‼┟ */(this.spr_u2031_);
         spr_u2156__u251F_/* $VF was: spr⅖┟ */(this.spr_u201D_, 0, asprpwja2, 0, this.spr_u2026_);
         this.spr_u201D_ = asprpwja2;
      } else if (i > this.spr_u2026_) {
         sprpwja[] asprpwja1;
         sprpwja[] asprpwja3 = asprpwja1 = spr_u203C__u251F_/* $VF was: spr‼┟ */(i);
         spr_u2156__u251F_/* $VF was: spr⅖┟ */(this.spr_u201D_, 0, asprpwja1, 0, this.spr_u2026_);
         this.spr_u201D_ = asprpwja3;
      } else {
         if (i > j) {
            sprpwja[] asprpwja;
            sprpwja[] asprpwja4 = asprpwja = spr_u203C__u251F_/* $VF was: spr‼┟ */(i);
            spr_u2156__u251F_/* $VF was: spr⅖┟ */(this.spr_u201D_, 0, asprpwja, 0, j);
            this.spr_u201D_ = asprpwja4;
         }
      }
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public Object spr_u2153__u2326_/* $VF was: spr⅓⌦ */(int i) {
      if (i >= 0 && i < this.size()) {
         return this.spr_u201D_[i].spr_u203C_;
      } else {
         throw new sprawja(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("(=%69s.&5s.5a! =&6"));
      }
   }

   private static boolean spr_u2476__u251F_/* $VF was: spr⑶┟ */(int i, int j, int k) {
      return i < j && i + k > j || j < i && j + k > i;
   }

   public static void spr_u2156__u251F_/* $VF was: spr⅖┟ */(sprpwja[] asprpwja, int i, sprpwja[] asprpwja1, int j, int k) {
      sprpwja[] asprpwja2;
      if (asprpwja == asprpwja1 && spr_u2476__u251F_/* $VF was: spr⑶┟ */(i, j, k)) {
         sprpwja[] asprpwja3 = new sprpwja[k];
         boolean flag = true;
         asprpwja2 = asprpwja3;
         System.arraycopy(asprpwja, i, asprpwja2, 0, k);
         i = 0;
      } else {
         asprpwja2 = asprpwja;
      }

      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = j + l;
         sprpwja sprpwja = asprpwja2[i + l].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         l++;
         asprpwja1[j1] = sprpwja;
      }
   }

   public spragp(sprmy sprmy, Comparator comparator) {
      if (sprmy == null) {
         throw new sprkyja(sprknb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nX\rE\u0007^\u0000P\u001cH"));
      }

      this.spr_u2583__u251F_/* $VF was: spr▃┟ */(sprmy.size(), true);
      this.spr_u2018_ = comparator;
      spryra spryrax = sprmy.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (spryrax.hasNext()) {
         Object object = spryrax.spr_u2447_/* $VF was: spr⑇ */();
         spryrax = spryrax;
         this.spr_u2545__u00AC_/* $VF was: spr╅¬ */(object, spryrax.spr_u2540_/* $VF was: spr╀ */());
      }
   }

   public int spr_u3020__u2526_/* $VF was: spr〠┦ */(Object object) {
      if (this.spr_u2026_ == 0) {
         return -1;
      }

      int i;
      for (int j = i = 0; j < this.spr_u2026_; j = ++i) {
         sprpwja sprpwja = this.spr_u201D_[i].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(object, sprpwja.spr_u2031_)) {
            return i;
         }
      }

      return -1;
   }

   public int spr_u2591__u251F_/* $VF was: spr░┟ */(Object object) {
      if (null == object) {
         throw new sprkyja();
      }

      int i = 0;

      try {
         i = this.spr_u25D0__u251F_/* $VF was: spr◐┟ */(object);
      } catch (RuntimeException runtimeexception) {
         throw new spreica();
      }

      return i | i >> 31;
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      int i;
      if ((i = this.spr_u2591__u251F_/* $VF was: spr░┟ */(object)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
      }
   }

   @Override
   public spryra spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return new spraaka(this, 2);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      sprpwja[] asprpwja = this.spr_u201D_;
      int j = this.size();
      if (i >= 0 && i < j) {
         spragp spragp;
         if (i != j - 1) {
            spragp = this;
            spr_u2156__u251F_/* $VF was: spr⅖┟ */(asprpwja, i + 1, asprpwja, i, j - 1 - i);
         } else {
            asprpwja[i].spr_u203C_ = null;
            asprpwja[i].spr_u2031_ = null;
            spragp = this;
         }

         spragp.spr_u2026_--;
         this.spr_u203C_++;
      } else {
         throw new sprawja(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("(=%69s.&5s.5a! =&6"));
      }
   }

   public static sprpwja[] spr_u203C__u251F_/* $VF was: spr‼┟ */(int i) {
      sprpwja[] asprpwja1 = new sprpwja[i];
      boolean flag = true;
      sprpwja[] asprpwja = asprpwja1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         sprpwja sprpwja = new sprpwja();
         j++;
         asprpwja[l] = sprpwja;
      }

      return asprpwja;
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   @Override
   public sprww spr_u257C__u00AC_/* $VF was: spr╼¬ */() {
      return new sprqaka(this);
   }

   public spragp(Comparator comparator) {
      this.spr_u2018_ = comparator;
      this.spr_u2583__u251F_/* $VF was: spr▃┟ */(16, true);
   }

   public boolean spr_u215F__u00AC_/* $VF was: spr⅟¬ */(Object object) {
      if (null == object) {
         throw new sprkyja();
      }

      try {
         return this.spr_u2444__u00A9_/* $VF was: spr⑄© */(object);
      } catch (RuntimeException runtimeexception) {
         throw new IllegalStateException();
      }
   }

   public sprvz spr_u2517__u251F_/* $VF was: spr┗┟ */() {
      return new sprweka(this);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      spragp spragp = new spragp(this, this.spr_u2018_);
      spragp.spr_u203C_ = this.spr_u203C_;
      return spragp;
   }

   public spragp(sprmy sprmy) {
      this(sprmy, null);
   }

   public static int spr_u2121__u2526_(spragp arg0) {
      return arg0.spr_u203C_;
   }

   private void spr_u2502__u251F_(sprvvja destination, int index, int mode) {
      if (destination == null) {
         throw new sprkyja("arr");
      }
      if (index < 0 || index + this.size() > destination.spr_u2030__u244A__uFEFF__u2014_()) {
         throw new sprawja("i");
      }
      sprtca iterator = new spraaka(this, mode);
      while (iterator.hasNext()) {
         destination.spr_u253A__u2449__uFEFF__u2014_(iterator.next(), index++);
      }
   }

   public static /* synthetic */ void spr_u222E__u2527_(spragp arg0, sprvvja arg1, int arg2, int arg3) {
        arg0.spr_u2502__u251F_(arg1, arg2, arg3);
    }


    public static  sprpwja[] spr_u252D__u251F_(spragp arg0) {
        return arg0.spr_u201D_;
    }
}
