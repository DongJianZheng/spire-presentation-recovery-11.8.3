package com.spire.presentation.packages;


import com.spire.presentation.packages.spriff;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprmff;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.security.AccessController;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

public class sprjcf {
   public static final String spr_u201D_ = "com.spire.psmodel.security.emulate.oracle";
   private static final ThreadLocal spr_u2031_ = new ThreadLocal();

   public static int spr_u322B__u20E1__u222C_/* $VF was: spr㈫⃡∬ */(String s, int i) {
      String s1;
      return (s1 = spr_u2535__u222C_/* $VF was: spr┵∬ */(s)) != null ? Integer.parseInt(s1) : i;
   }

   public static BigInteger spr_u3027__u222C_/* $VF was: spr〧∬ */(String s) {
      String s1;
      return (s1 = spr_u2535__u222C_/* $VF was: spr┵∬ */(s)) != null ? new BigInteger(s1) : null;
   }

   public static boolean spr_u2102__u222C_(java.lang.String arg0, boolean arg1) {
      try {
         java.lang.String recoveredValue0 = com.spire.presentation.packages.sprjcf.spr_u2535__u222C_((java.lang.String)(arg0));
         java.lang.String recoveredValue1 = recoveredValue0;
         if (!((arg1 ? 1 : 0) == 0)) {
            boolean recoveredValue2 = com.spire.presentation.packages.sprjcf.spr_u2500__u222D_((java.lang.String)(recoveredValue1));
            return recoveredValue2;
         }
         boolean recoveredValue3 = com.spire.presentation.packages.sprjcf.spr_u222F__u222D_((java.lang.String)(recoveredValue1));
         return recoveredValue3;
      } catch (java.security.AccessControlException recoveredValue4) {
         return ((0 & 1) != 0);
      }
   }

   public static boolean spr_u2524__u222C_/* $VF was: spr┤∬ */(String s, boolean i) {
      boolean flag = spr_u2042__u222D_/* $VF was: spr⁂∭ */(s);
      Map map;
      if ((map = (Map)spr_u2031_.get()) == null) {
         map = new HashMap();
         spr_u2031_.set(map);
      }

      map.put(s, i ? "true" : "false");
      return flag;
   }

   public static boolean spr_u2042__u222D_/* $VF was: spr⁂∭ */(String s) {
      try {
         return spr_u2500__u222D_/* $VF was: spr─∭ */(spr_u2535__u222C_/* $VF was: spr┵∬ */(s));
      } catch (AccessControlException accesscontrolexception) {
         return false;
      }
   }

   public static Set<String> spr_u2247__u222C_/* $VF was: spr≇∬ */(String s) {
      HashSet hashset = new HashSet();
      String s1;
      if ((s1 = spr_u2535__u222C_/* $VF was: spr┵∬ */(s)) != null) {
         StringTokenizer stringtokenizer;
         StringTokenizer stringtokenizer1 = stringtokenizer = new StringTokenizer(s1, ",");

         while (stringtokenizer1.hasMoreElements()) {
            stringtokenizer1 = stringtokenizer;
            hashset.add(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(stringtokenizer.nextToken()).trim());
         }
      }

      return Collections.unmodifiableSet(hashset);
   }

   public static boolean spr_u2582__u222C_/* $VF was: spr▂∬ */(String s) {
      Map map;
      String s1;
      if ((map = (Map)spr_u2031_.get()) != null && (s1 = (String)map.remove(s)) != null) {
         if (map.isEmpty()) {
            spr_u2031_.remove();
         }

         return "true".equals(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s1));
      } else {
         return false;
      }
   }

   public static String spr_u2515__u222C_/* $VF was: spr┕∬ */(String s, String s1) {
      String s2;
      return (s2 = spr_u2535__u222C_/* $VF was: spr┵∬ */(s)) == null ? s1 : s2;
   }

   public static java.lang.String spr_u2535__u222C_(java.lang.String arg0) {
      com.spire.presentation.packages.sprmff recoveredValue1 = new com.spire.presentation.packages.sprmff((java.lang.String)(arg0));
      java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue1));
      java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue2);
      java.lang.String recoveredValue4 = recoveredValue3;
      if (recoveredValue3 == null) {
         java.lang.ThreadLocal recoveredValue5 = com.spire.presentation.packages.sprjcf.spr_u2031_;
         java.lang.Object recoveredValue6 = ((java.lang.ThreadLocal)(recoveredValue5)).get();
         java.util.Map recoveredValue7 = (java.util.Map)(recoveredValue6);
         java.util.Map recoveredValue8 = recoveredValue7;
         if (recoveredValue7 == null) {
            com.spire.presentation.packages.spriff recoveredValue10 = new com.spire.presentation.packages.spriff((java.lang.String)(arg0));
            java.lang.Object recoveredValue11 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue10));
            java.lang.String recoveredValue12 = (java.lang.String)(recoveredValue11);
            return (java.lang.String)(recoveredValue12);
         } else {
            java.lang.Object recoveredValue13 = ((java.util.Map)(recoveredValue8)).get((java.lang.Object)(arg0));
            java.lang.String recoveredValue14 = (java.lang.String)(recoveredValue13);
            java.lang.String recoveredValue15 = recoveredValue14;
            if (recoveredValue14 == null) {
               com.spire.presentation.packages.spriff recoveredValue17 = new com.spire.presentation.packages.spriff((java.lang.String)(arg0));
               java.lang.Object recoveredValue18 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue17));
               java.lang.String recoveredValue19 = (java.lang.String)(recoveredValue18);
               return (java.lang.String)(recoveredValue19);
            } else {
               return (java.lang.String)(recoveredValue15);
            }
         }
      } else {
         return (java.lang.String)(recoveredValue4);
      }
   }

   private static /* synthetic */ boolean spr_u2500__u222D_(String arg0) {
        if (arg0 == null || arg0.length() != 4) {
            return false;
        }
        return !(arg0.charAt(0) != 't' && arg0.charAt(0) != 'T' || arg0.charAt(1) != 'r' && arg0.charAt(1) != 'R' || arg0.charAt(2) != 'u' && arg0.charAt(2) != 'U' || arg0.charAt(3) != 'e' && arg0.charAt(3) != 'E');
    }

   private static boolean spr_u222F__u222D_(java.lang.String arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         if (!(recoveredValue0 == 5)) {
            return ((0 & 1) != 0);
         }
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(0));
         if (recoveredValue1 == 102) {
            char recoveredValue2 = ((java.lang.String)(arg0)).charAt((int)(1));
            if (recoveredValue2 == 97) {
               char recoveredValue3 = ((java.lang.String)(arg0)).charAt((int)(2));
               if (recoveredValue3 == 108) {
                  char recoveredValue4 = ((java.lang.String)(arg0)).charAt((int)(3));
                  if (recoveredValue4 == 115) {
                     char recoveredValue5 = ((java.lang.String)(arg0)).charAt((int)(4));
                     if (recoveredValue5 == 101) {
                        return ((1 & 1) != 0);
                     } else {
                        char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(4));
                        if (!(recoveredValue6 != 69)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     char recoveredValue7 = ((java.lang.String)(arg0)).charAt((int)(3));
                     if (recoveredValue7 != 83) {
                        return ((0 & 1) != 0);
                     } else {
                        char recoveredValue8 = ((java.lang.String)(arg0)).charAt((int)(4));
                        if (recoveredValue8 == 101) {
                           return ((1 & 1) != 0);
                        } else {
                           char recoveredValue9 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (!(recoveredValue9 != 69)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               } else {
                  char recoveredValue10 = ((java.lang.String)(arg0)).charAt((int)(2));
                  if (recoveredValue10 != 76) {
                     return ((0 & 1) != 0);
                  } else {
                     char recoveredValue11 = ((java.lang.String)(arg0)).charAt((int)(3));
                     if (recoveredValue11 == 115) {
                        char recoveredValue12 = ((java.lang.String)(arg0)).charAt((int)(4));
                        if (recoveredValue12 == 101) {
                           return ((1 & 1) != 0);
                        } else {
                           char recoveredValue13 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (!(recoveredValue13 != 69)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        char recoveredValue14 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue14 != 83) {
                           return ((0 & 1) != 0);
                        } else {
                           char recoveredValue15 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (recoveredValue15 == 101) {
                              return ((1 & 1) != 0);
                           } else {
                              char recoveredValue16 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (!(recoveredValue16 != 69)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            } else {
               char recoveredValue17 = ((java.lang.String)(arg0)).charAt((int)(1));
               if (recoveredValue17 != 65) {
                  return ((0 & 1) != 0);
               } else {
                  char recoveredValue18 = ((java.lang.String)(arg0)).charAt((int)(2));
                  if (recoveredValue18 == 108) {
                     char recoveredValue19 = ((java.lang.String)(arg0)).charAt((int)(3));
                     if (recoveredValue19 == 115) {
                        char recoveredValue20 = ((java.lang.String)(arg0)).charAt((int)(4));
                        if (recoveredValue20 == 101) {
                           return ((1 & 1) != 0);
                        } else {
                           char recoveredValue21 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (!(recoveredValue21 != 69)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        char recoveredValue22 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue22 != 83) {
                           return ((0 & 1) != 0);
                        } else {
                           char recoveredValue23 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (recoveredValue23 == 101) {
                              return ((1 & 1) != 0);
                           } else {
                              char recoveredValue24 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (!(recoveredValue24 != 69)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        }
                     }
                  } else {
                     char recoveredValue25 = ((java.lang.String)(arg0)).charAt((int)(2));
                     if (recoveredValue25 != 76) {
                        return ((0 & 1) != 0);
                     } else {
                        char recoveredValue26 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue26 == 115) {
                           char recoveredValue27 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (recoveredValue27 == 101) {
                              return ((1 & 1) != 0);
                           } else {
                              char recoveredValue28 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (!(recoveredValue28 != 69)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        } else {
                           char recoveredValue29 = ((java.lang.String)(arg0)).charAt((int)(3));
                           if (recoveredValue29 != 83) {
                              return ((0 & 1) != 0);
                           } else {
                              char recoveredValue30 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (recoveredValue30 == 101) {
                                 return ((1 & 1) != 0);
                              } else {
                                 char recoveredValue31 = ((java.lang.String)(arg0)).charAt((int)(4));
                                 if (!(recoveredValue31 != 69)) {
                                    return ((1 & 1) != 0);
                                 }
                                 return ((0 & 1) != 0);
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            char recoveredValue32 = ((java.lang.String)(arg0)).charAt((int)(0));
            if (recoveredValue32 != 70) {
               return ((0 & 1) != 0);
            } else {
               char recoveredValue33 = ((java.lang.String)(arg0)).charAt((int)(1));
               if (recoveredValue33 == 97) {
                  char recoveredValue34 = ((java.lang.String)(arg0)).charAt((int)(2));
                  if (recoveredValue34 == 108) {
                     char recoveredValue35 = ((java.lang.String)(arg0)).charAt((int)(3));
                     if (recoveredValue35 == 115) {
                        char recoveredValue36 = ((java.lang.String)(arg0)).charAt((int)(4));
                        if (recoveredValue36 == 101) {
                           return ((1 & 1) != 0);
                        } else {
                           char recoveredValue37 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (!(recoveredValue37 != 69)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        char recoveredValue38 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue38 != 83) {
                           return ((0 & 1) != 0);
                        } else {
                           char recoveredValue39 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (recoveredValue39 == 101) {
                              return ((1 & 1) != 0);
                           } else {
                              char recoveredValue40 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (!(recoveredValue40 != 69)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        }
                     }
                  } else {
                     char recoveredValue41 = ((java.lang.String)(arg0)).charAt((int)(2));
                     if (recoveredValue41 != 76) {
                        return ((0 & 1) != 0);
                     } else {
                        char recoveredValue42 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue42 == 115) {
                           char recoveredValue43 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (recoveredValue43 == 101) {
                              return ((1 & 1) != 0);
                           } else {
                              char recoveredValue44 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (!(recoveredValue44 != 69)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        } else {
                           char recoveredValue45 = ((java.lang.String)(arg0)).charAt((int)(3));
                           if (recoveredValue45 != 83) {
                              return ((0 & 1) != 0);
                           } else {
                              char recoveredValue46 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (recoveredValue46 == 101) {
                                 return ((1 & 1) != 0);
                              } else {
                                 char recoveredValue47 = ((java.lang.String)(arg0)).charAt((int)(4));
                                 if (!(recoveredValue47 != 69)) {
                                    return ((1 & 1) != 0);
                                 }
                                 return ((0 & 1) != 0);
                              }
                           }
                        }
                     }
                  }
               } else {
                  char recoveredValue48 = ((java.lang.String)(arg0)).charAt((int)(1));
                  if (recoveredValue48 != 65) {
                     return ((0 & 1) != 0);
                  } else {
                     char recoveredValue49 = ((java.lang.String)(arg0)).charAt((int)(2));
                     if (recoveredValue49 == 108) {
                        char recoveredValue50 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue50 == 115) {
                           char recoveredValue51 = ((java.lang.String)(arg0)).charAt((int)(4));
                           if (recoveredValue51 == 101) {
                              return ((1 & 1) != 0);
                           } else {
                              char recoveredValue52 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (!(recoveredValue52 != 69)) {
                                 return ((1 & 1) != 0);
                              }
                              return ((0 & 1) != 0);
                           }
                        } else {
                           char recoveredValue53 = ((java.lang.String)(arg0)).charAt((int)(3));
                           if (recoveredValue53 != 83) {
                              return ((0 & 1) != 0);
                           } else {
                              char recoveredValue54 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (recoveredValue54 == 101) {
                                 return ((1 & 1) != 0);
                              } else {
                                 char recoveredValue55 = ((java.lang.String)(arg0)).charAt((int)(4));
                                 if (!(recoveredValue55 != 69)) {
                                    return ((1 & 1) != 0);
                                 }
                                 return ((0 & 1) != 0);
                              }
                           }
                        }
                     } else {
                        char recoveredValue56 = ((java.lang.String)(arg0)).charAt((int)(2));
                        if (recoveredValue56 != 76) {
                           return ((0 & 1) != 0);
                        } else {
                           char recoveredValue57 = ((java.lang.String)(arg0)).charAt((int)(3));
                           if (recoveredValue57 == 115) {
                              char recoveredValue58 = ((java.lang.String)(arg0)).charAt((int)(4));
                              if (recoveredValue58 == 101) {
                                 return ((1 & 1) != 0);
                              } else {
                                 char recoveredValue59 = ((java.lang.String)(arg0)).charAt((int)(4));
                                 if (!(recoveredValue59 != 69)) {
                                    return ((1 & 1) != 0);
                                 }
                                 return ((0 & 1) != 0);
                              }
                           } else {
                              char recoveredValue60 = ((java.lang.String)(arg0)).charAt((int)(3));
                              if (recoveredValue60 != 83) {
                                 return ((0 & 1) != 0);
                              } else {
                                 char recoveredValue61 = ((java.lang.String)(arg0)).charAt((int)(4));
                                 if (recoveredValue61 == 101) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    char recoveredValue62 = ((java.lang.String)(arg0)).charAt((int)(4));
                                    if (!(recoveredValue62 != 69)) {
                                       return ((1 & 1) != 0);
                                    }
                                    return ((0 & 1) != 0);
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
