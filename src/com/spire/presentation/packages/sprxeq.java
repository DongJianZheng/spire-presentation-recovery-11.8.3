package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgeq;
import com.spire.presentation.packages.sprjdq;
import com.spire.presentation.packages.sprkbq;
import com.spire.presentation.packages.sprnqo;
import com.spire.presentation.packages.sproeq;
import com.spire.presentation.packages.sprsfy;
import com.spire.presentation.packages.sprudq;
import com.spire.presentation.packages.sprzgq;
import java.io.ObjectStreamException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import java.util.Map.Entry;

public final class sprxeq<K, V> extends AbstractMap<K, V> implements Serializable {
   public static final boolean spr_u203C_ = !sprxeq.class.desiredAssertionStatus();

   private sproeq spr_u00A9_;
   public sprkbq<K, V>[] spr_u2019_;
   public Comparator<? super K> spr_u00B6_;
   public int spr_u201C_;
   public final sprkbq<K, V> spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_ ;
   private static final Comparator<Comparable> spr_u201D_ = new sprjdq();
   private sprzgq spr_u2031_;

   

   @Override
   public V remove(java.lang.Object arg0) {
      com.spire.presentation.packages.sprkbq recoveredValue0 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2583__u2532_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprkbq recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return (V)((java.lang.Object)(null));
      } else {
         java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u2031_;
         return (V)((java.lang.Object)(recoveredValue2));
      }
   }

   public sprkbq<K, V> spr_u2440__u2532_/* $VF was: spr⑀┲ */(Object object) {
      try {
         return object != null ? this.spr_u00AE__u2532_/* $VF was: spr®┲ */((K)object, false) : null;
      } catch (ClassCastException classcastexception) {
         return null;
      }
   }

   @Override
   public V put(K object, V object1) {
      if (object == null) {
         throw new NullPointerException(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\"\fgHzU)\u0000+\u0019"));
      }

      sprkbq sprkbq = this.spr_u00AE__u2532_/* $VF was: spr®┲ */((K)object, true);
      Object object2 = sprkbq.spr_u2031_;
      sprkbq.spr_u2031_ = (V)object1;
      return (V)object2;
   }

   @Override
   public int size() {
      return this.spr_u2026_;
   }

   public sprkbq<K, V> spr_u2583__u2532_/* $VF was: spr▃┲ */(Object object) {
      sprkbq sprkbq;
      if ((sprkbq = this.spr_u2440__u2532_/* $VF was: spr⑀┲ */(object)) != null) {
         this.spr_u2030__u2531_/* $VF was: spr‰┱ */(sprkbq, true);
      }

      return sprkbq;
   }

   @Override
   public void clear() {
      Arrays.fill(this.spr_u2019_, null);
      this.spr_u2026_ = 0;
      this.spr_u2020_++;
      sprkbq sprkbqxxx = this.spr_u2018_;
      sprkbq sprkbqx;
      sprkbq sprkbqxx = sprkbqx = this.spr_u2018_.spr_u201C_;

      while (sprkbqxx != sprkbqxxx) {
         sprkbq sprkbqxxx__local83_17 = sprkbqx.spr_u201C_;
         sprkbqx.spr_u201C_ = sprkbqx.spr_u2019_ = null;
         sprkbqxx = sprkbqx = sprkbqxxx__local83_17;
      }

      sprkbqxxx.spr_u201C_ = sprkbqxxx.spr_u2019_ = sprkbqxxx;
   }

   @Override
   public Set<K> keySet() {
      sprzgq sprzgq = this.spr_u2031_;
      return this.spr_u2031_ != null ? sprzgq : (this.spr_u2031_ = new sprzgq(this));
   }

   @Override
   public boolean containsKey(Object object) {
      return this.spr_u2440__u2532_/* $VF was: spr⑀┲ */(object) != null;
   }

   public void spr_u2030__u2531_/* $VF was: spr‰┱ */(sprkbq<K, V> sprkbq, boolean i) {
      if (i) {
         sprkbq.spr_u2019_.spr_u201C_ = sprkbq.spr_u201C_;
         sprkbq.spr_u201C_.spr_u2019_ = sprkbq.spr_u2019_;
         sprkbq.spr_u201C_ = sprkbq.spr_u2019_ = null;
      }

      sprkbq sprkbqx = sprkbq.spr_u2020_;
      sprkbq sprkbqxx = sprkbq.spr_u203C_;
      sprkbq sprkbqxxx = sprkbq.spr_u2018_;
      if (sprkbqx != null && sprkbqxx != null) {
         sprkbq sprkbqxxxx = sprkbqx.spr_u00B6_ > sprkbqxx.spr_u00B6_ ? sprkbqx.spr_u2444__u2506_/* $VF was: spr⑄┆ */() : sprkbqxx.spr_u254B__u2532_/* $VF was: spr╋┲ */();
         this.spr_u2030__u2531_/* $VF was: spr‰┱ */(sprkbqxxxx, false);
         int j = 0;
         sprkbqx = sprkbq.spr_u2020_;
         if (sprkbq.spr_u2020_ != null) {
            j = sprkbqx.spr_u00B6_;
            (sprkbqxxxx.spr_u2020_ = sprkbqx).spr_u2018_ = sprkbqxxxx;
            sprkbq.spr_u2020_ = null;
         }

         int k = 0;
         sprkbqxx = sprkbq.spr_u203C_;
         if (sprkbq.spr_u203C_ != null) {
            k = sprkbqxx.spr_u00B6_;
            (sprkbqxxxx.spr_u203C_ = sprkbqxx).spr_u2018_ = sprkbqxxxx;
            sprkbq.spr_u203C_ = null;
         }

         sprkbqxxxx.spr_u00B6_ = Math.max(j, k) + 1;
         this.spr_u322F__u20E0__u2532_/* $VF was: spr㈯⃠┲ */(sprkbq, sprkbqxxxx);
      } else {
         sprxeq sprxeq;
         if (sprkbqx != null) {
            sprxeq = this;
            this.spr_u322F__u20E0__u2532_/* $VF was: spr㈯⃠┲ */(sprkbq, sprkbqx);
            sprkbq.spr_u2020_ = null;
         } else if (sprkbqxx != null) {
            this.spr_u322F__u20E0__u2532_/* $VF was: spr㈯⃠┲ */(sprkbq, sprkbqxx);
            sprxeq = this;
            sprkbq.spr_u203C_ = null;
         } else {
            this.spr_u322F__u20E0__u2532_/* $VF was: spr㈯⃠┲ */(sprkbq, null);
            sprxeq = this;
         }

         sprxeq.spr_u2449__u2532_/* $VF was: spr⑉┲ */(sprkbqxxx, false);
         this.spr_u2026_--;
         this.spr_u2020_++;
      }
   }

   public com.spire.presentation.packages.sprkbq<K, V> spr_u00AE__u2532_(K arg0, boolean arg1) {
      java.util.Comparator recoveredValue0 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u00B6_;
      java.util.Comparator recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprkbq[] recoveredValue2 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2019_;
      com.spire.presentation.packages.sprkbq[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((java.lang.Object)(arg0)).hashCode();
      int recoveredValue5 = com.spire.presentation.packages.sprxeq.spr_u2545__u2532_((int)(recoveredValue4));
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = recoveredValue3.length;
      int recoveredValue8 = (recoveredValue7 - 1);
      int recoveredValue9 = (recoveredValue5 & recoveredValue8);
      int recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprkbq recoveredValue11 = recoveredValue3[recoveredValue10];
      com.spire.presentation.packages.sprkbq recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      if (recoveredValue12 == null) {
         if (!((arg1 ? 1 : 0) != 0)) {
            return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
         }
         com.spire.presentation.packages.sprkbq recoveredValue14 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
         com.spire.presentation.packages.sprkbq recoveredValue15 = recoveredValue14;
         if (recoveredValue12 != null) {
            com.spire.presentation.packages.sprkbq recoveredValue18 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue12), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue15), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue15)).spr_u2019_)));
            com.spire.presentation.packages.sprkbq recoveredValue19 = recoveredValue18;
            if (recoveredValue13 >= 0) {
               ((com.spire.presentation.packages.sprkbq)(recoveredValue12)).spr_u203C_ = recoveredValue19;
               this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue12), (boolean)(((1 & 1) != 0)));
               int recoveredValue20 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
               int recoveredValue21 = (recoveredValue20 + 1);
               ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue21;
               int recoveredValue22 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
               if (recoveredValue20 <= recoveredValue22) {
                  int recoveredValue23 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                  int recoveredValue24 = (recoveredValue23 + 1);
                  ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue24;
                  return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue19));
               } else {
                  this.spr_u2328__u2532_();
                  int recoveredValue25 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                  int recoveredValue26 = (recoveredValue25 + 1);
                  ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue26;
                  return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue19));
               }
            } else {
               ((com.spire.presentation.packages.sprkbq)(recoveredValue12)).spr_u2020_ = recoveredValue19;
               this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue12), (boolean)(((1 & 1) != 0)));
               int recoveredValue27 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
               int recoveredValue28 = (recoveredValue27 + 1);
               ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue28;
               int recoveredValue29 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
               if (recoveredValue27 <= recoveredValue29) {
                  int recoveredValue30 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                  int recoveredValue31 = (recoveredValue30 + 1);
                  ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue31;
                  return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue19));
               } else {
                  this.spr_u2328__u2532_();
                  int recoveredValue32 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                  int recoveredValue33 = (recoveredValue32 + 1);
                  ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue33;
                  return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue19));
               }
            }
         } else {
            java.util.Comparator recoveredValue34 = com.spire.presentation.packages.sprxeq.spr_u201D_;
            if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue34))) {
               com.spire.presentation.packages.sprkbq recoveredValue37 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue12), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue15), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue15)).spr_u2019_)));
               com.spire.presentation.packages.sprkbq recoveredValue38 = recoveredValue37;
               ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue38;
               int recoveredValue39 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
               int recoveredValue40 = (recoveredValue39 + 1);
               ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue40;
               int recoveredValue41 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
               if (recoveredValue39 <= recoveredValue41) {
                  int recoveredValue42 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                  int recoveredValue43 = (recoveredValue42 + 1);
                  ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue43;
                  return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue38));
               } else {
                  this.spr_u2328__u2532_();
                  int recoveredValue44 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                  int recoveredValue45 = (recoveredValue44 + 1);
                  ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue45;
                  return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue38));
               }
            } else {
               boolean recoveredValue46 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
               if (!((recoveredValue46 ? 1 : 0) != 0)) {
                  java.lang.ClassCastException recoveredValue57 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                  throw recoveredValue57;
               }
               com.spire.presentation.packages.sprkbq recoveredValue60 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue12), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue15), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue15)).spr_u2019_)));
               com.spire.presentation.packages.sprkbq recoveredValue61 = recoveredValue60;
               ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue61;
               int recoveredValue62 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
               int recoveredValue63 = (recoveredValue62 + 1);
               ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue63;
               int recoveredValue64 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
               if (recoveredValue62 <= recoveredValue64) {
                  int recoveredValue65 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                  int recoveredValue66 = (recoveredValue65 + 1);
                  ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue66;
                  return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue61));
               } else {
                  this.spr_u2328__u2532_();
                  int recoveredValue67 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                  int recoveredValue68 = (recoveredValue67 + 1);
                  ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue68;
                  return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue61));
               }
            }
         }
      } else {
         java.util.Comparator recoveredValue69 = com.spire.presentation.packages.sprxeq.spr_u201D_;
         if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue69))) {
            java.lang.Object recoveredValue70 = null;
            com.spire.presentation.packages.sprkbq recoveredValue71 = (com.spire.presentation.packages.sprkbq)(recoveredValue12);
            int recoveredValue72 = (int)(recoveredValue13);
            java.lang.Comparable recoveredValue73 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue70));
            looprecoveredValue74: while (true) {
               if (recoveredValue73 == null) {
                  java.lang.Object recoveredValue75 = ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u201D_;
                  int recoveredValue76 = ((java.util.Comparator)(recoveredValue1)).compare((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue75));
                  int recoveredValue77 = recoveredValue76;
                  if (!(recoveredValue77 != 0)) {
                     return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue71));
                  }
                  if (recoveredValue77 >= 0) {
                     com.spire.presentation.packages.sprkbq recoveredValue78 = ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u203C_;
                     com.spire.presentation.packages.sprkbq recoveredValue79 = recoveredValue78;
                     if (recoveredValue79 != null) {
                        com.spire.presentation.packages.sprkbq recoveredValue80 = recoveredValue79;
                        com.spire.presentation.packages.sprkbq recoveredValue81 = (com.spire.presentation.packages.sprkbq)(recoveredValue80);
                        int recoveredValue82 = (int)(recoveredValue77);
                        java.lang.Comparable recoveredValue83 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue70));
                        recoveredValue71 = recoveredValue81;
                        recoveredValue72 = recoveredValue82;
                        recoveredValue73 = recoveredValue83;
                        continue looprecoveredValue74;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
                        }
                        com.spire.presentation.packages.sprkbq recoveredValue84 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprkbq recoveredValue85 = recoveredValue84;
                        if (recoveredValue71 != null) {
                           com.spire.presentation.packages.sprkbq recoveredValue88 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue85), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue85)).spr_u2019_)));
                           com.spire.presentation.packages.sprkbq recoveredValue89 = recoveredValue88;
                           if (recoveredValue77 >= 0) {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u203C_ = recoveredValue89;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue71), (boolean)(((1 & 1) != 0)));
                              int recoveredValue90 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue91 = (recoveredValue90 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue91;
                              int recoveredValue92 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue90 <= recoveredValue92) {
                                 int recoveredValue93 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue94 = (recoveredValue93 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue94;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue89));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue95 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue96 = (recoveredValue95 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue96;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue89));
                              }
                           } else {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u2020_ = recoveredValue89;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue71), (boolean)(((1 & 1) != 0)));
                              int recoveredValue97 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue98 = (recoveredValue97 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue98;
                              int recoveredValue99 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue97 <= recoveredValue99) {
                                 int recoveredValue100 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue101 = (recoveredValue100 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue101;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue89));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue102 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue103 = (recoveredValue102 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue103;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue89));
                              }
                           }
                        } else {
                           java.util.Comparator recoveredValue104 = com.spire.presentation.packages.sprxeq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue104))) {
                              com.spire.presentation.packages.sprkbq recoveredValue107 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue85), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue85)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue108 = recoveredValue107;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue108;
                              int recoveredValue109 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue110 = (recoveredValue109 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue110;
                              int recoveredValue111 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue109 <= recoveredValue111) {
                                 int recoveredValue112 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue113 = (recoveredValue112 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue113;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue108));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue114 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue115 = (recoveredValue114 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue115;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue108));
                              }
                           } else {
                              boolean recoveredValue116 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue116 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue127 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                                 throw recoveredValue127;
                              }
                              com.spire.presentation.packages.sprkbq recoveredValue130 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue85), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue85)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue131 = recoveredValue130;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue131;
                              int recoveredValue132 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue133 = (recoveredValue132 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue133;
                              int recoveredValue134 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue132 <= recoveredValue134) {
                                 int recoveredValue135 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue136 = (recoveredValue135 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue136;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue131));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue137 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue138 = (recoveredValue137 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue138;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue131));
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprkbq recoveredValue139 = ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u2020_;
                     com.spire.presentation.packages.sprkbq recoveredValue140 = recoveredValue139;
                     if (recoveredValue140 != null) {
                        com.spire.presentation.packages.sprkbq recoveredValue141 = recoveredValue140;
                        com.spire.presentation.packages.sprkbq recoveredValue142 = (com.spire.presentation.packages.sprkbq)(recoveredValue141);
                        int recoveredValue143 = (int)(recoveredValue77);
                        java.lang.Comparable recoveredValue144 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue70));
                        recoveredValue71 = recoveredValue142;
                        recoveredValue72 = recoveredValue143;
                        recoveredValue73 = recoveredValue144;
                        continue looprecoveredValue74;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
                        }
                        com.spire.presentation.packages.sprkbq recoveredValue145 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprkbq recoveredValue146 = recoveredValue145;
                        if (recoveredValue71 != null) {
                           com.spire.presentation.packages.sprkbq recoveredValue149 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue146), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue146)).spr_u2019_)));
                           com.spire.presentation.packages.sprkbq recoveredValue150 = recoveredValue149;
                           if (recoveredValue77 >= 0) {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u203C_ = recoveredValue150;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue71), (boolean)(((1 & 1) != 0)));
                              int recoveredValue151 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue152 = (recoveredValue151 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue152;
                              int recoveredValue153 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue151 <= recoveredValue153) {
                                 int recoveredValue154 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue155 = (recoveredValue154 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue155;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue150));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue156 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue157 = (recoveredValue156 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue157;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue150));
                              }
                           } else {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u2020_ = recoveredValue150;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue71), (boolean)(((1 & 1) != 0)));
                              int recoveredValue158 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue159 = (recoveredValue158 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue159;
                              int recoveredValue160 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue158 <= recoveredValue160) {
                                 int recoveredValue161 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue162 = (recoveredValue161 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue162;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue150));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue163 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue164 = (recoveredValue163 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue164;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue150));
                              }
                           }
                        } else {
                           java.util.Comparator recoveredValue165 = com.spire.presentation.packages.sprxeq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue165))) {
                              com.spire.presentation.packages.sprkbq recoveredValue168 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue146), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue146)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue169 = recoveredValue168;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue169;
                              int recoveredValue170 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue171 = (recoveredValue170 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue171;
                              int recoveredValue172 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue170 <= recoveredValue172) {
                                 int recoveredValue173 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue174 = (recoveredValue173 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue174;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue169));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue175 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue176 = (recoveredValue175 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue176;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue169));
                              }
                           } else {
                              boolean recoveredValue177 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue177 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue188 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                                 throw recoveredValue188;
                              }
                              com.spire.presentation.packages.sprkbq recoveredValue191 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue146), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue146)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue192 = recoveredValue191;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue192;
                              int recoveredValue193 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue194 = (recoveredValue193 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue194;
                              int recoveredValue195 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue193 <= recoveredValue195) {
                                 int recoveredValue196 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue197 = (recoveredValue196 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue197;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue192));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue198 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue199 = (recoveredValue198 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue199;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue192));
                              }
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue200 = ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u201D_;
                  int recoveredValue201 = ((java.lang.Comparable)(recoveredValue70)).compareTo((java.lang.Object)(recoveredValue200));
                  int recoveredValue202 = recoveredValue201;
                  if (!(recoveredValue202 != 0)) {
                     return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue71));
                  }
                  if (recoveredValue202 >= 0) {
                     com.spire.presentation.packages.sprkbq recoveredValue203 = ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u203C_;
                     com.spire.presentation.packages.sprkbq recoveredValue204 = recoveredValue203;
                     if (recoveredValue204 != null) {
                        com.spire.presentation.packages.sprkbq recoveredValue205 = recoveredValue204;
                        com.spire.presentation.packages.sprkbq recoveredValue206 = (com.spire.presentation.packages.sprkbq)(recoveredValue205);
                        int recoveredValue207 = (int)(recoveredValue202);
                        java.lang.Comparable recoveredValue208 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue70));
                        recoveredValue71 = recoveredValue206;
                        recoveredValue72 = recoveredValue207;
                        recoveredValue73 = recoveredValue208;
                        continue looprecoveredValue74;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
                        }
                        com.spire.presentation.packages.sprkbq recoveredValue209 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprkbq recoveredValue210 = recoveredValue209;
                        if (recoveredValue71 != null) {
                           com.spire.presentation.packages.sprkbq recoveredValue213 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue210), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue210)).spr_u2019_)));
                           com.spire.presentation.packages.sprkbq recoveredValue214 = recoveredValue213;
                           if (recoveredValue202 >= 0) {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u203C_ = recoveredValue214;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue71), (boolean)(((1 & 1) != 0)));
                              int recoveredValue215 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue216 = (recoveredValue215 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue216;
                              int recoveredValue217 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue215 <= recoveredValue217) {
                                 int recoveredValue218 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue219 = (recoveredValue218 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue219;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue214));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue220 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue221 = (recoveredValue220 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue221;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue214));
                              }
                           } else {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u2020_ = recoveredValue214;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue71), (boolean)(((1 & 1) != 0)));
                              int recoveredValue222 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue223 = (recoveredValue222 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue223;
                              int recoveredValue224 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue222 <= recoveredValue224) {
                                 int recoveredValue225 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue226 = (recoveredValue225 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue226;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue214));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue227 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue228 = (recoveredValue227 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue228;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue214));
                              }
                           }
                        } else {
                           java.util.Comparator recoveredValue229 = com.spire.presentation.packages.sprxeq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue229))) {
                              com.spire.presentation.packages.sprkbq recoveredValue232 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue210), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue210)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue233 = recoveredValue232;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue233;
                              int recoveredValue234 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue235 = (recoveredValue234 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue235;
                              int recoveredValue236 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue234 <= recoveredValue236) {
                                 int recoveredValue237 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue238 = (recoveredValue237 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue238;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue233));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue239 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue240 = (recoveredValue239 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue240;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue233));
                              }
                           } else {
                              boolean recoveredValue241 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue241 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue252 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                                 throw recoveredValue252;
                              }
                              com.spire.presentation.packages.sprkbq recoveredValue255 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue210), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue210)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue256 = recoveredValue255;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue256;
                              int recoveredValue257 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue258 = (recoveredValue257 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue258;
                              int recoveredValue259 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue257 <= recoveredValue259) {
                                 int recoveredValue260 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue261 = (recoveredValue260 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue261;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue256));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue262 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue263 = (recoveredValue262 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue263;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue256));
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprkbq recoveredValue264 = ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u2020_;
                     com.spire.presentation.packages.sprkbq recoveredValue265 = recoveredValue264;
                     if (recoveredValue265 != null) {
                        com.spire.presentation.packages.sprkbq recoveredValue266 = recoveredValue265;
                        com.spire.presentation.packages.sprkbq recoveredValue267 = (com.spire.presentation.packages.sprkbq)(recoveredValue266);
                        int recoveredValue268 = (int)(recoveredValue202);
                        java.lang.Comparable recoveredValue269 = (java.lang.Comparable)((java.lang.Comparable)(recoveredValue70));
                        recoveredValue71 = recoveredValue267;
                        recoveredValue72 = recoveredValue268;
                        recoveredValue73 = recoveredValue269;
                        continue looprecoveredValue74;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
                        }
                        com.spire.presentation.packages.sprkbq recoveredValue270 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprkbq recoveredValue271 = recoveredValue270;
                        if (recoveredValue71 != null) {
                           com.spire.presentation.packages.sprkbq recoveredValue274 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue271), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue271)).spr_u2019_)));
                           com.spire.presentation.packages.sprkbq recoveredValue275 = recoveredValue274;
                           if (recoveredValue202 >= 0) {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u203C_ = recoveredValue275;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue71), (boolean)(((1 & 1) != 0)));
                              int recoveredValue276 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue277 = (recoveredValue276 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue277;
                              int recoveredValue278 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue276 <= recoveredValue278) {
                                 int recoveredValue279 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue280 = (recoveredValue279 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue280;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue275));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue281 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue282 = (recoveredValue281 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue282;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue275));
                              }
                           } else {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue71)).spr_u2020_ = recoveredValue275;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue71), (boolean)(((1 & 1) != 0)));
                              int recoveredValue283 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue284 = (recoveredValue283 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue284;
                              int recoveredValue285 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue283 <= recoveredValue285) {
                                 int recoveredValue286 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue287 = (recoveredValue286 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue287;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue275));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue288 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue289 = (recoveredValue288 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue289;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue275));
                              }
                           }
                        } else {
                           java.util.Comparator recoveredValue290 = com.spire.presentation.packages.sprxeq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue290))) {
                              com.spire.presentation.packages.sprkbq recoveredValue293 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue271), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue271)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue294 = recoveredValue293;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue294;
                              int recoveredValue295 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue296 = (recoveredValue295 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue296;
                              int recoveredValue297 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue295 <= recoveredValue297) {
                                 int recoveredValue298 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue299 = (recoveredValue298 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue299;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue294));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue300 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue301 = (recoveredValue300 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue301;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue294));
                              }
                           } else {
                              boolean recoveredValue302 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue302 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue313 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                                 throw recoveredValue313;
                              }
                              com.spire.presentation.packages.sprkbq recoveredValue316 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue71), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue271), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue271)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue317 = recoveredValue316;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue317;
                              int recoveredValue318 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue319 = (recoveredValue318 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue319;
                              int recoveredValue320 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue318 <= recoveredValue320) {
                                 int recoveredValue321 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue322 = (recoveredValue321 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue322;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue317));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue323 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue324 = (recoveredValue323 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue324;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue317));
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Comparable recoveredValue325 = (java.lang.Comparable)((java.lang.Object)(arg0));
            java.lang.Comparable recoveredValue326 = recoveredValue325;
            com.spire.presentation.packages.sprkbq recoveredValue327 = (com.spire.presentation.packages.sprkbq)(recoveredValue12);
            int recoveredValue328 = (int)(recoveredValue13);
            java.lang.Comparable recoveredValue329 = (java.lang.Comparable)(recoveredValue326);
            looprecoveredValue330: while (true) {
               if (recoveredValue329 == null) {
                  java.lang.Object recoveredValue331 = ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u201D_;
                  int recoveredValue332 = ((java.util.Comparator)(recoveredValue1)).compare((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue331));
                  int recoveredValue333 = recoveredValue332;
                  if (!(recoveredValue333 != 0)) {
                     return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue327));
                  }
                  if (recoveredValue333 >= 0) {
                     com.spire.presentation.packages.sprkbq recoveredValue334 = ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u203C_;
                     com.spire.presentation.packages.sprkbq recoveredValue335 = recoveredValue334;
                     if (recoveredValue335 != null) {
                        com.spire.presentation.packages.sprkbq recoveredValue336 = recoveredValue335;
                        com.spire.presentation.packages.sprkbq recoveredValue337 = (com.spire.presentation.packages.sprkbq)(recoveredValue336);
                        int recoveredValue338 = (int)(recoveredValue333);
                        java.lang.Comparable recoveredValue339 = (java.lang.Comparable)(recoveredValue326);
                        recoveredValue327 = recoveredValue337;
                        recoveredValue328 = recoveredValue338;
                        recoveredValue329 = recoveredValue339;
                        continue looprecoveredValue330;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
                        }
                        com.spire.presentation.packages.sprkbq recoveredValue340 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprkbq recoveredValue341 = recoveredValue340;
                        if (recoveredValue327 != null) {
                           com.spire.presentation.packages.sprkbq recoveredValue344 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue341), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue341)).spr_u2019_)));
                           com.spire.presentation.packages.sprkbq recoveredValue345 = recoveredValue344;
                           if (recoveredValue333 >= 0) {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u203C_ = recoveredValue345;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue327), (boolean)(((1 & 1) != 0)));
                              int recoveredValue346 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue347 = (recoveredValue346 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue347;
                              int recoveredValue348 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue346 <= recoveredValue348) {
                                 int recoveredValue349 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue350 = (recoveredValue349 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue350;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue345));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue351 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue352 = (recoveredValue351 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue352;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue345));
                              }
                           } else {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u2020_ = recoveredValue345;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue327), (boolean)(((1 & 1) != 0)));
                              int recoveredValue353 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue354 = (recoveredValue353 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue354;
                              int recoveredValue355 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue353 <= recoveredValue355) {
                                 int recoveredValue356 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue357 = (recoveredValue356 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue357;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue345));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue358 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue359 = (recoveredValue358 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue359;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue345));
                              }
                           }
                        } else {
                           java.util.Comparator recoveredValue360 = com.spire.presentation.packages.sprxeq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue360))) {
                              com.spire.presentation.packages.sprkbq recoveredValue363 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue341), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue341)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue364 = recoveredValue363;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue364;
                              int recoveredValue365 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue366 = (recoveredValue365 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue366;
                              int recoveredValue367 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue365 <= recoveredValue367) {
                                 int recoveredValue368 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue369 = (recoveredValue368 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue369;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue364));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue370 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue371 = (recoveredValue370 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue371;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue364));
                              }
                           } else {
                              boolean recoveredValue372 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue372 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue383 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                                 throw recoveredValue383;
                              }
                              com.spire.presentation.packages.sprkbq recoveredValue386 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue341), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue341)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue387 = recoveredValue386;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue387;
                              int recoveredValue388 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue389 = (recoveredValue388 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue389;
                              int recoveredValue390 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue388 <= recoveredValue390) {
                                 int recoveredValue391 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue392 = (recoveredValue391 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue392;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue387));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue393 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue394 = (recoveredValue393 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue394;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue387));
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprkbq recoveredValue395 = ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u2020_;
                     com.spire.presentation.packages.sprkbq recoveredValue396 = recoveredValue395;
                     if (recoveredValue396 != null) {
                        com.spire.presentation.packages.sprkbq recoveredValue397 = recoveredValue396;
                        com.spire.presentation.packages.sprkbq recoveredValue398 = (com.spire.presentation.packages.sprkbq)(recoveredValue397);
                        int recoveredValue399 = (int)(recoveredValue333);
                        java.lang.Comparable recoveredValue400 = (java.lang.Comparable)(recoveredValue326);
                        recoveredValue327 = recoveredValue398;
                        recoveredValue328 = recoveredValue399;
                        recoveredValue329 = recoveredValue400;
                        continue looprecoveredValue330;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
                        }
                        com.spire.presentation.packages.sprkbq recoveredValue401 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprkbq recoveredValue402 = recoveredValue401;
                        if (recoveredValue327 != null) {
                           com.spire.presentation.packages.sprkbq recoveredValue405 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue402), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue402)).spr_u2019_)));
                           com.spire.presentation.packages.sprkbq recoveredValue406 = recoveredValue405;
                           if (recoveredValue333 >= 0) {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u203C_ = recoveredValue406;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue327), (boolean)(((1 & 1) != 0)));
                              int recoveredValue407 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue408 = (recoveredValue407 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue408;
                              int recoveredValue409 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue407 <= recoveredValue409) {
                                 int recoveredValue410 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue411 = (recoveredValue410 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue411;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue406));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue412 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue413 = (recoveredValue412 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue413;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue406));
                              }
                           } else {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u2020_ = recoveredValue406;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue327), (boolean)(((1 & 1) != 0)));
                              int recoveredValue414 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue415 = (recoveredValue414 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue415;
                              int recoveredValue416 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue414 <= recoveredValue416) {
                                 int recoveredValue417 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue418 = (recoveredValue417 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue418;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue406));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue419 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue420 = (recoveredValue419 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue420;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue406));
                              }
                           }
                        } else {
                           java.util.Comparator recoveredValue421 = com.spire.presentation.packages.sprxeq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue421))) {
                              com.spire.presentation.packages.sprkbq recoveredValue424 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue402), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue402)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue425 = recoveredValue424;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue425;
                              int recoveredValue426 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue427 = (recoveredValue426 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue427;
                              int recoveredValue428 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue426 <= recoveredValue428) {
                                 int recoveredValue429 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue430 = (recoveredValue429 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue430;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue425));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue431 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue432 = (recoveredValue431 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue432;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue425));
                              }
                           } else {
                              boolean recoveredValue433 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue433 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue444 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                                 throw recoveredValue444;
                              }
                              com.spire.presentation.packages.sprkbq recoveredValue447 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue402), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue402)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue448 = recoveredValue447;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue448;
                              int recoveredValue449 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue450 = (recoveredValue449 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue450;
                              int recoveredValue451 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue449 <= recoveredValue451) {
                                 int recoveredValue452 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue453 = (recoveredValue452 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue453;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue448));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue454 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue455 = (recoveredValue454 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue455;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue448));
                              }
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue456 = ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u201D_;
                  int recoveredValue457 = ((java.lang.Comparable)(recoveredValue326)).compareTo((java.lang.Object)(recoveredValue456));
                  int recoveredValue458 = recoveredValue457;
                  if (!(recoveredValue458 != 0)) {
                     return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue327));
                  }
                  if (recoveredValue458 >= 0) {
                     com.spire.presentation.packages.sprkbq recoveredValue459 = ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u203C_;
                     com.spire.presentation.packages.sprkbq recoveredValue460 = recoveredValue459;
                     if (recoveredValue460 != null) {
                        com.spire.presentation.packages.sprkbq recoveredValue461 = recoveredValue460;
                        com.spire.presentation.packages.sprkbq recoveredValue462 = (com.spire.presentation.packages.sprkbq)(recoveredValue461);
                        int recoveredValue463 = (int)(recoveredValue458);
                        java.lang.Comparable recoveredValue464 = (java.lang.Comparable)(recoveredValue326);
                        recoveredValue327 = recoveredValue462;
                        recoveredValue328 = recoveredValue463;
                        recoveredValue329 = recoveredValue464;
                        continue looprecoveredValue330;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
                        }
                        com.spire.presentation.packages.sprkbq recoveredValue465 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprkbq recoveredValue466 = recoveredValue465;
                        if (recoveredValue327 != null) {
                           com.spire.presentation.packages.sprkbq recoveredValue469 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue466), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue466)).spr_u2019_)));
                           com.spire.presentation.packages.sprkbq recoveredValue470 = recoveredValue469;
                           if (recoveredValue458 >= 0) {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u203C_ = recoveredValue470;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue327), (boolean)(((1 & 1) != 0)));
                              int recoveredValue471 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue472 = (recoveredValue471 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue472;
                              int recoveredValue473 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue471 <= recoveredValue473) {
                                 int recoveredValue474 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue475 = (recoveredValue474 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue475;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue470));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue476 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue477 = (recoveredValue476 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue477;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue470));
                              }
                           } else {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u2020_ = recoveredValue470;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue327), (boolean)(((1 & 1) != 0)));
                              int recoveredValue478 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue479 = (recoveredValue478 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue479;
                              int recoveredValue480 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue478 <= recoveredValue480) {
                                 int recoveredValue481 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue482 = (recoveredValue481 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue482;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue470));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue483 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue484 = (recoveredValue483 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue484;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue470));
                              }
                           }
                        } else {
                           java.util.Comparator recoveredValue485 = com.spire.presentation.packages.sprxeq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue485))) {
                              com.spire.presentation.packages.sprkbq recoveredValue488 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue466), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue466)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue489 = recoveredValue488;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue489;
                              int recoveredValue490 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue491 = (recoveredValue490 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue491;
                              int recoveredValue492 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue490 <= recoveredValue492) {
                                 int recoveredValue493 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue494 = (recoveredValue493 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue494;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue489));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue495 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue496 = (recoveredValue495 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue496;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue489));
                              }
                           } else {
                              boolean recoveredValue497 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue497 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue508 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                                 throw recoveredValue508;
                              }
                              com.spire.presentation.packages.sprkbq recoveredValue511 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue466), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue466)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue512 = recoveredValue511;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue512;
                              int recoveredValue513 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue514 = (recoveredValue513 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue514;
                              int recoveredValue515 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue513 <= recoveredValue515) {
                                 int recoveredValue516 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue517 = (recoveredValue516 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue517;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue512));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue518 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue519 = (recoveredValue518 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue519;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue512));
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprkbq recoveredValue520 = ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u2020_;
                     com.spire.presentation.packages.sprkbq recoveredValue521 = recoveredValue520;
                     if (recoveredValue521 != null) {
                        com.spire.presentation.packages.sprkbq recoveredValue522 = recoveredValue521;
                        com.spire.presentation.packages.sprkbq recoveredValue523 = (com.spire.presentation.packages.sprkbq)(recoveredValue522);
                        int recoveredValue524 = (int)(recoveredValue458);
                        java.lang.Comparable recoveredValue525 = (java.lang.Comparable)(recoveredValue326);
                        recoveredValue327 = recoveredValue523;
                        recoveredValue328 = recoveredValue524;
                        recoveredValue329 = recoveredValue525;
                        continue looprecoveredValue330;
                     } else {
                        if (!((arg1 ? 1 : 0) != 0)) {
                           return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(null));
                        }
                        com.spire.presentation.packages.sprkbq recoveredValue526 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprkbq recoveredValue527 = recoveredValue526;
                        if (recoveredValue327 != null) {
                           com.spire.presentation.packages.sprkbq recoveredValue530 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue527), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue527)).spr_u2019_)));
                           com.spire.presentation.packages.sprkbq recoveredValue531 = recoveredValue530;
                           if (recoveredValue458 >= 0) {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u203C_ = recoveredValue531;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue327), (boolean)(((1 & 1) != 0)));
                              int recoveredValue532 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue533 = (recoveredValue532 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue533;
                              int recoveredValue534 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue532 <= recoveredValue534) {
                                 int recoveredValue535 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue536 = (recoveredValue535 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue536;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue531));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue537 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue538 = (recoveredValue537 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue538;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue531));
                              }
                           } else {
                              ((com.spire.presentation.packages.sprkbq)(recoveredValue327)).spr_u2020_ = recoveredValue531;
                              this.spr_u2449__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue327), (boolean)(((1 & 1) != 0)));
                              int recoveredValue539 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue540 = (recoveredValue539 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue540;
                              int recoveredValue541 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue539 <= recoveredValue541) {
                                 int recoveredValue542 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue543 = (recoveredValue542 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue543;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue531));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue544 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue545 = (recoveredValue544 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue545;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue531));
                              }
                           }
                        } else {
                           java.util.Comparator recoveredValue546 = com.spire.presentation.packages.sprxeq.spr_u201D_;
                           if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue546))) {
                              com.spire.presentation.packages.sprkbq recoveredValue549 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue527), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue527)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue550 = recoveredValue549;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue550;
                              int recoveredValue551 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue552 = (recoveredValue551 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue552;
                              int recoveredValue553 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue551 <= recoveredValue553) {
                                 int recoveredValue554 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue555 = (recoveredValue554 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue555;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue550));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue556 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue557 = (recoveredValue556 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue557;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue550));
                              }
                           } else {
                              boolean recoveredValue558 = ((java.lang.Object)(arg0) instanceof java.lang.Comparable);
                              if (!((recoveredValue558 ? 1 : 0) != 0)) {
                                 java.lang.ClassCastException recoveredValue569 = new java.lang.ClassCastException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprnqo.spr_u2156__u201C_((java.lang.String)(("pf#/>`$/\u0013`=\u007f1}1m<j"))))))))).toString())));
                                 throw recoveredValue569;
                              }
                              com.spire.presentation.packages.sprkbq recoveredValue572 = new com.spire.presentation.packages.sprkbq((com.spire.presentation.packages.sprkbq)(recoveredValue327), (java.lang.Object)(arg0), (int)(recoveredValue6), (com.spire.presentation.packages.sprkbq)(recoveredValue527), (com.spire.presentation.packages.sprkbq)((((com.spire.presentation.packages.sprkbq)(recoveredValue527)).spr_u2019_)));
                              com.spire.presentation.packages.sprkbq recoveredValue573 = recoveredValue572;
                              ((java.lang.Object[])(recoveredValue3))[recoveredValue10] = recoveredValue573;
                              int recoveredValue574 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_;
                              int recoveredValue575 = (recoveredValue574 + 1);
                              ((com.spire.presentation.packages.sprxeq)(this)).spr_u2026_ = recoveredValue575;
                              int recoveredValue576 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u201C_;
                              if (recoveredValue574 <= recoveredValue576) {
                                 int recoveredValue577 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue578 = (recoveredValue577 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue578;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue573));
                              } else {
                                 this.spr_u2328__u2532_();
                                 int recoveredValue579 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_;
                                 int recoveredValue580 = (recoveredValue579 + 1);
                                 ((com.spire.presentation.packages.sprxeq)(this)).spr_u2020_ = recoveredValue580;
                                 return (com.spire.presentation.packages.sprkbq<K, V>)((com.spire.presentation.packages.sprkbq)(recoveredValue573));
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public V get(java.lang.Object arg0) {
      com.spire.presentation.packages.sprkbq recoveredValue0 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2440__u2532_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprkbq recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return (V)((java.lang.Object)(null));
      } else {
         java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u2031_;
         return (V)((java.lang.Object)(recoveredValue2));
      }
   }

   public sprkbq<K, V> spr_u3004__u2532_/* $VF was: spr〄┲ */(Entry<?, ?> entry) {
      sprkbq sprkbq;
      boolean flag = (sprkbq = this.spr_u2440__u2532_/* $VF was: spr⑀┲ */(entry.getKey())) != null && this.spr_u2524__u2534_/* $VF was: spr┤┴ */(sprkbq.spr_u2031_, entry.getValue());
      return flag ? sprkbq : null;
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      sproeq sproeq = this.spr_u00A9_;
      return this.spr_u00A9_ != null ? sproeq : (this.spr_u00A9_ = new sproeq(this));
   }

   

   public static <K, V> sprkbq<K, V>[] spr_u00AC__u2532_/* $VF was: spr¬┲ */(sprkbq<K, V>[] asprkbq) {
      int i;
      sprkbq[] asprkbq2 = new sprkbq[(i = asprkbq.length) * 2];
      boolean flag = true;
      sprkbq[] asprkbq1 = asprkbq2;
      sprgeq sprgeqxx = new sprgeq();
      sprudq sprudqx = new sprudq();
      sprudq sprudqx__local256_14 = new sprudq();

      int j;
      for (int i1 = j = 0; i1 < i; i1 = ++j) {
         sprkbq sprkbqx;
         if ((sprkbqx = asprkbq[j]) != null) {
            sprgeq sprgeqx = sprgeqxx;
            sprgeqxx.spr_u2502__u2532_/* $VF was: spr│┲ */(sprkbqx);
            int k = 0;
            int l = 0;

            sprkbq sprkbqx__local267_20;
            while ((sprkbqx__local267_20 = sprgeqx.spr_u253A__u2536_/* $VF was: spr┺┶ */()) != null) {
               if ((sprkbqx__local267_20.spr_u2026_ & i) == 0) {
                  sprgeqx = sprgeqxx;
                  k++;
               } else {
                  l++;
                  sprgeqx = sprgeqxx;
               }
            }

            sprudqx__local256_14.spr_u2594__u06E9_/* $VF was: spr▔۩ */(k);
            sprgeq sprgeqxx__local279_20 = sprgeqxx;
            sprudqx__local256_14.spr_u2594__u06E9_/* $VF was: spr▔۩ */(l);
            sprgeqxx__local279_20.spr_u2502__u2532_/* $VF was: spr│┲ */(sprkbqx__local267_20);

            while ((sprkbqx__local267_20 = sprgeqxx__local279_20.spr_u253A__u2536_/* $VF was: spr┺┶ */()) != null) {
               if ((sprkbqx__local267_20.spr_u2026_ & i) == 0) {
                  sprgeqxx__local279_20 = sprgeqxx__local279_20;
                  sprudqx__local256_14.spr_u232C__u2532_/* $VF was: spr⌬┲ */(sprkbqx__local267_20);
               } else {
                  sprudqx__local256_14.spr_u232C__u2532_/* $VF was: spr⌬┲ */(sprkbqx__local267_20);
                  sprgeqxx__local279_20 = sprgeqxx__local279_20;
               }
            }

            asprkbq1[j] = k > 0 ? sprudqx__local256_14.spr_u2156__u2533_/* $VF was: spr⅖┳ */() : null;
            asprkbq1[j + i] = l > 0 ? sprudqx__local256_14.spr_u2156__u2533_/* $VF was: spr⅖┳ */() : null;
         }
      }

      return asprkbq1;
   }

   private void spr_u322F__u20E0__u2532_(sprkbq<K, V> arg0, sprkbq<K, V> arg1) {
      sprkbq var3 = arg0.spr_u2018_;
      arg0.spr_u2018_ = null;
      if (arg1 != null) {
         arg1.spr_u2018_ = var3;
      }

      if (var3 != null) {
         if (var3.spr_u2020_ == arg0) {
            var3.spr_u2020_ = arg1;
         } else {
            assert var3.spr_u203C_ == arg0;

            var3.spr_u203C_ = arg1;
         }
      } else {
         int var4 = arg0.spr_u2026_ & this.spr_u2019_.length - 1;
         this.spr_u2019_[var4] = arg1;
      }
   }

   private /* synthetic */ void spr_u2449__u2532_(sprkbq<K, V> arg0, boolean arg1) {
        sprkbq sprkbq2;
        sprkbq sprkbq3 = sprkbq2 = arg0;
        while (sprkbq3 != null) {
            int n;
            sprkbq sprkbq4;
            int n2;
            int n3;
            sprkbq sprkbq5;
            sprkbq sprkbq6;
            int n4;
            sprkbq sprkbq7 = sprkbq2;
            sprkbq sprkbq8 = sprkbq7.spr_u2020_;
            int n5 = sprkbq8 != null ? sprkbq8.spr_u00B6_ : 0;
            int n6 = n5 - (n4 = (sprkbq6 = sprkbq7.spr_u203C_) != null ? sprkbq6.spr_u00B6_ : 0);
            if (n6 == -2) {
                boolean bl;
                sprkbq sprkbq9 = sprkbq6;
                sprkbq5 = sprkbq9.spr_u2020_;
                n3 = sprkbq5 != null ? sprkbq5.spr_u00B6_ : 0;
                n = n3 - (n2 = (sprkbq4 = sprkbq9.spr_u203C_) != null ? sprkbq4.spr_u00B6_ : 0);
                if (n == -1 || n == 0 && !arg1) {
                    this.spr_u2581__u2532_(sprkbq2);
                    bl = arg1;
                } else {
                    assert (n == 1);
                    this.spr_u2542__u2532_(sprkbq6);
                    this.spr_u2581__u2532_(sprkbq2);
                    bl = arg1;
                }
                if (bl) {
                    return;
                }
            } else if (n6 == 2) {
                boolean bl;
                sprkbq sprkbq10 = sprkbq8;
                sprkbq5 = sprkbq10.spr_u2020_;
                n3 = sprkbq5 != null ? sprkbq5.spr_u00B6_ : 0;
                n = n3 - (n2 = (sprkbq4 = sprkbq10.spr_u203C_) != null ? sprkbq4.spr_u00B6_ : 0);
                if (n == 1 || n == 0 && !arg1) {
                    this.spr_u2542__u2532_(sprkbq2);
                    bl = arg1;
                } else {
                    assert (n == -1);
                    this.spr_u2581__u2532_(sprkbq8);
                    this.spr_u2542__u2532_(sprkbq2);
                    bl = arg1;
                }
                if (bl) {
                    return;
                }
            } else if (n6 == 0) {
                sprkbq2.spr_u00B6_ = n5 + 1;
                if (arg1) {
                    return;
                }
            } else {
                assert (n6 == -1 || n6 == 1);
                sprkbq2.spr_u00B6_ = Math.max(n5, n4) + 1;
                if (!arg1) {
                    return;
                }
            }
            sprkbq3 = sprkbq2.spr_u2018_;
        }
    }

   private static int spr_u2545__u2532_(int arg0) {
      int recoveredValue0 = (arg0 >>> 20);
      int recoveredValue1 = (arg0 >>> 12);
      int recoveredValue2 = (recoveredValue0 ^ recoveredValue1);
      int recoveredValue3 = (arg0 ^ recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue3 >>> 7);
      int recoveredValue6 = (recoveredValue3 ^ recoveredValue5);
      int recoveredValue7 = (recoveredValue4 >>> 4);
      int recoveredValue8 = (recoveredValue6 ^ recoveredValue7);
      return (int)(recoveredValue8);
   }

   private void spr_u2328__u2532_() {
      com.spire.presentation.packages.sprkbq[] recoveredValue0 = this.spr_u2019_;
      com.spire.presentation.packages.sprkbq[] recoveredValue1 = com.spire.presentation.packages.sprxeq.spr_u00AC__u2532_((com.spire.presentation.packages.sprkbq[])(recoveredValue0));
      this.spr_u2019_ = recoveredValue1;
      com.spire.presentation.packages.sprkbq[] recoveredValue3 = this.spr_u2019_;
      int recoveredValue4 = recoveredValue3.length;
      int recoveredValue5 = (recoveredValue4 / 2);
      com.spire.presentation.packages.sprkbq[] recoveredValue6 = this.spr_u2019_;
      int recoveredValue7 = recoveredValue6.length;
      int recoveredValue8 = (recoveredValue7 / 4);
      int recoveredValue9 = (recoveredValue5 + recoveredValue8);
      this.spr_u201C_ = recoveredValue9;
      return;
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

   private void spr_u2581__u2532_(com.spire.presentation.packages.sprkbq<K, V> arg0) {
      com.spire.presentation.packages.sprkbq recoveredValue0 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u2020_;
      com.spire.presentation.packages.sprkbq recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprkbq recoveredValue2 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u203C_;
      com.spire.presentation.packages.sprkbq recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprkbq recoveredValue4 = ((com.spire.presentation.packages.sprkbq)(recoveredValue2)).spr_u2020_;
      com.spire.presentation.packages.sprkbq recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkbq recoveredValue6 = ((com.spire.presentation.packages.sprkbq)(recoveredValue2)).spr_u203C_;
      com.spire.presentation.packages.sprkbq recoveredValue7 = recoveredValue6;
      ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u203C_ = recoveredValue5;
      if (recoveredValue5 == null) {
         this.spr_u322F__u20E0__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(arg0), (com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue3));
         ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u2020_ = arg0;
         ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u2018_ = recoveredValue3;
         if (recoveredValue1 == null) {
            if (recoveredValue5 == null) {
               int recoveredValue8 = java.lang.Math.max((int)(0), (int)(0));
               int recoveredValue9 = (recoveredValue8 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue9;
               int recoveredValue10 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue7 == null) {
                  int recoveredValue11 = java.lang.Math.max((int)(recoveredValue10), (int)(0));
                  int recoveredValue12 = (recoveredValue11 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue12;
                  return;
               } else {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
                  int recoveredValue14 = java.lang.Math.max((int)(recoveredValue10), (int)(recoveredValue13));
                  int recoveredValue15 = (recoveredValue14 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue15;
                  return;
               }
            } else {
               int recoveredValue16 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
               int recoveredValue17 = java.lang.Math.max((int)(0), (int)(recoveredValue16));
               int recoveredValue18 = (recoveredValue17 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue18;
               int recoveredValue19 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue7 == null) {
                  int recoveredValue20 = java.lang.Math.max((int)(recoveredValue19), (int)(0));
                  int recoveredValue21 = (recoveredValue20 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue21;
                  return;
               } else {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
                  int recoveredValue23 = java.lang.Math.max((int)(recoveredValue19), (int)(recoveredValue22));
                  int recoveredValue24 = (recoveredValue23 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue24;
                  return;
               }
            }
         } else {
            int recoveredValue25 = ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_;
            if (recoveredValue5 == null) {
               int recoveredValue26 = java.lang.Math.max((int)(recoveredValue25), (int)(0));
               int recoveredValue27 = (recoveredValue26 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue27;
               int recoveredValue28 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue7 == null) {
                  int recoveredValue29 = java.lang.Math.max((int)(recoveredValue28), (int)(0));
                  int recoveredValue30 = (recoveredValue29 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue30;
                  return;
               } else {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
                  int recoveredValue32 = java.lang.Math.max((int)(recoveredValue28), (int)(recoveredValue31));
                  int recoveredValue33 = (recoveredValue32 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue33;
                  return;
               }
            } else {
               int recoveredValue34 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
               int recoveredValue35 = java.lang.Math.max((int)(recoveredValue25), (int)(recoveredValue34));
               int recoveredValue36 = (recoveredValue35 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue36;
               int recoveredValue37 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue7 == null) {
                  int recoveredValue38 = java.lang.Math.max((int)(recoveredValue37), (int)(0));
                  int recoveredValue39 = (recoveredValue38 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue39;
                  return;
               } else {
                  int recoveredValue40 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
                  int recoveredValue41 = java.lang.Math.max((int)(recoveredValue37), (int)(recoveredValue40));
                  int recoveredValue42 = (recoveredValue41 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue42;
                  return;
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u2018_ = arg0;
         this.spr_u322F__u20E0__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(arg0), (com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue3));
         ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u2020_ = arg0;
         ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u2018_ = recoveredValue3;
         if (recoveredValue1 == null) {
            if (recoveredValue5 == null) {
               int recoveredValue43 = java.lang.Math.max((int)(0), (int)(0));
               int recoveredValue44 = (recoveredValue43 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue44;
               int recoveredValue45 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue7 == null) {
                  int recoveredValue46 = java.lang.Math.max((int)(recoveredValue45), (int)(0));
                  int recoveredValue47 = (recoveredValue46 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue47;
                  return;
               } else {
                  int recoveredValue48 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
                  int recoveredValue49 = java.lang.Math.max((int)(recoveredValue45), (int)(recoveredValue48));
                  int recoveredValue50 = (recoveredValue49 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue50;
                  return;
               }
            } else {
               int recoveredValue51 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
               int recoveredValue52 = java.lang.Math.max((int)(0), (int)(recoveredValue51));
               int recoveredValue53 = (recoveredValue52 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue53;
               int recoveredValue54 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue7 == null) {
                  int recoveredValue55 = java.lang.Math.max((int)(recoveredValue54), (int)(0));
                  int recoveredValue56 = (recoveredValue55 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue56;
                  return;
               } else {
                  int recoveredValue57 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
                  int recoveredValue58 = java.lang.Math.max((int)(recoveredValue54), (int)(recoveredValue57));
                  int recoveredValue59 = (recoveredValue58 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue59;
                  return;
               }
            }
         } else {
            int recoveredValue60 = ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_;
            if (recoveredValue5 == null) {
               int recoveredValue61 = java.lang.Math.max((int)(recoveredValue60), (int)(0));
               int recoveredValue62 = (recoveredValue61 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue62;
               int recoveredValue63 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue7 == null) {
                  int recoveredValue64 = java.lang.Math.max((int)(recoveredValue63), (int)(0));
                  int recoveredValue65 = (recoveredValue64 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue65;
                  return;
               } else {
                  int recoveredValue66 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
                  int recoveredValue67 = java.lang.Math.max((int)(recoveredValue63), (int)(recoveredValue66));
                  int recoveredValue68 = (recoveredValue67 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue68;
                  return;
               }
            } else {
               int recoveredValue69 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
               int recoveredValue70 = java.lang.Math.max((int)(recoveredValue60), (int)(recoveredValue69));
               int recoveredValue71 = (recoveredValue70 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue71;
               int recoveredValue72 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue7 == null) {
                  int recoveredValue73 = java.lang.Math.max((int)(recoveredValue72), (int)(0));
                  int recoveredValue74 = (recoveredValue73 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue74;
                  return;
               } else {
                  int recoveredValue75 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
                  int recoveredValue76 = java.lang.Math.max((int)(recoveredValue72), (int)(recoveredValue75));
                  int recoveredValue77 = (recoveredValue76 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_ = recoveredValue77;
                  return;
               }
            }
         }
      }
   }

   private void spr_u2542__u2532_(com.spire.presentation.packages.sprkbq<K, V> arg0) {
      com.spire.presentation.packages.sprkbq recoveredValue0 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u2020_;
      com.spire.presentation.packages.sprkbq recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprkbq recoveredValue2 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u203C_;
      com.spire.presentation.packages.sprkbq recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprkbq recoveredValue4 = ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u2020_;
      com.spire.presentation.packages.sprkbq recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkbq recoveredValue6 = ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u203C_;
      com.spire.presentation.packages.sprkbq recoveredValue7 = recoveredValue6;
      ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u2020_ = recoveredValue6;
      if (recoveredValue7 == null) {
         this.spr_u322F__u20E0__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(arg0), (com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue1));
         ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u203C_ = arg0;
         ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u2018_ = recoveredValue1;
         if (recoveredValue3 == null) {
            if (recoveredValue7 == null) {
               int recoveredValue8 = java.lang.Math.max((int)(0), (int)(0));
               int recoveredValue9 = (recoveredValue8 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue9;
               int recoveredValue10 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue5 == null) {
                  int recoveredValue11 = java.lang.Math.max((int)(recoveredValue10), (int)(0));
                  int recoveredValue12 = (recoveredValue11 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue12;
                  return;
               } else {
                  int recoveredValue13 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
                  int recoveredValue14 = java.lang.Math.max((int)(recoveredValue10), (int)(recoveredValue13));
                  int recoveredValue15 = (recoveredValue14 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue15;
                  return;
               }
            } else {
               int recoveredValue16 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
               int recoveredValue17 = java.lang.Math.max((int)(0), (int)(recoveredValue16));
               int recoveredValue18 = (recoveredValue17 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue18;
               int recoveredValue19 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue5 == null) {
                  int recoveredValue20 = java.lang.Math.max((int)(recoveredValue19), (int)(0));
                  int recoveredValue21 = (recoveredValue20 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue21;
                  return;
               } else {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
                  int recoveredValue23 = java.lang.Math.max((int)(recoveredValue19), (int)(recoveredValue22));
                  int recoveredValue24 = (recoveredValue23 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue24;
                  return;
               }
            }
         } else {
            int recoveredValue25 = ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_;
            if (recoveredValue7 == null) {
               int recoveredValue26 = java.lang.Math.max((int)(recoveredValue25), (int)(0));
               int recoveredValue27 = (recoveredValue26 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue27;
               int recoveredValue28 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue5 == null) {
                  int recoveredValue29 = java.lang.Math.max((int)(recoveredValue28), (int)(0));
                  int recoveredValue30 = (recoveredValue29 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue30;
                  return;
               } else {
                  int recoveredValue31 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
                  int recoveredValue32 = java.lang.Math.max((int)(recoveredValue28), (int)(recoveredValue31));
                  int recoveredValue33 = (recoveredValue32 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue33;
                  return;
               }
            } else {
               int recoveredValue34 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
               int recoveredValue35 = java.lang.Math.max((int)(recoveredValue25), (int)(recoveredValue34));
               int recoveredValue36 = (recoveredValue35 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue36;
               int recoveredValue37 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue5 == null) {
                  int recoveredValue38 = java.lang.Math.max((int)(recoveredValue37), (int)(0));
                  int recoveredValue39 = (recoveredValue38 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue39;
                  return;
               } else {
                  int recoveredValue40 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
                  int recoveredValue41 = java.lang.Math.max((int)(recoveredValue37), (int)(recoveredValue40));
                  int recoveredValue42 = (recoveredValue41 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue42;
                  return;
               }
            }
         }
      } else {
         ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u2018_ = arg0;
         this.spr_u322F__u20E0__u2532_((com.spire.presentation.packages.sprkbq<K, V>)(arg0), (com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue1));
         ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u203C_ = arg0;
         ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u2018_ = recoveredValue1;
         if (recoveredValue3 == null) {
            if (recoveredValue7 == null) {
               int recoveredValue43 = java.lang.Math.max((int)(0), (int)(0));
               int recoveredValue44 = (recoveredValue43 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue44;
               int recoveredValue45 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue5 == null) {
                  int recoveredValue46 = java.lang.Math.max((int)(recoveredValue45), (int)(0));
                  int recoveredValue47 = (recoveredValue46 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue47;
                  return;
               } else {
                  int recoveredValue48 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
                  int recoveredValue49 = java.lang.Math.max((int)(recoveredValue45), (int)(recoveredValue48));
                  int recoveredValue50 = (recoveredValue49 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue50;
                  return;
               }
            } else {
               int recoveredValue51 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
               int recoveredValue52 = java.lang.Math.max((int)(0), (int)(recoveredValue51));
               int recoveredValue53 = (recoveredValue52 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue53;
               int recoveredValue54 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue5 == null) {
                  int recoveredValue55 = java.lang.Math.max((int)(recoveredValue54), (int)(0));
                  int recoveredValue56 = (recoveredValue55 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue56;
                  return;
               } else {
                  int recoveredValue57 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
                  int recoveredValue58 = java.lang.Math.max((int)(recoveredValue54), (int)(recoveredValue57));
                  int recoveredValue59 = (recoveredValue58 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue59;
                  return;
               }
            }
         } else {
            int recoveredValue60 = ((com.spire.presentation.packages.sprkbq)(recoveredValue3)).spr_u00B6_;
            if (recoveredValue7 == null) {
               int recoveredValue61 = java.lang.Math.max((int)(recoveredValue60), (int)(0));
               int recoveredValue62 = (recoveredValue61 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue62;
               int recoveredValue63 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue5 == null) {
                  int recoveredValue64 = java.lang.Math.max((int)(recoveredValue63), (int)(0));
                  int recoveredValue65 = (recoveredValue64 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue65;
                  return;
               } else {
                  int recoveredValue66 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
                  int recoveredValue67 = java.lang.Math.max((int)(recoveredValue63), (int)(recoveredValue66));
                  int recoveredValue68 = (recoveredValue67 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue68;
                  return;
               }
            } else {
               int recoveredValue69 = ((com.spire.presentation.packages.sprkbq)(recoveredValue7)).spr_u00B6_;
               int recoveredValue70 = java.lang.Math.max((int)(recoveredValue60), (int)(recoveredValue69));
               int recoveredValue71 = (recoveredValue70 + 1);
               ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_ = recoveredValue71;
               int recoveredValue72 = ((com.spire.presentation.packages.sprkbq)(arg0)).spr_u00B6_;
               if (recoveredValue5 == null) {
                  int recoveredValue73 = java.lang.Math.max((int)(recoveredValue72), (int)(0));
                  int recoveredValue74 = (recoveredValue73 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue74;
                  return;
               } else {
                  int recoveredValue75 = ((com.spire.presentation.packages.sprkbq)(recoveredValue5)).spr_u00B6_;
                  int recoveredValue76 = java.lang.Math.max((int)(recoveredValue72), (int)(recoveredValue75));
                  int recoveredValue77 = (recoveredValue76 + 1);
                  ((com.spire.presentation.packages.sprkbq)(recoveredValue1)).spr_u00B6_ = recoveredValue77;
                  return;
               }
            }
         }
      }
   }


   public sprxeq(java.util.Comparator<? super K> arg0) {
      super();
      this.spr_u2026_ = 0;
      this.spr_u2020_ = 0;
      if (arg0 == null) {
         java.util.Comparator recoveredValue0 = com.spire.presentation.packages.sprxeq.spr_u201D_;
         this.spr_u00B6_ = (java.util.Comparator<? super K>)(recoveredValue0);
         com.spire.presentation.packages.sprkbq recoveredValue2 = new com.spire.presentation.packages.sprkbq();
         this.spr_u2018_ = (com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue2);
         com.spire.presentation.packages.sprkbq[] recoveredValue3 = new com.spire.presentation.packages.sprkbq[16];
         this.spr_u2019_ = (com.spire.presentation.packages.sprkbq<K, V>[])(recoveredValue3);
         com.spire.presentation.packages.sprkbq[] recoveredValue4 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2019_;
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = (recoveredValue5 / 2);
         com.spire.presentation.packages.sprkbq[] recoveredValue7 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2019_;
         int recoveredValue8 = recoveredValue7.length;
         int recoveredValue9 = (recoveredValue8 / 4);
         int recoveredValue10 = (recoveredValue6 + recoveredValue9);
         this.spr_u201C_ = recoveredValue10;
         return;
      } else {
         this.spr_u00B6_ = (java.util.Comparator<? super K>)(arg0);
         com.spire.presentation.packages.sprkbq recoveredValue12 = new com.spire.presentation.packages.sprkbq();
         this.spr_u2018_ = (com.spire.presentation.packages.sprkbq<K, V>)(recoveredValue12);
         com.spire.presentation.packages.sprkbq[] recoveredValue13 = new com.spire.presentation.packages.sprkbq[16];
         this.spr_u2019_ = (com.spire.presentation.packages.sprkbq<K, V>[])(recoveredValue13);
         com.spire.presentation.packages.sprkbq[] recoveredValue14 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2019_;
         int recoveredValue15 = recoveredValue14.length;
         int recoveredValue16 = (recoveredValue15 / 2);
         com.spire.presentation.packages.sprkbq[] recoveredValue17 = ((com.spire.presentation.packages.sprxeq)(this)).spr_u2019_;
         int recoveredValue18 = recoveredValue17.length;
         int recoveredValue19 = (recoveredValue18 / 4);
         int recoveredValue20 = (recoveredValue16 + recoveredValue19);
         this.spr_u201C_ = recoveredValue20;
         return;
      }
   }

   public sprxeq() {
      java.util.Comparator recoveredValue0 = com.spire.presentation.packages.sprxeq.spr_u201D_;
      this((java.util.Comparator)(recoveredValue0));
      return;
   }
}
