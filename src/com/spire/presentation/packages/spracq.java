package com.spire.presentation.packages;


import com.spire.presentation.packages.sprayp;
import com.spire.presentation.packages.sprbme;
import com.spire.presentation.packages.sprfjq;
import com.spire.presentation.packages.sprigq;
import com.spire.presentation.packages.sprlhs;
import com.spire.presentation.packages.sprpbq;
import java.io.ObjectStreamException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;
import java.util.Map.Entry;

public final class spracq<K, V> extends AbstractMap<K, V> implements Serializable {
   public static final boolean spr_u2020_ = !spracq.class.desiredAssertionStatus();

   private static final Comparator<Comparable> spr_u2019_ = new sprayp();
   public final sprpbq<K, V> spr_u00B6_;
   private sprfjq spr_u201C_;
   public int spr_u2018_;
   public sprpbq<K, V> spr_u2026_;
   public Comparator<? super K> spr_u203C_;
   private sprigq spr_u201D_;
   public int spr_u2031_ ;

   public sprpbq<K, V> spr_u2440__u2532_/* $VF was: spr⑀┲ */(Object object) {
      try {
         return object != null ? this.spr_u00AE__u2532_/* $VF was: spr®┲ */((K)object, false) : null;
      } catch (ClassCastException classcastexception) {
         return null;
      }
   }

   @Override
   public V get(java.lang.Object arg0) {
      com.spire.presentation.packages.sprpbq recoveredValue0 = ((com.spire.presentation.packages.spracq)(this)).spr_u2440__u2532_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprpbq recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return (V)((java.lang.Object)(null));
      } else {
         java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u2018_;
         return (V)((java.lang.Object)(recoveredValue2));
      }
   }

   @Override
   public void clear() {
      this.spr_u2026_ = null;
      this.spr_u2031_ = 0;
      this.spr_u2018_++;
      this.spr_u00B6_.spr_u201D_ = this.spr_u00B6_.spr_u2020_ = this.spr_u00B6_;
   }

   public void spr_u06E9__u2531_/* $VF was: spr۩┱ */(sprpbq<K, V> sprpbq, boolean i) {
      if (i) {
         sprpbq.spr_u2020_.spr_u201D_ = sprpbq.spr_u201D_;
         sprpbq.spr_u201D_.spr_u2020_ = sprpbq.spr_u2020_;
      }

      sprpbq sprpbqx = sprpbq.spr_u00B6_;
      sprpbq sprpbqxx = sprpbq.spr_u203C_;
      sprpbq sprpbqxxx = sprpbq.spr_u2026_;
      if (sprpbqx != null && sprpbqxx != null) {
         sprpbq sprpbqxxxx = sprpbqx.spr_u201C_ > sprpbqxx.spr_u201C_ ? sprpbqx.spr_u2444__u2506_/* $VF was: spr⑄┆ */() : sprpbqxx.spr_u254B__u2532_/* $VF was: spr╋┲ */();
         this.spr_u06E9__u2531_/* $VF was: spr۩┱ */(sprpbqxxxx, false);
         int j = 0;
         sprpbqx = sprpbq.spr_u00B6_;
         if (sprpbq.spr_u00B6_ != null) {
            j = sprpbqx.spr_u201C_;
            (sprpbqxxxx.spr_u00B6_ = sprpbqx).spr_u2026_ = sprpbqxxxx;
            sprpbq.spr_u00B6_ = null;
         }

         int k = 0;
         sprpbqxx = sprpbq.spr_u203C_;
         if (sprpbq.spr_u203C_ != null) {
            k = sprpbqxx.spr_u201C_;
            (sprpbqxxxx.spr_u203C_ = sprpbqxx).spr_u2026_ = sprpbqxxxx;
            sprpbq.spr_u203C_ = null;
         }

         sprpbqxxxx.spr_u201C_ = Math.max(j, k) + 1;
         this.spr_u2018__u2531_/* $VF was: spr‘┱ */(sprpbq, sprpbqxxxx);
      } else {
         spracq spracq;
         if (sprpbqx != null) {
            spracq = this;
            this.spr_u2018__u2531_/* $VF was: spr‘┱ */(sprpbq, sprpbqx);
            sprpbq.spr_u00B6_ = null;
         } else if (sprpbqxx != null) {
            this.spr_u2018__u2531_/* $VF was: spr‘┱ */(sprpbq, sprpbqxx);
            spracq = this;
            sprpbq.spr_u203C_ = null;
         } else {
            this.spr_u2018__u2531_/* $VF was: spr‘┱ */(sprpbq, null);
            spracq = this;
         }

         spracq.spr_u2159__u2533_/* $VF was: spr⅙┳ */(sprpbqxxx, false);
         this.spr_u2031_--;
         this.spr_u2018_++;
      }
   }

   @Override
   public V remove(java.lang.Object arg0) {
      com.spire.presentation.packages.sprpbq recoveredValue0 = ((com.spire.presentation.packages.spracq)(this)).spr_u2583__u2532_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprpbq recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return (V)((java.lang.Object)(null));
      } else {
         java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u2018_;
         return (V)((java.lang.Object)(recoveredValue2));
      }
   }

   @Override
   public int size() {
      return this.spr_u2031_;
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      sprigq sprigq = this.spr_u201D_;
      return this.spr_u201D_ != null ? sprigq : (this.spr_u201D_ = new sprigq(this));
   }

   @Override
   public V put(K object, V object1) {
      if (object == null) {
         throw new NullPointerException(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\n3OwRj\u0001?\u0003&"));
      }

      sprpbq sprpbq = this.spr_u00AE__u2532_/* $VF was: spr®┲ */((K)object, true);
      Object object2 = sprpbq.spr_u2018_;
      sprpbq.spr_u2018_ = (V)object1;
      return (V)object2;
   }

   

   @Override
   public boolean containsKey(Object object) {
      return this.spr_u2440__u2532_/* $VF was: spr⑀┲ */(object) != null;
   }

   

   @Override
   public Set<K> keySet() {
      sprfjq sprfjq = this.spr_u201C_;
      return this.spr_u201C_ != null ? sprfjq : (this.spr_u201C_ = new sprfjq(this));
   }

   public sprpbq<K, V> spr_u2583__u2532_/* $VF was: spr▃┲ */(Object object) {
      sprpbq sprpbq;
      if ((sprpbq = this.spr_u2440__u2532_/* $VF was: spr⑀┲ */(object)) != null) {
         this.spr_u06E9__u2531_/* $VF was: spr۩┱ */(sprpbq, true);
      }

      return sprpbq;
   }

   public com.spire.presentation.packages.sprpbq<K, V> spr_u00AE__u2532_(K arg0, boolean arg1) {
      java.util.Comparator recoveredValue0 = ((com.spire.presentation.packages.spracq)(this)).spr_u203C_;
      java.util.Comparator recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprpbq recoveredValue2 = ((com.spire.presentation.packages.spracq)(this)).spr_u2026_;
      com.spire.presentation.packages.sprpbq recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      if (recoveredValue3 == null) {
         if (!((arg1 ? 1 : 0) != 0)) {
            return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
         }
         com.spire.presentation.packages.sprpbq recoveredValue5 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprpbq recoveredValue6 = recoveredValue5;
         if (recoveredValue3 != null) {
            com.spire.presentation.packages.sprpbq recoveredValue9 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue3), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue6), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue6)).spr_u2020_)));
            com.spire.presentation.packages.sprpbq recoveredValue10 = recoveredValue9;
            if (recoveredValue4 >= 0) {
               ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u203C_ = recoveredValue10;
               this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue3), (boolean)(((1 & 1) != 0)));
               int recoveredValue11 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
               int recoveredValue12 = (recoveredValue11 + 1);
               ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue12;
               int recoveredValue13 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
               int recoveredValue14 = (recoveredValue13 + 1);
               ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue14;
               return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue10));
            } else {
               ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u00B6_ = recoveredValue10;
               this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue3), (boolean)(((1 & 1) != 0)));
               int recoveredValue15 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
               int recoveredValue16 = (recoveredValue15 + 1);
               ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue16;
               int recoveredValue17 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
               int recoveredValue18 = (recoveredValue17 + 1);
               ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue18;
               return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue10));
            }
         } else {
            java.util.Comparator recoveredValue19 = com.spire.presentation.packages.spracq.spr_u2019_;
            if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue19))) {
               com.spire.presentation.packages.sprpbq recoveredValue22 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue3), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue6), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue6)).spr_u2020_)));
               com.spire.presentation.packages.sprpbq recoveredValue23 = recoveredValue22;
               ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue23;
               int recoveredValue24 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
               int recoveredValue25 = (recoveredValue24 + 1);
               ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue25;
               int recoveredValue26 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
               int recoveredValue27 = (recoveredValue26 + 1);
               ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue27;
               return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue23));
            } else {
               boolean recoveredValue28 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
               if (!((recoveredValue28 ? 1 : 0) != 0)) {
                  java.lang.ClassCastException recoveredValue39 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                  throw recoveredValue39;
               }
               com.spire.presentation.packages.sprpbq recoveredValue42 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue3), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue6), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue6)).spr_u2020_)));
               com.spire.presentation.packages.sprpbq recoveredValue43 = recoveredValue42;
               ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue43;
               int recoveredValue44 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
               int recoveredValue45 = (recoveredValue44 + 1);
               ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue45;
               int recoveredValue46 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
               int recoveredValue47 = (recoveredValue46 + 1);
               ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue47;
               return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue43));
            }
         }
      } else {
         java.util.Comparator recoveredValue48 = com.spire.presentation.packages.spracq.spr_u2019_;
         if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue48))) {
            java.lang.Object recoveredValue49 = null;
            com.spire.presentation.packages.sprpbq recoveredValue50 = (com.spire.presentation.packages.sprpbq)(recoveredValue3);
            int recoveredValue51 = (int)(recoveredValue4);
            java.lang.Comparable recoveredValue52 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue49));
            looprecoveredValue53: while (true) {
               if (recoveredValue52 == null) {
                  java.lang.Object recoveredValue54 = ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u2031_;
                  int recoveredValue55 = ((java.util.Comparator)(recoveredValue1)).compare((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue54));
                  int recoveredValue56 = recoveredValue55;
                  if (!(recoveredValue56 != 0)) {
                     return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue50));
                  }
                  if (recoveredValue56 >= 0) {
                     com.spire.presentation.packages.sprpbq recoveredValue57 = ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u203C_;
                     com.spire.presentation.packages.sprpbq recoveredValue58 = recoveredValue57;
                     if (recoveredValue58 != null) {
                        com.spire.presentation.packages.sprpbq recoveredValue59 = recoveredValue58;
                        com.spire.presentation.packages.sprpbq recoveredValue60 = (com.spire.presentation.packages.sprpbq)(recoveredValue59);
                        int recoveredValue61 = (int)(recoveredValue56);
                        java.lang.Comparable recoveredValue62 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue49));
                        recoveredValue50 = recoveredValue60;
                        recoveredValue51 = recoveredValue61;
                        recoveredValue52 = recoveredValue62;
                        continue looprecoveredValue53;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
                        }
                        com.spire.presentation.packages.sprpbq recoveredValue63 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprpbq recoveredValue64 = recoveredValue63;
                        if (recoveredValue50 != null) {
                           com.spire.presentation.packages.sprpbq recoveredValue67 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue64), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue64)).spr_u2020_)));
                           com.spire.presentation.packages.sprpbq recoveredValue68 = recoveredValue67;
                           if (recoveredValue56 >= 0) {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u203C_ = recoveredValue68;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                              int recoveredValue69 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue70 = (recoveredValue69 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue70;
                              int recoveredValue71 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue72 = (recoveredValue71 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue72;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue68));
                           } else {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u00B6_ = recoveredValue68;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                              int recoveredValue73 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue74 = (recoveredValue73 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue74;
                              int recoveredValue75 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue76 = (recoveredValue75 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue76;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue68));
                           }
                        } else {
                           java.util.Comparator recoveredValue77 = com.spire.presentation.packages.spracq.spr_u2019_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue77))) {
                              com.spire.presentation.packages.sprpbq recoveredValue80 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue64), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue64)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue81 = recoveredValue80;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue81;
                              int recoveredValue82 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue83 = (recoveredValue82 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue83;
                              int recoveredValue84 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue85 = (recoveredValue84 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue85;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue81));
                           } else {
                              boolean recoveredValue86 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue86 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue97 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                                 throw recoveredValue97;
                              }
                              com.spire.presentation.packages.sprpbq recoveredValue100 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue64), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue64)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue101 = recoveredValue100;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue101;
                              int recoveredValue102 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue103 = (recoveredValue102 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue103;
                              int recoveredValue104 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue105 = (recoveredValue104 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue105;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue101));
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprpbq recoveredValue106 = ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u00B6_;
                     com.spire.presentation.packages.sprpbq recoveredValue107 = recoveredValue106;
                     if (recoveredValue107 != null) {
                        com.spire.presentation.packages.sprpbq recoveredValue108 = recoveredValue107;
                        com.spire.presentation.packages.sprpbq recoveredValue109 = (com.spire.presentation.packages.sprpbq)(recoveredValue108);
                        int recoveredValue110 = (int)(recoveredValue56);
                        java.lang.Comparable recoveredValue111 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue49));
                        recoveredValue50 = recoveredValue109;
                        recoveredValue51 = recoveredValue110;
                        recoveredValue52 = recoveredValue111;
                        continue looprecoveredValue53;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
                        }
                        com.spire.presentation.packages.sprpbq recoveredValue112 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprpbq recoveredValue113 = recoveredValue112;
                        if (recoveredValue50 != null) {
                           com.spire.presentation.packages.sprpbq recoveredValue116 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue113), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue113)).spr_u2020_)));
                           com.spire.presentation.packages.sprpbq recoveredValue117 = recoveredValue116;
                           if (recoveredValue56 >= 0) {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u203C_ = recoveredValue117;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                              int recoveredValue118 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue119 = (recoveredValue118 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue119;
                              int recoveredValue120 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue121 = (recoveredValue120 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue121;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue117));
                           } else {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u00B6_ = recoveredValue117;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                              int recoveredValue122 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue123 = (recoveredValue122 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue123;
                              int recoveredValue124 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue125 = (recoveredValue124 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue125;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue117));
                           }
                        } else {
                           java.util.Comparator recoveredValue126 = com.spire.presentation.packages.spracq.spr_u2019_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue126))) {
                              com.spire.presentation.packages.sprpbq recoveredValue129 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue113), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue113)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue130 = recoveredValue129;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue130;
                              int recoveredValue131 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue132 = (recoveredValue131 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue132;
                              int recoveredValue133 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue134 = (recoveredValue133 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue134;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue130));
                           } else {
                              boolean recoveredValue135 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue135 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue146 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                                 throw recoveredValue146;
                              }
                              com.spire.presentation.packages.sprpbq recoveredValue149 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue113), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue113)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue150 = recoveredValue149;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue150;
                              int recoveredValue151 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue152 = (recoveredValue151 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue152;
                              int recoveredValue153 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue154 = (recoveredValue153 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue154;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue150));
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue155 = ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u2031_;
                  int recoveredValue156 = ((java.lang.Comparable)(recoveredValue49)).compareTo((java.lang.Object)(recoveredValue155));
                  int recoveredValue157 = recoveredValue156;
                  if (!(recoveredValue157 != 0)) {
                     return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue50));
                  }
                  if (recoveredValue157 >= 0) {
                     com.spire.presentation.packages.sprpbq recoveredValue158 = ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u203C_;
                     com.spire.presentation.packages.sprpbq recoveredValue159 = recoveredValue158;
                     if (recoveredValue159 != null) {
                        com.spire.presentation.packages.sprpbq recoveredValue160 = recoveredValue159;
                        com.spire.presentation.packages.sprpbq recoveredValue161 = (com.spire.presentation.packages.sprpbq)(recoveredValue160);
                        int recoveredValue162 = (int)(recoveredValue157);
                        java.lang.Comparable recoveredValue163 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue49));
                        recoveredValue50 = recoveredValue161;
                        recoveredValue51 = recoveredValue162;
                        recoveredValue52 = recoveredValue163;
                        continue looprecoveredValue53;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
                        }
                        com.spire.presentation.packages.sprpbq recoveredValue164 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprpbq recoveredValue165 = recoveredValue164;
                        if (recoveredValue50 != null) {
                           com.spire.presentation.packages.sprpbq recoveredValue168 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue165), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue165)).spr_u2020_)));
                           com.spire.presentation.packages.sprpbq recoveredValue169 = recoveredValue168;
                           if (recoveredValue157 >= 0) {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u203C_ = recoveredValue169;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                              int recoveredValue170 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue171 = (recoveredValue170 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue171;
                              int recoveredValue172 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue173 = (recoveredValue172 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue173;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue169));
                           } else {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u00B6_ = recoveredValue169;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                              int recoveredValue174 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue175 = (recoveredValue174 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue175;
                              int recoveredValue176 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue177 = (recoveredValue176 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue177;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue169));
                           }
                        } else {
                           java.util.Comparator recoveredValue178 = com.spire.presentation.packages.spracq.spr_u2019_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue178))) {
                              com.spire.presentation.packages.sprpbq recoveredValue181 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue165), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue165)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue182 = recoveredValue181;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue182;
                              int recoveredValue183 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue184 = (recoveredValue183 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue184;
                              int recoveredValue185 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue186 = (recoveredValue185 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue186;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue182));
                           } else {
                              boolean recoveredValue187 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue187 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue198 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                                 throw recoveredValue198;
                              }
                              com.spire.presentation.packages.sprpbq recoveredValue201 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue165), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue165)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue202 = recoveredValue201;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue202;
                              int recoveredValue203 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue204 = (recoveredValue203 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue204;
                              int recoveredValue205 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue206 = (recoveredValue205 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue206;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue202));
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprpbq recoveredValue207 = ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u00B6_;
                     com.spire.presentation.packages.sprpbq recoveredValue208 = recoveredValue207;
                     if (recoveredValue208 != null) {
                        com.spire.presentation.packages.sprpbq recoveredValue209 = recoveredValue208;
                        com.spire.presentation.packages.sprpbq recoveredValue210 = (com.spire.presentation.packages.sprpbq)(recoveredValue209);
                        int recoveredValue211 = (int)(recoveredValue157);
                        java.lang.Comparable recoveredValue212 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue49));
                        recoveredValue50 = recoveredValue210;
                        recoveredValue51 = recoveredValue211;
                        recoveredValue52 = recoveredValue212;
                        continue looprecoveredValue53;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
                        }
                        com.spire.presentation.packages.sprpbq recoveredValue213 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprpbq recoveredValue214 = recoveredValue213;
                        if (recoveredValue50 != null) {
                           com.spire.presentation.packages.sprpbq recoveredValue217 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue214), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue214)).spr_u2020_)));
                           com.spire.presentation.packages.sprpbq recoveredValue218 = recoveredValue217;
                           if (recoveredValue157 >= 0) {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u203C_ = recoveredValue218;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                              int recoveredValue219 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue220 = (recoveredValue219 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue220;
                              int recoveredValue221 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue222 = (recoveredValue221 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue222;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue218));
                           } else {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue50)).spr_u00B6_ = recoveredValue218;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue50), (boolean)(((1 & 1) != 0)));
                              int recoveredValue223 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue224 = (recoveredValue223 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue224;
                              int recoveredValue225 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue226 = (recoveredValue225 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue226;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue218));
                           }
                        } else {
                           java.util.Comparator recoveredValue227 = com.spire.presentation.packages.spracq.spr_u2019_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue227))) {
                              com.spire.presentation.packages.sprpbq recoveredValue230 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue214), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue214)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue231 = recoveredValue230;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue231;
                              int recoveredValue232 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue233 = (recoveredValue232 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue233;
                              int recoveredValue234 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue235 = (recoveredValue234 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue235;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue231));
                           } else {
                              boolean recoveredValue236 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue236 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue247 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                                 throw recoveredValue247;
                              }
                              com.spire.presentation.packages.sprpbq recoveredValue250 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue50), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue214), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue214)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue251 = recoveredValue250;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue251;
                              int recoveredValue252 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue253 = (recoveredValue252 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue253;
                              int recoveredValue254 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue255 = (recoveredValue254 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue255;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue251));
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Comparable recoveredValue256 = (java.lang.Comparable)((java.lang.Object)(arg0));
            java.lang.Comparable recoveredValue257 = recoveredValue256;
            com.spire.presentation.packages.sprpbq recoveredValue258 = (com.spire.presentation.packages.sprpbq)(recoveredValue3);
            int recoveredValue259 = (int)(recoveredValue4);
            java.lang.Comparable recoveredValue260 = (java.lang.Comparable)(recoveredValue257);
            looprecoveredValue261: while (true) {
               if (recoveredValue260 == null) {
                  java.lang.Object recoveredValue262 = ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u2031_;
                  int recoveredValue263 = ((java.util.Comparator)(recoveredValue1)).compare((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue262));
                  int recoveredValue264 = recoveredValue263;
                  if (!(recoveredValue264 != 0)) {
                     return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue258));
                  }
                  if (recoveredValue264 >= 0) {
                     com.spire.presentation.packages.sprpbq recoveredValue265 = ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u203C_;
                     com.spire.presentation.packages.sprpbq recoveredValue266 = recoveredValue265;
                     if (recoveredValue266 != null) {
                        com.spire.presentation.packages.sprpbq recoveredValue267 = recoveredValue266;
                        com.spire.presentation.packages.sprpbq recoveredValue268 = (com.spire.presentation.packages.sprpbq)(recoveredValue267);
                        int recoveredValue269 = (int)(recoveredValue264);
                        java.lang.Comparable recoveredValue270 = (java.lang.Comparable)(recoveredValue257);
                        recoveredValue258 = recoveredValue268;
                        recoveredValue259 = recoveredValue269;
                        recoveredValue260 = recoveredValue270;
                        continue looprecoveredValue261;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
                        }
                        com.spire.presentation.packages.sprpbq recoveredValue271 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprpbq recoveredValue272 = recoveredValue271;
                        if (recoveredValue258 != null) {
                           com.spire.presentation.packages.sprpbq recoveredValue275 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue272), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue272)).spr_u2020_)));
                           com.spire.presentation.packages.sprpbq recoveredValue276 = recoveredValue275;
                           if (recoveredValue264 >= 0) {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u203C_ = recoveredValue276;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue258), (boolean)(((1 & 1) != 0)));
                              int recoveredValue277 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue278 = (recoveredValue277 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue278;
                              int recoveredValue279 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue280 = (recoveredValue279 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue280;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue276));
                           } else {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u00B6_ = recoveredValue276;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue258), (boolean)(((1 & 1) != 0)));
                              int recoveredValue281 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue282 = (recoveredValue281 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue282;
                              int recoveredValue283 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue284 = (recoveredValue283 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue284;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue276));
                           }
                        } else {
                           java.util.Comparator recoveredValue285 = com.spire.presentation.packages.spracq.spr_u2019_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue285))) {
                              com.spire.presentation.packages.sprpbq recoveredValue288 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue272), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue272)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue289 = recoveredValue288;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue289;
                              int recoveredValue290 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue291 = (recoveredValue290 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue291;
                              int recoveredValue292 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue293 = (recoveredValue292 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue293;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue289));
                           } else {
                              boolean recoveredValue294 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue294 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue305 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                                 throw recoveredValue305;
                              }
                              com.spire.presentation.packages.sprpbq recoveredValue308 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue272), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue272)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue309 = recoveredValue308;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue309;
                              int recoveredValue310 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue311 = (recoveredValue310 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue311;
                              int recoveredValue312 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue313 = (recoveredValue312 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue313;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue309));
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprpbq recoveredValue314 = ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u00B6_;
                     com.spire.presentation.packages.sprpbq recoveredValue315 = recoveredValue314;
                     if (recoveredValue315 != null) {
                        com.spire.presentation.packages.sprpbq recoveredValue316 = recoveredValue315;
                        com.spire.presentation.packages.sprpbq recoveredValue317 = (com.spire.presentation.packages.sprpbq)(recoveredValue316);
                        int recoveredValue318 = (int)(recoveredValue264);
                        java.lang.Comparable recoveredValue319 = (java.lang.Comparable)(recoveredValue257);
                        recoveredValue258 = recoveredValue317;
                        recoveredValue259 = recoveredValue318;
                        recoveredValue260 = recoveredValue319;
                        continue looprecoveredValue261;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
                        }
                        com.spire.presentation.packages.sprpbq recoveredValue320 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprpbq recoveredValue321 = recoveredValue320;
                        if (recoveredValue258 != null) {
                           com.spire.presentation.packages.sprpbq recoveredValue324 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue321), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue321)).spr_u2020_)));
                           com.spire.presentation.packages.sprpbq recoveredValue325 = recoveredValue324;
                           if (recoveredValue264 >= 0) {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u203C_ = recoveredValue325;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue258), (boolean)(((1 & 1) != 0)));
                              int recoveredValue326 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue327 = (recoveredValue326 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue327;
                              int recoveredValue328 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue329 = (recoveredValue328 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue329;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue325));
                           } else {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u00B6_ = recoveredValue325;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue258), (boolean)(((1 & 1) != 0)));
                              int recoveredValue330 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue331 = (recoveredValue330 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue331;
                              int recoveredValue332 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue333 = (recoveredValue332 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue333;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue325));
                           }
                        } else {
                           java.util.Comparator recoveredValue334 = com.spire.presentation.packages.spracq.spr_u2019_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue334))) {
                              com.spire.presentation.packages.sprpbq recoveredValue337 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue321), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue321)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue338 = recoveredValue337;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue338;
                              int recoveredValue339 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue340 = (recoveredValue339 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue340;
                              int recoveredValue341 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue342 = (recoveredValue341 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue342;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue338));
                           } else {
                              boolean recoveredValue343 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue343 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue354 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                                 throw recoveredValue354;
                              }
                              com.spire.presentation.packages.sprpbq recoveredValue357 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue321), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue321)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue358 = recoveredValue357;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue358;
                              int recoveredValue359 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue360 = (recoveredValue359 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue360;
                              int recoveredValue361 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue362 = (recoveredValue361 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue362;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue358));
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue363 = ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u2031_;
                  int recoveredValue364 = ((java.lang.Comparable)(recoveredValue257)).compareTo((java.lang.Object)(recoveredValue363));
                  int recoveredValue365 = recoveredValue364;
                  if (!(recoveredValue365 != 0)) {
                     return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue258));
                  }
                  if (recoveredValue365 >= 0) {
                     com.spire.presentation.packages.sprpbq recoveredValue366 = ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u203C_;
                     com.spire.presentation.packages.sprpbq recoveredValue367 = recoveredValue366;
                     if (recoveredValue367 != null) {
                        com.spire.presentation.packages.sprpbq recoveredValue368 = recoveredValue367;
                        com.spire.presentation.packages.sprpbq recoveredValue369 = (com.spire.presentation.packages.sprpbq)(recoveredValue368);
                        int recoveredValue370 = (int)(recoveredValue365);
                        java.lang.Comparable recoveredValue371 = (java.lang.Comparable)(recoveredValue257);
                        recoveredValue258 = recoveredValue369;
                        recoveredValue259 = recoveredValue370;
                        recoveredValue260 = recoveredValue371;
                        continue looprecoveredValue261;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
                        }
                        com.spire.presentation.packages.sprpbq recoveredValue372 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprpbq recoveredValue373 = recoveredValue372;
                        if (recoveredValue258 != null) {
                           com.spire.presentation.packages.sprpbq recoveredValue376 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue373), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue373)).spr_u2020_)));
                           com.spire.presentation.packages.sprpbq recoveredValue377 = recoveredValue376;
                           if (recoveredValue365 >= 0) {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u203C_ = recoveredValue377;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue258), (boolean)(((1 & 1) != 0)));
                              int recoveredValue378 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue379 = (recoveredValue378 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue379;
                              int recoveredValue380 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue381 = (recoveredValue380 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue381;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue377));
                           } else {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u00B6_ = recoveredValue377;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue258), (boolean)(((1 & 1) != 0)));
                              int recoveredValue382 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue383 = (recoveredValue382 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue383;
                              int recoveredValue384 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue385 = (recoveredValue384 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue385;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue377));
                           }
                        } else {
                           java.util.Comparator recoveredValue386 = com.spire.presentation.packages.spracq.spr_u2019_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue386))) {
                              com.spire.presentation.packages.sprpbq recoveredValue389 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue373), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue373)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue390 = recoveredValue389;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue390;
                              int recoveredValue391 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue392 = (recoveredValue391 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue392;
                              int recoveredValue393 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue394 = (recoveredValue393 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue394;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue390));
                           } else {
                              boolean recoveredValue395 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue395 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue406 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                                 throw recoveredValue406;
                              }
                              com.spire.presentation.packages.sprpbq recoveredValue409 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue373), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue373)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue410 = recoveredValue409;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue410;
                              int recoveredValue411 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue412 = (recoveredValue411 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue412;
                              int recoveredValue413 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue414 = (recoveredValue413 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue414;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue410));
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprpbq recoveredValue415 = ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u00B6_;
                     com.spire.presentation.packages.sprpbq recoveredValue416 = recoveredValue415;
                     if (recoveredValue416 != null) {
                        com.spire.presentation.packages.sprpbq recoveredValue417 = recoveredValue416;
                        com.spire.presentation.packages.sprpbq recoveredValue418 = (com.spire.presentation.packages.sprpbq)(recoveredValue417);
                        int recoveredValue419 = (int)(recoveredValue365);
                        java.lang.Comparable recoveredValue420 = (java.lang.Comparable)(recoveredValue257);
                        recoveredValue258 = recoveredValue418;
                        recoveredValue259 = recoveredValue419;
                        recoveredValue260 = recoveredValue420;
                        continue looprecoveredValue261;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(null));
                        }
                        com.spire.presentation.packages.sprpbq recoveredValue421 = ((com.spire.presentation.packages.spracq)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprpbq recoveredValue422 = recoveredValue421;
                        if (recoveredValue258 != null) {
                           com.spire.presentation.packages.sprpbq recoveredValue425 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue422), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue422)).spr_u2020_)));
                           com.spire.presentation.packages.sprpbq recoveredValue426 = recoveredValue425;
                           if (recoveredValue365 >= 0) {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u203C_ = recoveredValue426;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue258), (boolean)(((1 & 1) != 0)));
                              int recoveredValue427 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue428 = (recoveredValue427 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue428;
                              int recoveredValue429 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue430 = (recoveredValue429 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue430;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue426));
                           } else {
                              ((com.spire.presentation.packages.sprpbq)(recoveredValue258)).spr_u00B6_ = recoveredValue426;
                              this.spr_u2159__u2533_((com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue258), (boolean)(((1 & 1) != 0)));
                              int recoveredValue431 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue432 = (recoveredValue431 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue432;
                              int recoveredValue433 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue434 = (recoveredValue433 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue434;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue426));
                           }
                        } else {
                           java.util.Comparator recoveredValue435 = com.spire.presentation.packages.spracq.spr_u2019_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue435))) {
                              com.spire.presentation.packages.sprpbq recoveredValue438 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue422), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue422)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue439 = recoveredValue438;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue439;
                              int recoveredValue440 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue441 = (recoveredValue440 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue441;
                              int recoveredValue442 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue443 = (recoveredValue442 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue443;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue439));
                           } else {
                              boolean recoveredValue444 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue444 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue455 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("H\u0010\u001bY\u0006\u0016\u001cY+\u0016\u0005\t\t\u000b\t\u001b\u0004\u001c"))))))))).toString())));
                                 throw recoveredValue455;
                              }
                              com.spire.presentation.packages.sprpbq recoveredValue458 = new com.spire.presentation.packages.sprpbq((com.spire.presentation.packages.sprpbq)(recoveredValue258), (java.lang.Object)(arg0), (com.spire.presentation.packages.sprpbq)(recoveredValue422), (com.spire.presentation.packages.sprpbq)((((com.spire.presentation.packages.sprpbq)(recoveredValue422)).spr_u2020_)));
                              com.spire.presentation.packages.sprpbq recoveredValue459 = recoveredValue458;
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2026_ = recoveredValue459;
                              int recoveredValue460 = ((com.spire.presentation.packages.spracq)(this)).spr_u2031_;
                              int recoveredValue461 = (recoveredValue460 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2031_ = recoveredValue461;
                              int recoveredValue462 = ((com.spire.presentation.packages.spracq)(this)).spr_u2018_;
                              int recoveredValue463 = (recoveredValue462 + 1);
                              ((com.spire.presentation.packages.spracq)(this)).spr_u2018_ = recoveredValue463;
                              return (com.spire.presentation.packages.sprpbq<K, V>)((com.spire.presentation.packages.sprpbq)(recoveredValue459));
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public sprpbq<K, V> spr_u3004__u2532_/* $VF was: spr〄┲ */(Entry<?, ?> entry) {
      sprpbq sprpbq;
      boolean flag = (sprpbq = this.spr_u2440__u2532_/* $VF was: spr⑀┲ */(entry.getKey())) != null && this.spr_u2524__u2534_/* $VF was: spr┤┴ */(sprpbq.spr_u2018_, entry.getValue());
      return flag ? sprpbq : null;
   }

   private void spr_u2018__u2531_(sprpbq<K, V> arg0, sprpbq<K, V> arg1) {
      sprpbq var3 = arg0.spr_u2026_;
      arg0.spr_u2026_ = null;
      if (arg1 != null) {
         arg1.spr_u2026_ = var3;
      }

      if (var3 != null) {
         if (var3.spr_u00B6_ == arg0) {
            var3.spr_u00B6_ = arg1;
         } else {
            assert var3.spr_u203C_ == arg0;

            var3.spr_u203C_ = arg1;
         }
      } else {
         this.spr_u2026_ = arg1;
      }
   }

   private /* synthetic */ void spr_u2159__u2533_(sprpbq<K, V> arg0, boolean arg1) {
        sprpbq sprpbq2;
        sprpbq sprpbq3 = sprpbq2 = arg0;
        while (sprpbq3 != null) {
            int n;
            sprpbq sprpbq4;
            int n2;
            int n3;
            sprpbq sprpbq5;
            sprpbq sprpbq6;
            int n4;
            sprpbq sprpbq7 = sprpbq2;
            sprpbq sprpbq8 = sprpbq7.spr_u00B6_;
            int n5 = sprpbq8 != null ? sprpbq8.spr_u201C_ : 0;
            int n6 = n5 - (n4 = (sprpbq6 = sprpbq7.spr_u203C_) != null ? sprpbq6.spr_u201C_ : 0);
            if (n6 == -2) {
                boolean bl;
                sprpbq sprpbq9 = sprpbq6;
                sprpbq5 = sprpbq9.spr_u00B6_;
                n3 = sprpbq5 != null ? sprpbq5.spr_u201C_ : 0;
                n = n3 - (n2 = (sprpbq4 = sprpbq9.spr_u203C_) != null ? sprpbq4.spr_u201C_ : 0);
                if (n == -1 || n == 0 && !arg1) {
                    this.spr_u2122__u2533_(sprpbq2);
                    bl = arg1;
                } else {
                    assert (n == 1);
                    this.spr_u2510__u2532_(sprpbq6);
                    this.spr_u2122__u2533_(sprpbq2);
                    bl = arg1;
                }
                if (bl) {
                    return;
                }
            } else if (n6 == 2) {
                boolean bl;
                sprpbq sprpbq10 = sprpbq8;
                sprpbq5 = sprpbq10.spr_u00B6_;
                n3 = sprpbq5 != null ? sprpbq5.spr_u201C_ : 0;
                n = n3 - (n2 = (sprpbq4 = sprpbq10.spr_u203C_) != null ? sprpbq4.spr_u201C_ : 0);
                if (n == 1 || n == 0 && !arg1) {
                    this.spr_u2510__u2532_(sprpbq2);
                    bl = arg1;
                } else {
                    assert (n == -1);
                    this.spr_u2122__u2533_(sprpbq8);
                    this.spr_u2510__u2532_(sprpbq2);
                    bl = arg1;
                }
                if (bl) {
                    return;
                }
            } else if (n6 == 0) {
                sprpbq2.spr_u201C_ = n5 + 1;
                if (arg1) {
                    return;
                }
            } else {
                assert (n6 == -1 || n6 == 1);
                sprpbq2.spr_u201C_ = Math.max(n5, n4) + 1;
                if (!arg1) {
                    return;
                }
            }
            sprpbq3 = sprpbq2.spr_u2026_;
        }
    }

   private boolean spr_u2524__u2534_(java.lang.Object arg0, java.lang.Object arg1) {
      if (((java.lang.Object)(arg0)) == ((java.lang.Object)(arg1))) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == null) {
            return ((0 & 1) != 0);
         } else {
            boolean recoveredValue0 = ((java.lang.Object)(arg0)).equals((java.lang.Object)(arg1));
            if ((recoveredValue0 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private void spr_u2510__u2532_(com.spire.presentation.packages.sprpbq<K, V> arg0) {
      com.spire.presentation.packages.sprpbq recoveredValue0 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u00B6_;
      com.spire.presentation.packages.sprpbq recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprpbq recoveredValue2 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u203C_;
      com.spire.presentation.packages.sprpbq recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpbq recoveredValue4 = ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u00B6_;
      com.spire.presentation.packages.sprpbq recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprpbq recoveredValue6 = ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u203C_;
      com.spire.presentation.packages.sprpbq recoveredValue7 = recoveredValue6;
      ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u00B6_ = recoveredValue6;
      if (recoveredValue7 == null) {
         this.spr_u2018__u2531_((com.spire.presentation.packages.sprpbq<K, V>)(arg0), (com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue1));
         ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u203C_ = arg0;
         ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u2026_ = recoveredValue1;
         if (recoveredValue3 == null) {
            if (recoveredValue7 == null) {
               int recoveredValue8 = java.lang.Math.max((int)(0), (int)(0));
               int recoveredValue9 = (recoveredValue8 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue9;
               int recoveredValue10 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue5 == null) {
                  int recoveredValue11 = java.lang.Math.max((int)(recoveredValue10), (int)(0));
                  int recoveredValue12 = (recoveredValue11 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue12;
                  return;
               } else {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
                  int recoveredValue14 = java.lang.Math.max((int)(recoveredValue10), (int)(recoveredValue13));
                  int recoveredValue15 = (recoveredValue14 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue15;
                  return;
               }
            } else {
               int recoveredValue16 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
               int recoveredValue17 = java.lang.Math.max((int)(0), (int)(recoveredValue16));
               int recoveredValue18 = (recoveredValue17 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue18;
               int recoveredValue19 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue5 == null) {
                  int recoveredValue20 = java.lang.Math.max((int)(recoveredValue19), (int)(0));
                  int recoveredValue21 = (recoveredValue20 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue21;
                  return;
               } else {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
                  int recoveredValue23 = java.lang.Math.max((int)(recoveredValue19), (int)(recoveredValue22));
                  int recoveredValue24 = (recoveredValue23 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue24;
                  return;
               }
            }
         } else {
            int recoveredValue25 = ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_;
            if (recoveredValue7 == null) {
               int recoveredValue26 = java.lang.Math.max((int)(recoveredValue25), (int)(0));
               int recoveredValue27 = (recoveredValue26 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue27;
               int recoveredValue28 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue5 == null) {
                  int recoveredValue29 = java.lang.Math.max((int)(recoveredValue28), (int)(0));
                  int recoveredValue30 = (recoveredValue29 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue30;
                  return;
               } else {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
                  int recoveredValue32 = java.lang.Math.max((int)(recoveredValue28), (int)(recoveredValue31));
                  int recoveredValue33 = (recoveredValue32 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue33;
                  return;
               }
            } else {
               int recoveredValue34 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
               int recoveredValue35 = java.lang.Math.max((int)(recoveredValue25), (int)(recoveredValue34));
               int recoveredValue36 = (recoveredValue35 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue36;
               int recoveredValue37 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue5 == null) {
                  int recoveredValue38 = java.lang.Math.max((int)(recoveredValue37), (int)(0));
                  int recoveredValue39 = (recoveredValue38 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue39;
                  return;
               } else {
                  int recoveredValue40 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
                  int recoveredValue41 = java.lang.Math.max((int)(recoveredValue37), (int)(recoveredValue40));
                  int recoveredValue42 = (recoveredValue41 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue42;
                  return;
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u2026_ = arg0;
         this.spr_u2018__u2531_((com.spire.presentation.packages.sprpbq<K, V>)(arg0), (com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue1));
         ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u203C_ = arg0;
         ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u2026_ = recoveredValue1;
         if (recoveredValue3 == null) {
            if (recoveredValue7 == null) {
               int recoveredValue43 = java.lang.Math.max((int)(0), (int)(0));
               int recoveredValue44 = (recoveredValue43 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue44;
               int recoveredValue45 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue5 == null) {
                  int recoveredValue46 = java.lang.Math.max((int)(recoveredValue45), (int)(0));
                  int recoveredValue47 = (recoveredValue46 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue47;
                  return;
               } else {
                  int recoveredValue48 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
                  int recoveredValue49 = java.lang.Math.max((int)(recoveredValue45), (int)(recoveredValue48));
                  int recoveredValue50 = (recoveredValue49 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue50;
                  return;
               }
            } else {
               int recoveredValue51 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
               int recoveredValue52 = java.lang.Math.max((int)(0), (int)(recoveredValue51));
               int recoveredValue53 = (recoveredValue52 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue53;
               int recoveredValue54 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue5 == null) {
                  int recoveredValue55 = java.lang.Math.max((int)(recoveredValue54), (int)(0));
                  int recoveredValue56 = (recoveredValue55 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue56;
                  return;
               } else {
                  int recoveredValue57 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
                  int recoveredValue58 = java.lang.Math.max((int)(recoveredValue54), (int)(recoveredValue57));
                  int recoveredValue59 = (recoveredValue58 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue59;
                  return;
               }
            }
         } else {
            int recoveredValue60 = ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_;
            if (recoveredValue7 == null) {
               int recoveredValue61 = java.lang.Math.max((int)(recoveredValue60), (int)(0));
               int recoveredValue62 = (recoveredValue61 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue62;
               int recoveredValue63 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue5 == null) {
                  int recoveredValue64 = java.lang.Math.max((int)(recoveredValue63), (int)(0));
                  int recoveredValue65 = (recoveredValue64 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue65;
                  return;
               } else {
                  int recoveredValue66 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
                  int recoveredValue67 = java.lang.Math.max((int)(recoveredValue63), (int)(recoveredValue66));
                  int recoveredValue68 = (recoveredValue67 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue68;
                  return;
               }
            } else {
               int recoveredValue69 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
               int recoveredValue70 = java.lang.Math.max((int)(recoveredValue60), (int)(recoveredValue69));
               int recoveredValue71 = (recoveredValue70 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue71;
               int recoveredValue72 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue5 == null) {
                  int recoveredValue73 = java.lang.Math.max((int)(recoveredValue72), (int)(0));
                  int recoveredValue74 = (recoveredValue73 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue74;
                  return;
               } else {
                  int recoveredValue75 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
                  int recoveredValue76 = java.lang.Math.max((int)(recoveredValue72), (int)(recoveredValue75));
                  int recoveredValue77 = (recoveredValue76 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_ = recoveredValue77;
                  return;
               }
            }
         }
      }
   }

   private void spr_u2122__u2533_(com.spire.presentation.packages.sprpbq<K, V> arg0) {
      com.spire.presentation.packages.sprpbq recoveredValue0 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u00B6_;
      com.spire.presentation.packages.sprpbq recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprpbq recoveredValue2 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u203C_;
      com.spire.presentation.packages.sprpbq recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpbq recoveredValue4 = ((com.spire.presentation.packages.sprpbq)(recoveredValue2)).spr_u00B6_;
      com.spire.presentation.packages.sprpbq recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprpbq recoveredValue6 = ((com.spire.presentation.packages.sprpbq)(recoveredValue2)).spr_u203C_;
      com.spire.presentation.packages.sprpbq recoveredValue7 = recoveredValue6;
      ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u203C_ = recoveredValue5;
      if (recoveredValue5 == null) {
         this.spr_u2018__u2531_((com.spire.presentation.packages.sprpbq<K, V>)(arg0), (com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue3));
         ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u00B6_ = arg0;
         ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u2026_ = recoveredValue3;
         if (recoveredValue1 == null) {
            if (recoveredValue5 == null) {
               int recoveredValue8 = java.lang.Math.max((int)(0), (int)(0));
               int recoveredValue9 = (recoveredValue8 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue9;
               int recoveredValue10 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue7 == null) {
                  int recoveredValue11 = java.lang.Math.max((int)(recoveredValue10), (int)(0));
                  int recoveredValue12 = (recoveredValue11 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue12;
                  return;
               } else {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
                  int recoveredValue14 = java.lang.Math.max((int)(recoveredValue10), (int)(recoveredValue13));
                  int recoveredValue15 = (recoveredValue14 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue15;
                  return;
               }
            } else {
               int recoveredValue16 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
               int recoveredValue17 = java.lang.Math.max((int)(0), (int)(recoveredValue16));
               int recoveredValue18 = (recoveredValue17 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue18;
               int recoveredValue19 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue7 == null) {
                  int recoveredValue20 = java.lang.Math.max((int)(recoveredValue19), (int)(0));
                  int recoveredValue21 = (recoveredValue20 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue21;
                  return;
               } else {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
                  int recoveredValue23 = java.lang.Math.max((int)(recoveredValue19), (int)(recoveredValue22));
                  int recoveredValue24 = (recoveredValue23 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue24;
                  return;
               }
            }
         } else {
            int recoveredValue25 = ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_;
            if (recoveredValue5 == null) {
               int recoveredValue26 = java.lang.Math.max((int)(recoveredValue25), (int)(0));
               int recoveredValue27 = (recoveredValue26 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue27;
               int recoveredValue28 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue7 == null) {
                  int recoveredValue29 = java.lang.Math.max((int)(recoveredValue28), (int)(0));
                  int recoveredValue30 = (recoveredValue29 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue30;
                  return;
               } else {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
                  int recoveredValue32 = java.lang.Math.max((int)(recoveredValue28), (int)(recoveredValue31));
                  int recoveredValue33 = (recoveredValue32 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue33;
                  return;
               }
            } else {
               int recoveredValue34 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
               int recoveredValue35 = java.lang.Math.max((int)(recoveredValue25), (int)(recoveredValue34));
               int recoveredValue36 = (recoveredValue35 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue36;
               int recoveredValue37 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue7 == null) {
                  int recoveredValue38 = java.lang.Math.max((int)(recoveredValue37), (int)(0));
                  int recoveredValue39 = (recoveredValue38 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue39;
                  return;
               } else {
                  int recoveredValue40 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
                  int recoveredValue41 = java.lang.Math.max((int)(recoveredValue37), (int)(recoveredValue40));
                  int recoveredValue42 = (recoveredValue41 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue42;
                  return;
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u2026_ = arg0;
         this.spr_u2018__u2531_((com.spire.presentation.packages.sprpbq<K, V>)(arg0), (com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue3));
         ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u00B6_ = arg0;
         ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u2026_ = recoveredValue3;
         if (recoveredValue1 == null) {
            if (recoveredValue5 == null) {
               int recoveredValue43 = java.lang.Math.max((int)(0), (int)(0));
               int recoveredValue44 = (recoveredValue43 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue44;
               int recoveredValue45 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue7 == null) {
                  int recoveredValue46 = java.lang.Math.max((int)(recoveredValue45), (int)(0));
                  int recoveredValue47 = (recoveredValue46 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue47;
                  return;
               } else {
                  int recoveredValue48 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
                  int recoveredValue49 = java.lang.Math.max((int)(recoveredValue45), (int)(recoveredValue48));
                  int recoveredValue50 = (recoveredValue49 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue50;
                  return;
               }
            } else {
               int recoveredValue51 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
               int recoveredValue52 = java.lang.Math.max((int)(0), (int)(recoveredValue51));
               int recoveredValue53 = (recoveredValue52 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue53;
               int recoveredValue54 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue7 == null) {
                  int recoveredValue55 = java.lang.Math.max((int)(recoveredValue54), (int)(0));
                  int recoveredValue56 = (recoveredValue55 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue56;
                  return;
               } else {
                  int recoveredValue57 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
                  int recoveredValue58 = java.lang.Math.max((int)(recoveredValue54), (int)(recoveredValue57));
                  int recoveredValue59 = (recoveredValue58 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue59;
                  return;
               }
            }
         } else {
            int recoveredValue60 = ((com.spire.presentation.packages.sprpbq)(recoveredValue1)).spr_u201C_;
            if (recoveredValue5 == null) {
               int recoveredValue61 = java.lang.Math.max((int)(recoveredValue60), (int)(0));
               int recoveredValue62 = (recoveredValue61 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue62;
               int recoveredValue63 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue7 == null) {
                  int recoveredValue64 = java.lang.Math.max((int)(recoveredValue63), (int)(0));
                  int recoveredValue65 = (recoveredValue64 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue65;
                  return;
               } else {
                  int recoveredValue66 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
                  int recoveredValue67 = java.lang.Math.max((int)(recoveredValue63), (int)(recoveredValue66));
                  int recoveredValue68 = (recoveredValue67 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue68;
                  return;
               }
            } else {
               int recoveredValue69 = ((com.spire.presentation.packages.sprpbq)(recoveredValue5)).spr_u201C_;
               int recoveredValue70 = java.lang.Math.max((int)(recoveredValue60), (int)(recoveredValue69));
               int recoveredValue71 = (recoveredValue70 + 1);
               ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_ = recoveredValue71;
               int recoveredValue72 = ((com.spire.presentation.packages.sprpbq)(arg0)).spr_u201C_;
               if (recoveredValue7 == null) {
                  int recoveredValue73 = java.lang.Math.max((int)(recoveredValue72), (int)(0));
                  int recoveredValue74 = (recoveredValue73 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue74;
                  return;
               } else {
                  int recoveredValue75 = ((com.spire.presentation.packages.sprpbq)(recoveredValue7)).spr_u201C_;
                  int recoveredValue76 = java.lang.Math.max((int)(recoveredValue72), (int)(recoveredValue75));
                  int recoveredValue77 = (recoveredValue76 + 1);
                  ((com.spire.presentation.packages.sprpbq)(recoveredValue3)).spr_u201C_ = recoveredValue77;
                  return;
               }
            }
         }
      }
   }


   public spracq() {
      java.util.Comparator recoveredValue0 = com.spire.presentation.packages.spracq.spr_u2019_;
      this((java.util.Comparator)(recoveredValue0));
      return;
   }

   public spracq(java.util.Comparator<? super K> arg0) {
      super();
      this.spr_u2031_ = 0;
      this.spr_u2018_ = 0;
      com.spire.presentation.packages.sprpbq recoveredValue1 = new com.spire.presentation.packages.sprpbq();
      this.spr_u00B6_ = (com.spire.presentation.packages.sprpbq<K, V>)(recoveredValue1);
      if (arg0 == null) {
         java.util.Comparator recoveredValue2 = com.spire.presentation.packages.spracq.spr_u2019_;
         this.spr_u203C_ = (java.util.Comparator<? super K>)(recoveredValue2);
         return;
      } else {
         this.spr_u203C_ = (java.util.Comparator<? super K>)(arg0);
         return;
      }
   }
}
