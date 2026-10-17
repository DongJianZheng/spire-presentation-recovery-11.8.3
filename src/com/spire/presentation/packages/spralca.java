package com.spire.presentation.packages;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

@Deprecated
public abstract class spralca<T extends spralca<T>> {
   public int spr_u2026_;
   private static transient volatile HashMap<Class, Object> spr_u203C_ = new LinkedHashMap<>();
   public String spr_u201D_;
   private static transient volatile HashMap<Class, Boolean> spr_u2031_ = new LinkedHashMap<>();

   public spralca() {
   }

   public static void spr_u2555__u2157_/* $VF was: spr╕⅗ */(Class oclass) {
      Field[] afield;
      int i = (afield = oclass.getDeclaredFields()).length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         Field field;
         if (Modifier.isStatic((field = afield[j]).getModifiers()) && field.getType().isAssignableFrom(oclass)) {
            field.setAccessible(true);

            try {
               ((spralca)field.get(null)).spr_u201D_ = field.getName();
            } catch (IllegalAccessException illegalaccessexception) {
               sprvsca.spr_u2120__u2158_/* $VF was: spr℠⅘ */(illegalaccessexception.toString(), illegalaccessexception);
            }
         }
      }
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object instanceof Number) {
         return this.spr_u2026_ == ((Number)object).intValue();
      } else {
         return object instanceof spralca ? this.spr_u2026_ == ((spralca)object).spr_u2026_ : false;
      }
   }

   public static <T extends spralca<T>> T spr_u2521__u2157_/* $VF was: spr┡⅗ */(int i, Class<T> oclass) {
      return spr_u251A__u2158_/* $VF was: spr┚⅘ */(i, oclass);
   }

   public java.lang.String spr_u232D__uFEFF__u2014_() {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.spralca)(this)).spr_u201D_;
      if (recoveredValue0 != null) {
         java.lang.String recoveredValue1 = ((com.spire.presentation.packages.spralca)(this)).spr_u201D_;
         return (java.lang.String)(recoveredValue1);
      } else {
         java.lang.Class recoveredValue2 = ((java.lang.Object)(this)).getClass();
         java.lang.Class recoveredValue3 = recoveredValue2;
         java.util.HashMap recoveredValue4 = com.spire.presentation.packages.spralca.spr_u203C_;
         java.lang.Object recoveredValue5 = ((java.util.HashMap)(recoveredValue4)).get((java.lang.Object)(recoveredValue3));
         java.util.HashSet recoveredValue6 = (java.util.HashSet)((java.lang.Object)(recoveredValue5));
         java.util.HashSet recoveredValue7 = recoveredValue6;
         java.lang.String recoveredValue8 = "";
         ((com.spire.presentation.packages.spralca)(this)).spr_u201D_ = recoveredValue8;
         if (recoveredValue6 == null) {
            java.lang.String recoveredValue9 = ((com.spire.presentation.packages.spralca)(this)).spr_u201D_;
            return (java.lang.String)(recoveredValue9);
         } else {
            java.lang.Class recoveredValue10 = ((java.lang.Object)(this)).getClass();
            boolean recoveredValue11 = com.spire.presentation.packages.spralca.spr_u3180__u2157_((java.lang.Class)(recoveredValue10));
            java.lang.String recoveredValue12 = this.spr_u250F__u2157_((java.util.HashSet<T>)(recoveredValue7), (boolean)(recoveredValue11));
            ((com.spire.presentation.packages.spralca)(this)).spr_u201D_ = recoveredValue12;
            java.lang.String recoveredValue13 = ((com.spire.presentation.packages.spralca)(this)).spr_u201D_;
            return (java.lang.String)(recoveredValue13);
         }
      }
   }

   public static <T extends spralca<T>> Iterable<T> spr_u2536__u2157_/* $VF was: spr┶⅗ */(Class<T> oclass) {
      throw new sprrdia();
   }

   public T spr_u2023__u2157_/* $VF was: spr‣⅗ */(T spralca) {
      return this.spr_u00B6__u2158_/* $VF was: spr¶⅘ */(spralca.spr_u2026_ & this.spr_u2026_);
   }

   @Override
   public int hashCode() {
      return this.spr_u2026_ ^ this.spr_u2026_ >>> 32;
   }

   public static <T extends spralca<T>> Boolean spr_uFE3C__u2157_/* $VF was: spr︼⅗ */(Class<T> oclass, Object object) {
      for (Object __recoveredObject85 : (HashSet)spr_u203C_.get(oclass)) { spralca spralca = (spralca)__recoveredObject85;
         if (object instanceof spralca) {
            if (spralca.equals((spralca)object)) {
               return true;
            }
         } else if (object instanceof Number) {
            if (spralca.spr_u2026_ == ((Number)object).intValue()) {
               return true;
            }
         } else {
            if (!(object instanceof String)) {
               throw new IllegalStateException(sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2-(9!l-?d\"+8d8=<!l\u0006-7)\u0001\"1!hl\r\"0)#)6l+>d\u001f0>-\"#"));
            }

            if (spralca.spr_u201D_.equals((String)object)) {
               return true;
            }
         }
      }

      return false;
   }

   public String spr_u2591__u2157_/* $VF was: spr░⅗ */() {
      return new StringBuilder()
         .insert(0, this.getClass().getSimpleName())
         .append("{")
         .append(sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("mzwn~&"))
         .append(this.spr_u2026_)
         .append(sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("`d\"%!!qc"))
         .append(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
         .append('\'')
         .append('}')
         .toString();
   }

   public T spr_u258D__u2157_/* $VF was: spr▍⅗ */(T spralca) {
      return this.spr_u00B6__u2158_/* $VF was: spr¶⅘ */(spralca.spr_u2026_ ^ this.spr_u2026_);
   }

   public T spr_u224B__u2158_/* $VF was: spr≋⅘ */(T spralca) {
      return this.spr_u00B6__u2158_/* $VF was: spr¶⅘ */(spralca.spr_u2026_ | this.spr_u2026_);
   }

   public static boolean spr_u3180__u2157_/* $VF was: sprㆀ⅗ */(Class oclass) {
      Boolean obool;
      if ((obool = spr_u2031_.get(oclass)) == null) {
         obool = oclass.getAnnotation(sprtwa.class) != null;
         spr_u2031_.put(oclass, obool);
      }

      return obool;
   }

   @Override
   public String toString() {
      return this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   public spralca(int i) {
      this.spr_u2026_ = i;
      this.spr_u244A__u2158_/* $VF was: spr⑊⅘ */(this);
   }

   private T spr_u00B6__u2158_(int arg0) {
      return (T)spr_u251A__u2158_(arg0, this.getClass());
   }

   private static <T extends com.spire.presentation.packages.spralca<T>> T spr_u251A__u2158_(int arg0, java.lang.Class<T> arg1) {
      com.spire.presentation.packages.spralca recoveredValue0 = com.spire.presentation.packages.spralca.spr_u2446__u2532_((java.lang.Class)(arg1));
      recoveredValue0.spr_u2026_ = arg0;
      return (T)(recoveredValue0);
   }

   private void spr_u244A__u2158_(com.spire.presentation.packages.spralca arg0) {
      java.lang.Class recoveredValue0 = ((java.lang.Object)(arg0)).getClass();
      java.lang.Class recoveredValue1 = recoveredValue0;
      java.util.HashMap recoveredValue2 = com.spire.presentation.packages.spralca.spr_u203C_;
      java.lang.Object recoveredValue3 = ((java.util.HashMap)(recoveredValue2)).get((java.lang.Object)(recoveredValue1));
      java.lang.Object recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != null) {
         java.util.HashSet recoveredValue5 = (java.util.HashSet)(recoveredValue4);
         boolean recoveredValue6 = ((java.util.HashSet)(recoveredValue5)).add((java.lang.Object)(arg0));
         return;
      } else {
         java.util.LinkedHashSet recoveredValue8 = new java.util.LinkedHashSet();
         java.util.LinkedHashSet recoveredValue9 = recoveredValue8;
         java.util.HashMap recoveredValue10 = com.spire.presentation.packages.spralca.spr_u203C_;
         java.lang.Object recoveredValue11 = ((java.util.HashMap)(recoveredValue10)).put((java.lang.Object)(recoveredValue1), (java.lang.Object)(recoveredValue9));
         java.util.HashSet recoveredValue12 = (java.util.HashSet)(recoveredValue9);
         boolean recoveredValue13 = ((java.util.HashSet)(recoveredValue12)).add((java.lang.Object)(arg0));
         return;
      }
   }

   private java.lang.String spr_u250F__u2157_(java.util.HashSet<T> arg0, boolean arg1) {
      java.util.LinkedHashSet recoveredValue1 = new java.util.LinkedHashSet();
      java.util.LinkedHashSet recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.spralca)(this)).spr_u2026_;
      int recoveredValue4 = recoveredValue3;
      java.util.Iterator recoveredValue5 = ((java.util.HashSet)(arg0)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue4);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            if ((arg1 ? 1 : 0) == 0) {
               java.lang.Object recoveredValue18;
               joinrecoveredValue10: {
         if (recoveredValue7 == 0) {
                  recoveredValue18 = (java.lang.Object)(recoveredValue6);
                  break joinrecoveredValue10;
               } else {
                  com.spire.presentation.packages.spralca recoveredValue12 = this.spr_u00B6__u2158_((int)(recoveredValue7));
                  com.spire.presentation.packages.spralca recoveredValue13 = recoveredValue12;
                  long recoveredValue14 = (long)(recoveredValue7);
                  java.lang.String recoveredValue15 = java.lang.Long.toString((long)(recoveredValue14));
                  ((com.spire.presentation.packages.spralca)(recoveredValue13)).spr_u201D_ = recoveredValue15;
                  boolean recoveredValue16 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue13));
                  recoveredValue18 = (java.lang.Object)(recoveredValue13);
                  break joinrecoveredValue10;
               }
               }
               java.lang.StringBuilder recoveredValue20 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue21 = recoveredValue20;
               java.util.Iterator recoveredValue22 = ((java.util.HashSet)(recoveredValue2)).iterator();
               java.util.Iterator recoveredValue23 = recoveredValue22;
               java.util.Iterator recoveredValue24 = (java.util.Iterator)(recoveredValue22);
               looprecoveredValue25: while (true) {
                  boolean recoveredValue26 = ((java.util.Iterator)(recoveredValue24)).hasNext();
                  if ((recoveredValue26 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue27 = ((java.lang.StringBuilder)(recoveredValue21)).toString();
                     return (java.lang.String)(recoveredValue27);
                  } else {
                     java.lang.Object recoveredValue28 = ((java.util.Iterator)(recoveredValue23)).next();
                     com.spire.presentation.packages.spralca recoveredValue29 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue28));
                     com.spire.presentation.packages.spralca recoveredValue30 = recoveredValue29;
                     java.lang.String recoveredValue31 = ((com.spire.presentation.packages.spralca)(recoveredValue30)).spr_u201D_;
                     java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue21)).append((java.lang.String)(recoveredValue31));
                     boolean recoveredValue33 = ((java.util.Iterator)(recoveredValue23)).hasNext();
                     if ((recoveredValue33 ? 1 : 0) != 0) {
                        java.lang.String recoveredValue34 = "7;";
                        java.lang.String recoveredValue35 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
                        java.lang.StringBuilder recoveredValue36 = ((java.lang.StringBuilder)(recoveredValue21)).append((java.lang.String)(recoveredValue35));
                        java.util.Iterator recoveredValue37 = (java.util.Iterator)(recoveredValue23);
                        recoveredValue24 = recoveredValue37;
                        continue looprecoveredValue25;
                     } else {
                        java.lang.String recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue21)).toString();
                        return (java.lang.String)(recoveredValue38);
                     }
                  }
               }
            } else {
               int recoveredValue39 = ((java.util.HashSet)(recoveredValue2)).size();
               if (recoveredValue39 != 0) {
                  java.lang.Object recoveredValue48;
                  joinrecoveredValue40: {
            if (recoveredValue7 == 0) {
                     recoveredValue48 = (java.lang.Object)(recoveredValue6);
                     break joinrecoveredValue40;
                  } else {
                     com.spire.presentation.packages.spralca recoveredValue42 = this.spr_u00B6__u2158_((int)(recoveredValue7));
                     com.spire.presentation.packages.spralca recoveredValue43 = recoveredValue42;
                     long recoveredValue44 = (long)(recoveredValue7);
                     java.lang.String recoveredValue45 = java.lang.Long.toString((long)(recoveredValue44));
                     ((com.spire.presentation.packages.spralca)(recoveredValue43)).spr_u201D_ = recoveredValue45;
                     boolean recoveredValue46 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue43));
                     recoveredValue48 = (java.lang.Object)(recoveredValue43);
                     break joinrecoveredValue40;
                  }
                  }
                  java.lang.StringBuilder recoveredValue50 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue51 = recoveredValue50;
                  java.util.Iterator recoveredValue52 = ((java.util.HashSet)(recoveredValue2)).iterator();
                  java.util.Iterator recoveredValue53 = recoveredValue52;
                  java.util.Iterator recoveredValue54 = (java.util.Iterator)(recoveredValue52);
                  looprecoveredValue55: while (true) {
                     boolean recoveredValue56 = ((java.util.Iterator)(recoveredValue54)).hasNext();
                     if ((recoveredValue56 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue51)).toString();
                        return (java.lang.String)(recoveredValue57);
                     } else {
                        java.lang.Object recoveredValue58 = ((java.util.Iterator)(recoveredValue53)).next();
                        com.spire.presentation.packages.spralca recoveredValue59 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue58));
                        com.spire.presentation.packages.spralca recoveredValue60 = recoveredValue59;
                        java.lang.String recoveredValue61 = ((com.spire.presentation.packages.spralca)(recoveredValue60)).spr_u201D_;
                        java.lang.StringBuilder recoveredValue62 = ((java.lang.StringBuilder)(recoveredValue51)).append((java.lang.String)(recoveredValue61));
                        boolean recoveredValue63 = ((java.util.Iterator)(recoveredValue53)).hasNext();
                        if ((recoveredValue63 ? 1 : 0) != 0) {
                           java.lang.String recoveredValue64 = "7;";
                           java.lang.String recoveredValue65 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue64));
                           java.lang.StringBuilder recoveredValue66 = ((java.lang.StringBuilder)(recoveredValue51)).append((java.lang.String)(recoveredValue65));
                           java.util.Iterator recoveredValue67 = (java.util.Iterator)(recoveredValue53);
                           recoveredValue54 = recoveredValue67;
                           continue looprecoveredValue55;
                        } else {
                           java.lang.String recoveredValue68 = ((java.lang.StringBuilder)(recoveredValue51)).toString();
                           return (java.lang.String)(recoveredValue68);
                        }
                     }
                  }
               } else {
                  java.util.Iterator recoveredValue69 = ((java.util.HashSet)(arg0)).iterator();
                  java.util.Iterator recoveredValue70 = recoveredValue69;
                  int recoveredValue71 = (int)(recoveredValue7);
                  looprecoveredValue72: while (true) {
                     boolean recoveredValue73 = ((java.util.Iterator)(recoveredValue70)).hasNext();
                     if ((recoveredValue73 ? 1 : 0) == 0) {
                        java.lang.Object recoveredValue82;
                        joinrecoveredValue74: {
                  if (recoveredValue71 == 0) {
                           recoveredValue82 = (java.lang.Object)(recoveredValue70);
                           break joinrecoveredValue74;
                        } else {
                           com.spire.presentation.packages.spralca recoveredValue76 = this.spr_u00B6__u2158_((int)(recoveredValue71));
                           com.spire.presentation.packages.spralca recoveredValue77 = recoveredValue76;
                           long recoveredValue78 = (long)(recoveredValue71);
                           java.lang.String recoveredValue79 = java.lang.Long.toString((long)(recoveredValue78));
                           ((com.spire.presentation.packages.spralca)(recoveredValue77)).spr_u201D_ = recoveredValue79;
                           boolean recoveredValue80 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue77));
                           recoveredValue82 = (java.lang.Object)(recoveredValue77);
                           break joinrecoveredValue74;
                        }
                        }
                        java.lang.StringBuilder recoveredValue84 = new java.lang.StringBuilder();
                        java.lang.StringBuilder recoveredValue85 = recoveredValue84;
                        java.util.Iterator recoveredValue86 = ((java.util.HashSet)(recoveredValue2)).iterator();
                        java.util.Iterator recoveredValue87 = recoveredValue86;
                        java.util.Iterator recoveredValue88 = (java.util.Iterator)(recoveredValue86);
                        looprecoveredValue89: while (true) {
                           boolean recoveredValue90 = ((java.util.Iterator)(recoveredValue88)).hasNext();
                           if ((recoveredValue90 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue91 = ((java.lang.StringBuilder)(recoveredValue85)).toString();
                              return (java.lang.String)(recoveredValue91);
                           } else {
                              java.lang.Object recoveredValue92 = ((java.util.Iterator)(recoveredValue87)).next();
                              com.spire.presentation.packages.spralca recoveredValue93 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue92));
                              com.spire.presentation.packages.spralca recoveredValue94 = recoveredValue93;
                              java.lang.String recoveredValue95 = ((com.spire.presentation.packages.spralca)(recoveredValue94)).spr_u201D_;
                              java.lang.StringBuilder recoveredValue96 = ((java.lang.StringBuilder)(recoveredValue85)).append((java.lang.String)(recoveredValue95));
                              boolean recoveredValue97 = ((java.util.Iterator)(recoveredValue87)).hasNext();
                              if ((recoveredValue97 ? 1 : 0) != 0) {
                                 java.lang.String recoveredValue98 = "7;";
                                 java.lang.String recoveredValue99 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue98));
                                 java.lang.StringBuilder recoveredValue100 = ((java.lang.StringBuilder)(recoveredValue85)).append((java.lang.String)(recoveredValue99));
                                 java.util.Iterator recoveredValue101 = (java.util.Iterator)(recoveredValue87);
                                 recoveredValue88 = recoveredValue101;
                                 continue looprecoveredValue89;
                              } else {
                                 java.lang.String recoveredValue102 = ((java.lang.StringBuilder)(recoveredValue85)).toString();
                                 return (java.lang.String)(recoveredValue102);
                              }
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue103 = ((java.util.Iterator)(recoveredValue70)).next();
                        com.spire.presentation.packages.spralca recoveredValue104 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue103));
                        com.spire.presentation.packages.spralca recoveredValue105 = recoveredValue104;
                        if (((java.lang.Object)(this)) == ((java.lang.Object)(recoveredValue105))) {
                           int recoveredValue106 = (int)(recoveredValue71);
                           recoveredValue71 = recoveredValue106;
                           continue looprecoveredValue72;
                        } else {
                           int recoveredValue107 = ((com.spire.presentation.packages.spralca)(recoveredValue105)).spr_u2026_;
                           if (recoveredValue107 == 0) {
                              int recoveredValue108 = (int)(recoveredValue71);
                              recoveredValue71 = recoveredValue108;
                              continue looprecoveredValue72;
                           } else {
                              int recoveredValue109 = ((com.spire.presentation.packages.spralca)(recoveredValue105)).spr_u2026_;
                              int recoveredValue110 = (recoveredValue71 & recoveredValue109);
                              int recoveredValue111 = ((com.spire.presentation.packages.spralca)(recoveredValue105)).spr_u2026_;
                              if (recoveredValue110 != recoveredValue111) {
                                 int recoveredValue112 = (int)(recoveredValue71);
                                 recoveredValue71 = recoveredValue112;
                                 continue looprecoveredValue72;
                              } else {
                                 boolean recoveredValue113 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue105));
                                 int recoveredValue114 = ((com.spire.presentation.packages.spralca)(recoveredValue105)).spr_u2026_;
                                 int recoveredValue115 = (recoveredValue71 ^ recoveredValue114);
                                 int recoveredValue116 = recoveredValue115;
                                 int recoveredValue117 = (int)(recoveredValue116);
                                 recoveredValue71 = recoveredValue117;
                                 continue looprecoveredValue72;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue118 = ((java.util.Iterator)(recoveredValue6)).next();
            com.spire.presentation.packages.spralca recoveredValue119 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue118));
            com.spire.presentation.packages.spralca recoveredValue120 = recoveredValue119;
            if (((java.lang.Object)(this)) == ((java.lang.Object)(recoveredValue120))) {
               boolean recoveredValue121 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue120));
               int recoveredValue122 = ((com.spire.presentation.packages.spralca)(recoveredValue120)).spr_u2026_;
               int recoveredValue123 = (recoveredValue7 ^ recoveredValue122);
               int recoveredValue124 = recoveredValue123;
               if ((arg1 ? 1 : 0) == 0) {
                  java.lang.Object recoveredValue133;
                  joinrecoveredValue125: {
            if (recoveredValue124 == 0) {
                     recoveredValue133 = (java.lang.Object)(recoveredValue6);
                     break joinrecoveredValue125;
                  } else {
                     com.spire.presentation.packages.spralca recoveredValue127 = this.spr_u00B6__u2158_((int)(recoveredValue124));
                     com.spire.presentation.packages.spralca recoveredValue128 = recoveredValue127;
                     long recoveredValue129 = (long)(recoveredValue124);
                     java.lang.String recoveredValue130 = java.lang.Long.toString((long)(recoveredValue129));
                     ((com.spire.presentation.packages.spralca)(recoveredValue128)).spr_u201D_ = recoveredValue130;
                     boolean recoveredValue131 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue128));
                     recoveredValue133 = (java.lang.Object)(recoveredValue128);
                     break joinrecoveredValue125;
                  }
                  }
                  java.lang.StringBuilder recoveredValue135 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue136 = recoveredValue135;
                  java.util.Iterator recoveredValue137 = ((java.util.HashSet)(recoveredValue2)).iterator();
                  java.util.Iterator recoveredValue138 = recoveredValue137;
                  java.util.Iterator recoveredValue139 = (java.util.Iterator)(recoveredValue137);
                  looprecoveredValue140: while (true) {
                     boolean recoveredValue141 = ((java.util.Iterator)(recoveredValue139)).hasNext();
                     if ((recoveredValue141 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue136)).toString();
                        return (java.lang.String)(recoveredValue142);
                     } else {
                        java.lang.Object recoveredValue143 = ((java.util.Iterator)(recoveredValue138)).next();
                        com.spire.presentation.packages.spralca recoveredValue144 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue143));
                        com.spire.presentation.packages.spralca recoveredValue145 = recoveredValue144;
                        java.lang.String recoveredValue146 = ((com.spire.presentation.packages.spralca)(recoveredValue145)).spr_u201D_;
                        java.lang.StringBuilder recoveredValue147 = ((java.lang.StringBuilder)(recoveredValue136)).append((java.lang.String)(recoveredValue146));
                        boolean recoveredValue148 = ((java.util.Iterator)(recoveredValue138)).hasNext();
                        if ((recoveredValue148 ? 1 : 0) != 0) {
                           java.lang.String recoveredValue149 = "7;";
                           java.lang.String recoveredValue150 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue149));
                           java.lang.StringBuilder recoveredValue151 = ((java.lang.StringBuilder)(recoveredValue136)).append((java.lang.String)(recoveredValue150));
                           java.util.Iterator recoveredValue152 = (java.util.Iterator)(recoveredValue138);
                           recoveredValue139 = recoveredValue152;
                           continue looprecoveredValue140;
                        } else {
                           java.lang.String recoveredValue153 = ((java.lang.StringBuilder)(recoveredValue136)).toString();
                           return (java.lang.String)(recoveredValue153);
                        }
                     }
                  }
               } else {
                  int recoveredValue154 = ((java.util.HashSet)(recoveredValue2)).size();
                  if (recoveredValue154 != 0) {
                     java.lang.Object recoveredValue163;
                     joinrecoveredValue155: {
               if (recoveredValue124 == 0) {
                        recoveredValue163 = (java.lang.Object)(recoveredValue6);
                        break joinrecoveredValue155;
                     } else {
                        com.spire.presentation.packages.spralca recoveredValue157 = this.spr_u00B6__u2158_((int)(recoveredValue124));
                        com.spire.presentation.packages.spralca recoveredValue158 = recoveredValue157;
                        long recoveredValue159 = (long)(recoveredValue124);
                        java.lang.String recoveredValue160 = java.lang.Long.toString((long)(recoveredValue159));
                        ((com.spire.presentation.packages.spralca)(recoveredValue158)).spr_u201D_ = recoveredValue160;
                        boolean recoveredValue161 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue158));
                        recoveredValue163 = (java.lang.Object)(recoveredValue158);
                        break joinrecoveredValue155;
                     }
                     }
                     java.lang.StringBuilder recoveredValue165 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue166 = recoveredValue165;
                     java.util.Iterator recoveredValue167 = ((java.util.HashSet)(recoveredValue2)).iterator();
                     java.util.Iterator recoveredValue168 = recoveredValue167;
                     java.util.Iterator recoveredValue169 = (java.util.Iterator)(recoveredValue167);
                     looprecoveredValue170: while (true) {
                        boolean recoveredValue171 = ((java.util.Iterator)(recoveredValue169)).hasNext();
                        if ((recoveredValue171 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue172 = ((java.lang.StringBuilder)(recoveredValue166)).toString();
                           return (java.lang.String)(recoveredValue172);
                        } else {
                           java.lang.Object recoveredValue173 = ((java.util.Iterator)(recoveredValue168)).next();
                           com.spire.presentation.packages.spralca recoveredValue174 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue173));
                           com.spire.presentation.packages.spralca recoveredValue175 = recoveredValue174;
                           java.lang.String recoveredValue176 = ((com.spire.presentation.packages.spralca)(recoveredValue175)).spr_u201D_;
                           java.lang.StringBuilder recoveredValue177 = ((java.lang.StringBuilder)(recoveredValue166)).append((java.lang.String)(recoveredValue176));
                           boolean recoveredValue178 = ((java.util.Iterator)(recoveredValue168)).hasNext();
                           if ((recoveredValue178 ? 1 : 0) != 0) {
                              java.lang.String recoveredValue179 = "7;";
                              java.lang.String recoveredValue180 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue179));
                              java.lang.StringBuilder recoveredValue181 = ((java.lang.StringBuilder)(recoveredValue166)).append((java.lang.String)(recoveredValue180));
                              java.util.Iterator recoveredValue182 = (java.util.Iterator)(recoveredValue168);
                              recoveredValue169 = recoveredValue182;
                              continue looprecoveredValue170;
                           } else {
                              java.lang.String recoveredValue183 = ((java.lang.StringBuilder)(recoveredValue166)).toString();
                              return (java.lang.String)(recoveredValue183);
                           }
                        }
                     }
                  } else {
                     java.util.Iterator recoveredValue184 = ((java.util.HashSet)(arg0)).iterator();
                     java.util.Iterator recoveredValue185 = recoveredValue184;
                     int recoveredValue186 = (int)(recoveredValue124);
                     looprecoveredValue187: while (true) {
                        boolean recoveredValue188 = ((java.util.Iterator)(recoveredValue185)).hasNext();
                        if ((recoveredValue188 ? 1 : 0) == 0) {
                           java.lang.Object recoveredValue197;
                           joinrecoveredValue189: {
                     if (recoveredValue186 == 0) {
                              recoveredValue197 = (java.lang.Object)(recoveredValue185);
                              break joinrecoveredValue189;
                           } else {
                              com.spire.presentation.packages.spralca recoveredValue191 = this.spr_u00B6__u2158_((int)(recoveredValue186));
                              com.spire.presentation.packages.spralca recoveredValue192 = recoveredValue191;
                              long recoveredValue193 = (long)(recoveredValue186);
                              java.lang.String recoveredValue194 = java.lang.Long.toString((long)(recoveredValue193));
                              ((com.spire.presentation.packages.spralca)(recoveredValue192)).spr_u201D_ = recoveredValue194;
                              boolean recoveredValue195 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue192));
                              recoveredValue197 = (java.lang.Object)(recoveredValue192);
                              break joinrecoveredValue189;
                           }
                           }
                           java.lang.StringBuilder recoveredValue199 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue200 = recoveredValue199;
                           java.util.Iterator recoveredValue201 = ((java.util.HashSet)(recoveredValue2)).iterator();
                           java.util.Iterator recoveredValue202 = recoveredValue201;
                           java.util.Iterator recoveredValue203 = (java.util.Iterator)(recoveredValue201);
                           looprecoveredValue204: while (true) {
                              boolean recoveredValue205 = ((java.util.Iterator)(recoveredValue203)).hasNext();
                              if ((recoveredValue205 ? 1 : 0) == 0) {
                                 java.lang.String recoveredValue206 = ((java.lang.StringBuilder)(recoveredValue200)).toString();
                                 return (java.lang.String)(recoveredValue206);
                              } else {
                                 java.lang.Object recoveredValue207 = ((java.util.Iterator)(recoveredValue202)).next();
                                 com.spire.presentation.packages.spralca recoveredValue208 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue207));
                                 com.spire.presentation.packages.spralca recoveredValue209 = recoveredValue208;
                                 java.lang.String recoveredValue210 = ((com.spire.presentation.packages.spralca)(recoveredValue209)).spr_u201D_;
                                 java.lang.StringBuilder recoveredValue211 = ((java.lang.StringBuilder)(recoveredValue200)).append((java.lang.String)(recoveredValue210));
                                 boolean recoveredValue212 = ((java.util.Iterator)(recoveredValue202)).hasNext();
                                 if ((recoveredValue212 ? 1 : 0) != 0) {
                                    java.lang.String recoveredValue213 = "7;";
                                    java.lang.String recoveredValue214 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue213));
                                    java.lang.StringBuilder recoveredValue215 = ((java.lang.StringBuilder)(recoveredValue200)).append((java.lang.String)(recoveredValue214));
                                    java.util.Iterator recoveredValue216 = (java.util.Iterator)(recoveredValue202);
                                    recoveredValue203 = recoveredValue216;
                                    continue looprecoveredValue204;
                                 } else {
                                    java.lang.String recoveredValue217 = ((java.lang.StringBuilder)(recoveredValue200)).toString();
                                    return (java.lang.String)(recoveredValue217);
                                 }
                              }
                           }
                        } else {
                           java.lang.Object recoveredValue218 = ((java.util.Iterator)(recoveredValue185)).next();
                           com.spire.presentation.packages.spralca recoveredValue219 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue218));
                           com.spire.presentation.packages.spralca recoveredValue220 = recoveredValue219;
                           if (((java.lang.Object)(this)) == ((java.lang.Object)(recoveredValue220))) {
                              int recoveredValue221 = (int)(recoveredValue186);
                              recoveredValue186 = recoveredValue221;
                              continue looprecoveredValue187;
                           } else {
                              int recoveredValue222 = ((com.spire.presentation.packages.spralca)(recoveredValue220)).spr_u2026_;
                              if (recoveredValue222 == 0) {
                                 int recoveredValue223 = (int)(recoveredValue186);
                                 recoveredValue186 = recoveredValue223;
                                 continue looprecoveredValue187;
                              } else {
                                 int recoveredValue224 = ((com.spire.presentation.packages.spralca)(recoveredValue220)).spr_u2026_;
                                 int recoveredValue225 = (recoveredValue186 & recoveredValue224);
                                 int recoveredValue226 = ((com.spire.presentation.packages.spralca)(recoveredValue220)).spr_u2026_;
                                 if (recoveredValue225 != recoveredValue226) {
                                    int recoveredValue227 = (int)(recoveredValue186);
                                    recoveredValue186 = recoveredValue227;
                                    continue looprecoveredValue187;
                                 } else {
                                    boolean recoveredValue228 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue220));
                                    int recoveredValue229 = ((com.spire.presentation.packages.spralca)(recoveredValue220)).spr_u2026_;
                                    int recoveredValue230 = (recoveredValue186 ^ recoveredValue229);
                                    int recoveredValue231 = recoveredValue230;
                                    int recoveredValue232 = (int)(recoveredValue231);
                                    recoveredValue186 = recoveredValue232;
                                    continue looprecoveredValue187;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue233 = ((com.spire.presentation.packages.spralca)(recoveredValue120)).spr_u2026_;
               if (recoveredValue7 != recoveredValue233) {
                  int recoveredValue234 = (int)(recoveredValue7);
                  recoveredValue7 = recoveredValue234;
                  continue looprecoveredValue8;
               } else {
                  boolean recoveredValue235 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue120));
                  int recoveredValue236 = ((com.spire.presentation.packages.spralca)(recoveredValue120)).spr_u2026_;
                  int recoveredValue237 = (recoveredValue7 ^ recoveredValue236);
                  int recoveredValue238 = recoveredValue237;
                  if ((arg1 ? 1 : 0) == 0) {
                     java.lang.Object recoveredValue247;
                     joinrecoveredValue239: {
               if (recoveredValue238 == 0) {
                        recoveredValue247 = (java.lang.Object)(recoveredValue6);
                        break joinrecoveredValue239;
                     } else {
                        com.spire.presentation.packages.spralca recoveredValue241 = this.spr_u00B6__u2158_((int)(recoveredValue238));
                        com.spire.presentation.packages.spralca recoveredValue242 = recoveredValue241;
                        long recoveredValue243 = (long)(recoveredValue238);
                        java.lang.String recoveredValue244 = java.lang.Long.toString((long)(recoveredValue243));
                        ((com.spire.presentation.packages.spralca)(recoveredValue242)).spr_u201D_ = recoveredValue244;
                        boolean recoveredValue245 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue242));
                        recoveredValue247 = (java.lang.Object)(recoveredValue242);
                        break joinrecoveredValue239;
                     }
                     }
                     java.lang.StringBuilder recoveredValue249 = new java.lang.StringBuilder();
                     java.lang.StringBuilder recoveredValue250 = recoveredValue249;
                     java.util.Iterator recoveredValue251 = ((java.util.HashSet)(recoveredValue2)).iterator();
                     java.util.Iterator recoveredValue252 = recoveredValue251;
                     java.util.Iterator recoveredValue253 = (java.util.Iterator)(recoveredValue251);
                     looprecoveredValue254: while (true) {
                        boolean recoveredValue255 = ((java.util.Iterator)(recoveredValue253)).hasNext();
                        if ((recoveredValue255 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue256 = ((java.lang.StringBuilder)(recoveredValue250)).toString();
                           return (java.lang.String)(recoveredValue256);
                        } else {
                           java.lang.Object recoveredValue257 = ((java.util.Iterator)(recoveredValue252)).next();
                           com.spire.presentation.packages.spralca recoveredValue258 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue257));
                           com.spire.presentation.packages.spralca recoveredValue259 = recoveredValue258;
                           java.lang.String recoveredValue260 = ((com.spire.presentation.packages.spralca)(recoveredValue259)).spr_u201D_;
                           java.lang.StringBuilder recoveredValue261 = ((java.lang.StringBuilder)(recoveredValue250)).append((java.lang.String)(recoveredValue260));
                           boolean recoveredValue262 = ((java.util.Iterator)(recoveredValue252)).hasNext();
                           if ((recoveredValue262 ? 1 : 0) != 0) {
                              java.lang.String recoveredValue263 = "7;";
                              java.lang.String recoveredValue264 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue263));
                              java.lang.StringBuilder recoveredValue265 = ((java.lang.StringBuilder)(recoveredValue250)).append((java.lang.String)(recoveredValue264));
                              java.util.Iterator recoveredValue266 = (java.util.Iterator)(recoveredValue252);
                              recoveredValue253 = recoveredValue266;
                              continue looprecoveredValue254;
                           } else {
                              java.lang.String recoveredValue267 = ((java.lang.StringBuilder)(recoveredValue250)).toString();
                              return (java.lang.String)(recoveredValue267);
                           }
                        }
                     }
                  } else {
                     int recoveredValue268 = ((java.util.HashSet)(recoveredValue2)).size();
                     if (recoveredValue268 != 0) {
                        java.lang.Object recoveredValue277;
                        joinrecoveredValue269: {
                  if (recoveredValue238 == 0) {
                           recoveredValue277 = (java.lang.Object)(recoveredValue6);
                           break joinrecoveredValue269;
                        } else {
                           com.spire.presentation.packages.spralca recoveredValue271 = this.spr_u00B6__u2158_((int)(recoveredValue238));
                           com.spire.presentation.packages.spralca recoveredValue272 = recoveredValue271;
                           long recoveredValue273 = (long)(recoveredValue238);
                           java.lang.String recoveredValue274 = java.lang.Long.toString((long)(recoveredValue273));
                           ((com.spire.presentation.packages.spralca)(recoveredValue272)).spr_u201D_ = recoveredValue274;
                           boolean recoveredValue275 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue272));
                           recoveredValue277 = (java.lang.Object)(recoveredValue272);
                           break joinrecoveredValue269;
                        }
                        }
                        java.lang.StringBuilder recoveredValue279 = new java.lang.StringBuilder();
                        java.lang.StringBuilder recoveredValue280 = recoveredValue279;
                        java.util.Iterator recoveredValue281 = ((java.util.HashSet)(recoveredValue2)).iterator();
                        java.util.Iterator recoveredValue282 = recoveredValue281;
                        java.util.Iterator recoveredValue283 = (java.util.Iterator)(recoveredValue281);
                        looprecoveredValue284: while (true) {
                           boolean recoveredValue285 = ((java.util.Iterator)(recoveredValue283)).hasNext();
                           if ((recoveredValue285 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue286 = ((java.lang.StringBuilder)(recoveredValue280)).toString();
                              return (java.lang.String)(recoveredValue286);
                           } else {
                              java.lang.Object recoveredValue287 = ((java.util.Iterator)(recoveredValue282)).next();
                              com.spire.presentation.packages.spralca recoveredValue288 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue287));
                              com.spire.presentation.packages.spralca recoveredValue289 = recoveredValue288;
                              java.lang.String recoveredValue290 = ((com.spire.presentation.packages.spralca)(recoveredValue289)).spr_u201D_;
                              java.lang.StringBuilder recoveredValue291 = ((java.lang.StringBuilder)(recoveredValue280)).append((java.lang.String)(recoveredValue290));
                              boolean recoveredValue292 = ((java.util.Iterator)(recoveredValue282)).hasNext();
                              if ((recoveredValue292 ? 1 : 0) != 0) {
                                 java.lang.String recoveredValue293 = "7;";
                                 java.lang.String recoveredValue294 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue293));
                                 java.lang.StringBuilder recoveredValue295 = ((java.lang.StringBuilder)(recoveredValue280)).append((java.lang.String)(recoveredValue294));
                                 java.util.Iterator recoveredValue296 = (java.util.Iterator)(recoveredValue282);
                                 recoveredValue283 = recoveredValue296;
                                 continue looprecoveredValue284;
                              } else {
                                 java.lang.String recoveredValue297 = ((java.lang.StringBuilder)(recoveredValue280)).toString();
                                 return (java.lang.String)(recoveredValue297);
                              }
                           }
                        }
                     } else {
                        java.util.Iterator recoveredValue298 = ((java.util.HashSet)(arg0)).iterator();
                        java.util.Iterator recoveredValue299 = recoveredValue298;
                        int recoveredValue300 = (int)(recoveredValue238);
                        looprecoveredValue301: while (true) {
                           boolean recoveredValue302 = ((java.util.Iterator)(recoveredValue299)).hasNext();
                           if ((recoveredValue302 ? 1 : 0) == 0) {
                              java.lang.Object recoveredValue311;
                              joinrecoveredValue303: {
                        if (recoveredValue300 == 0) {
                                 recoveredValue311 = (java.lang.Object)(recoveredValue299);
                                 break joinrecoveredValue303;
                              } else {
                                 com.spire.presentation.packages.spralca recoveredValue305 = this.spr_u00B6__u2158_((int)(recoveredValue300));
                                 com.spire.presentation.packages.spralca recoveredValue306 = recoveredValue305;
                                 long recoveredValue307 = (long)(recoveredValue300);
                                 java.lang.String recoveredValue308 = java.lang.Long.toString((long)(recoveredValue307));
                                 ((com.spire.presentation.packages.spralca)(recoveredValue306)).spr_u201D_ = recoveredValue308;
                                 boolean recoveredValue309 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue306));
                                 recoveredValue311 = (java.lang.Object)(recoveredValue306);
                                 break joinrecoveredValue303;
                              }
                              }
                              java.lang.StringBuilder recoveredValue313 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue314 = recoveredValue313;
                              java.util.Iterator recoveredValue315 = ((java.util.HashSet)(recoveredValue2)).iterator();
                              java.util.Iterator recoveredValue316 = recoveredValue315;
                              java.util.Iterator recoveredValue317 = (java.util.Iterator)(recoveredValue315);
                              looprecoveredValue318: while (true) {
                                 boolean recoveredValue319 = ((java.util.Iterator)(recoveredValue317)).hasNext();
                                 if ((recoveredValue319 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue320 = ((java.lang.StringBuilder)(recoveredValue314)).toString();
                                    return (java.lang.String)(recoveredValue320);
                                 } else {
                                    java.lang.Object recoveredValue321 = ((java.util.Iterator)(recoveredValue316)).next();
                                    com.spire.presentation.packages.spralca recoveredValue322 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue321));
                                    com.spire.presentation.packages.spralca recoveredValue323 = recoveredValue322;
                                    java.lang.String recoveredValue324 = ((com.spire.presentation.packages.spralca)(recoveredValue323)).spr_u201D_;
                                    java.lang.StringBuilder recoveredValue325 = ((java.lang.StringBuilder)(recoveredValue314)).append((java.lang.String)(recoveredValue324));
                                    boolean recoveredValue326 = ((java.util.Iterator)(recoveredValue316)).hasNext();
                                    if ((recoveredValue326 ? 1 : 0) != 0) {
                                       java.lang.String recoveredValue327 = "7;";
                                       java.lang.String recoveredValue328 = com.spire.presentation.packages.sprucda.spr_u2156__u201C_((java.lang.String)(recoveredValue327));
                                       java.lang.StringBuilder recoveredValue329 = ((java.lang.StringBuilder)(recoveredValue314)).append((java.lang.String)(recoveredValue328));
                                       java.util.Iterator recoveredValue330 = (java.util.Iterator)(recoveredValue316);
                                       recoveredValue317 = recoveredValue330;
                                       continue looprecoveredValue318;
                                    } else {
                                       java.lang.String recoveredValue331 = ((java.lang.StringBuilder)(recoveredValue314)).toString();
                                       return (java.lang.String)(recoveredValue331);
                                    }
                                 }
                              }
                           } else {
                              java.lang.Object recoveredValue332 = ((java.util.Iterator)(recoveredValue299)).next();
                              com.spire.presentation.packages.spralca recoveredValue333 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue332));
                              com.spire.presentation.packages.spralca recoveredValue334 = recoveredValue333;
                              if (((java.lang.Object)(this)) == ((java.lang.Object)(recoveredValue334))) {
                                 int recoveredValue335 = (int)(recoveredValue300);
                                 recoveredValue300 = recoveredValue335;
                                 continue looprecoveredValue301;
                              } else {
                                 int recoveredValue336 = ((com.spire.presentation.packages.spralca)(recoveredValue334)).spr_u2026_;
                                 if (recoveredValue336 == 0) {
                                    int recoveredValue337 = (int)(recoveredValue300);
                                    recoveredValue300 = recoveredValue337;
                                    continue looprecoveredValue301;
                                 } else {
                                    int recoveredValue338 = ((com.spire.presentation.packages.spralca)(recoveredValue334)).spr_u2026_;
                                    int recoveredValue339 = (recoveredValue300 & recoveredValue338);
                                    int recoveredValue340 = ((com.spire.presentation.packages.spralca)(recoveredValue334)).spr_u2026_;
                                    if (recoveredValue339 != recoveredValue340) {
                                       int recoveredValue341 = (int)(recoveredValue300);
                                       recoveredValue300 = recoveredValue341;
                                       continue looprecoveredValue301;
                                    } else {
                                       boolean recoveredValue342 = ((java.util.HashSet)(recoveredValue2)).add((java.lang.Object)(recoveredValue334));
                                       int recoveredValue343 = ((com.spire.presentation.packages.spralca)(recoveredValue334)).spr_u2026_;
                                       int recoveredValue344 = (recoveredValue300 ^ recoveredValue343);
                                       int recoveredValue345 = recoveredValue344;
                                       int recoveredValue346 = (int)(recoveredValue345);
                                       recoveredValue300 = recoveredValue346;
                                       continue looprecoveredValue301;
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
      }
   }

   private static <T extends com.spire.presentation.packages.spralca<T>> T spr_u2446__u2532_(java.lang.Class<T> arg0) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = (java.lang.Object)((java.lang.Object)(recoveredValue0));
      try {
         java.lang.Object recoveredValue2 = ((java.lang.Class)(arg0)).newInstance();
         com.spire.presentation.packages.spralca recoveredValue3 = (com.spire.presentation.packages.spralca)((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.spralca recoveredValue4 = recoveredValue3;
         recoveredValue1 = (java.lang.Object)(recoveredValue4);
         return (T)((com.spire.presentation.packages.spralca)(recoveredValue4));
      } catch (java.lang.Exception recoveredValue5) {
         java.lang.Object recoveredValue6 = recoveredValue1;
         java.lang.String recoveredValue7 = ((java.lang.Exception)(recoveredValue5)).toString();
         com.spire.presentation.packages.sprvsca.spr_u2120__u2158_((java.lang.String)(recoveredValue7), (java.lang.Throwable)(recoveredValue5));
         return (T)((com.spire.presentation.packages.spralca)((com.spire.presentation.packages.spralca)(recoveredValue6)));
      }
   }
}
