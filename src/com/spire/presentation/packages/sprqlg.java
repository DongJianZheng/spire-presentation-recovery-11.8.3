package com.spire.presentation.packages;

import java.security.AccessControlException;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Map;

public class sprqlg {
   private static final ThreadLocal spr_u2031_ = new ThreadLocal();

   public static boolean spr_u2042__u222D_(java.lang.String arg0) {
      try {
         java.lang.String recoveredValue0 = com.spire.presentation.packages.sprqlg.spr_u2535__u222C_((java.lang.String)(arg0));
         boolean recoveredValue1 = com.spire.presentation.packages.sprqlg.spr_u2500__u222D_((java.lang.String)(recoveredValue0));
         return recoveredValue1;
      } catch (java.security.AccessControlException recoveredValue2) {
         return ((0 & 1) != 0);
      }
   }

   public static java.lang.String spr_u2535__u222C_(java.lang.String arg0) {
      com.spire.presentation.packages.sprshg recoveredValue1 = new com.spire.presentation.packages.sprshg((java.lang.String)(arg0));
      java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue1));
      java.lang.String recoveredValue3 = (java.lang.String)(recoveredValue2);
      java.lang.String recoveredValue4 = recoveredValue3;
      if (recoveredValue3 == null) {
         java.lang.ThreadLocal recoveredValue5 = com.spire.presentation.packages.sprqlg.spr_u2031_;
         java.lang.Object recoveredValue6 = ((java.lang.ThreadLocal)(recoveredValue5)).get();
         java.util.Map recoveredValue7 = (java.util.Map)(recoveredValue6);
         java.util.Map recoveredValue8 = recoveredValue7;
         if (recoveredValue7 == null) {
            com.spire.presentation.packages.spregg recoveredValue10 = new com.spire.presentation.packages.spregg((java.lang.String)(arg0));
            java.lang.Object recoveredValue11 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue10));
            java.lang.String recoveredValue12 = (java.lang.String)(recoveredValue11);
            return (java.lang.String)(recoveredValue12);
         } else {
            java.lang.Object recoveredValue13 = ((java.util.Map)(recoveredValue8)).get((java.lang.Object)(arg0));
            java.lang.String recoveredValue14 = (java.lang.String)(recoveredValue13);
            java.lang.String recoveredValue15 = recoveredValue14;
            if (recoveredValue14 == null) {
               com.spire.presentation.packages.spregg recoveredValue17 = new com.spire.presentation.packages.spregg((java.lang.String)(arg0));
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

   public static int spr_u322B__u20E1__u222C_/* $VF was: spr㈫⃡∬ */(String s, int i) {
      String s1;
      return (s1 = spr_u2535__u222C_/* $VF was: spr┵∬ */(s)) != null ? Integer.parseInt(s1) : i;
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

   private static boolean spr_u2500__u222D_(java.lang.String arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         if (!(recoveredValue0 == 4)) {
            return ((0 & 1) != 0);
         }
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(0));
         if (recoveredValue1 == 116) {
            char recoveredValue2 = ((java.lang.String)(arg0)).charAt((int)(1));
            if (recoveredValue2 == 114) {
               char recoveredValue3 = ((java.lang.String)(arg0)).charAt((int)(2));
               if (recoveredValue3 == 117) {
                  char recoveredValue4 = ((java.lang.String)(arg0)).charAt((int)(3));
                  if (recoveredValue4 == 101) {
                     return ((1 & 1) != 0);
                  } else {
                     char recoveredValue5 = ((java.lang.String)(arg0)).charAt((int)(3));
                     if (!(recoveredValue5 != 69)) {
                        return ((1 & 1) != 0);
                     }
                     return ((0 & 1) != 0);
                  }
               } else {
                  char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(2));
                  if (recoveredValue6 != 85) {
                     return ((0 & 1) != 0);
                  } else {
                     char recoveredValue7 = ((java.lang.String)(arg0)).charAt((int)(3));
                     if (recoveredValue7 == 101) {
                        return ((1 & 1) != 0);
                     } else {
                        char recoveredValue8 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (!(recoveredValue8 != 69)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  }
               }
            } else {
               char recoveredValue9 = ((java.lang.String)(arg0)).charAt((int)(1));
               if (recoveredValue9 != 82) {
                  return ((0 & 1) != 0);
               } else {
                  char recoveredValue10 = ((java.lang.String)(arg0)).charAt((int)(2));
                  if (recoveredValue10 == 117) {
                     char recoveredValue11 = ((java.lang.String)(arg0)).charAt((int)(3));
                     if (recoveredValue11 == 101) {
                        return ((1 & 1) != 0);
                     } else {
                        char recoveredValue12 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (!(recoveredValue12 != 69)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     char recoveredValue13 = ((java.lang.String)(arg0)).charAt((int)(2));
                     if (recoveredValue13 != 85) {
                        return ((0 & 1) != 0);
                     } else {
                        char recoveredValue14 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue14 == 101) {
                           return ((1 & 1) != 0);
                        } else {
                           char recoveredValue15 = ((java.lang.String)(arg0)).charAt((int)(3));
                           if (!(recoveredValue15 != 69)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
            }
         } else {
            char recoveredValue16 = ((java.lang.String)(arg0)).charAt((int)(0));
            if (recoveredValue16 != 84) {
               return ((0 & 1) != 0);
            } else {
               char recoveredValue17 = ((java.lang.String)(arg0)).charAt((int)(1));
               if (recoveredValue17 == 114) {
                  char recoveredValue18 = ((java.lang.String)(arg0)).charAt((int)(2));
                  if (recoveredValue18 == 117) {
                     char recoveredValue19 = ((java.lang.String)(arg0)).charAt((int)(3));
                     if (recoveredValue19 == 101) {
                        return ((1 & 1) != 0);
                     } else {
                        char recoveredValue20 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (!(recoveredValue20 != 69)) {
                           return ((1 & 1) != 0);
                        }
                        return ((0 & 1) != 0);
                     }
                  } else {
                     char recoveredValue21 = ((java.lang.String)(arg0)).charAt((int)(2));
                     if (recoveredValue21 != 85) {
                        return ((0 & 1) != 0);
                     } else {
                        char recoveredValue22 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue22 == 101) {
                           return ((1 & 1) != 0);
                        } else {
                           char recoveredValue23 = ((java.lang.String)(arg0)).charAt((int)(3));
                           if (!(recoveredValue23 != 69)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               } else {
                  char recoveredValue24 = ((java.lang.String)(arg0)).charAt((int)(1));
                  if (recoveredValue24 != 82) {
                     return ((0 & 1) != 0);
                  } else {
                     char recoveredValue25 = ((java.lang.String)(arg0)).charAt((int)(2));
                     if (recoveredValue25 == 117) {
                        char recoveredValue26 = ((java.lang.String)(arg0)).charAt((int)(3));
                        if (recoveredValue26 == 101) {
                           return ((1 & 1) != 0);
                        } else {
                           char recoveredValue27 = ((java.lang.String)(arg0)).charAt((int)(3));
                           if (!(recoveredValue27 != 69)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     } else {
                        char recoveredValue28 = ((java.lang.String)(arg0)).charAt((int)(2));
                        if (recoveredValue28 != 85) {
                           return ((0 & 1) != 0);
                        } else {
                           char recoveredValue29 = ((java.lang.String)(arg0)).charAt((int)(3));
                           if (recoveredValue29 == 101) {
                              return ((1 & 1) != 0);
                           } else {
                              char recoveredValue30 = ((java.lang.String)(arg0)).charAt((int)(3));
                              if (!(recoveredValue30 != 69)) {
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
