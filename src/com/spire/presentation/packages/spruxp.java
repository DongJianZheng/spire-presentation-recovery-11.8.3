package com.spire.presentation.packages;

@sprtea
public class spruxp extends sprhop {
   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "UTF-7";
   }

   @Override
   public sprxrp spr_u21A1__u252A_/* $VF was: spr↡┪ */(spronp spronp) {
      boolean flag = false;
      byte[] abyte = spronp.spr_u2046__u2523_/* $VF was: spr⁆┣ */();
      if (spronp.spr_u2535__u252A_/* $VF was: spr┵┪ */() >= 3 && abyte[0] == 43 && abyte[1] == 47 && abyte[2] == 118) {
         flag = true;
      }

      int i = 0;
      int j = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      int j1 = 0;
      sprwqp sprwqp;
      sprwqp sprwqpx = sprwqp = new sprwqp(spronp);

      int k1;
      while ((k1 = sprwqpx.spr_u2156__u2522_/* $VF was: spr⅖┢ */()) >= 0) {
         if (this.spr_u00AE__u2523_/* $VF was: spr®┣ */(k1)) {
            sprwqpx = sprwqp;
            k++;
         } else if (k1 == 43) {
            if (this.spr_u250E__u252A_/* $VF was: spr┎┪ */(sprwqp)) {
               sprwqpx = sprwqp;
               i++;
            } else {
               j++;
               sprwqpx = sprwqp;
            }
         } else if (this.spr_u252D__u252A_/* $VF was: spr┭┪ */(k1)) {
            sprwqpx = sprwqp;
            i1++;
         } else if (this.spr_u2021__u252A_/* $VF was: spr‡┪ */(k1)) {
            sprwqpx = sprwqp;
            j1++;
         } else if (this.spr_u322C__u20DD__u2522_/* $VF was: spr㈬⃝┢ */(k1)) {
            sprwqpx = sprwqp;
            i1++;
         } else {
            l++;
            sprwqpx = sprwqp;
         }
      }

      int l1 = i + i1;
      int i2;
      int j2 = (int)((float)(i2 = l + j) / sprwqp.spr_u203B__u2523_/* $VF was: spr※┣ */() * 100.0F);
      int k2 = 0;
      int l2;
      if (flag && i2 == 0) {
         byte b4;
         l2 = b4 = 100;
      } else if (flag && l1 > i2 * 10) {
         byte b3;
         l2 = b3 = 80;
      } else if (!flag && i == 0) {
         byte b2;
         l2 = b2 = 0;
      } else if (l1 > 3 && i > 3 && i2 == 0) {
         byte b1;
         l2 = b1 = 100;
      } else if (j2 > 30) {
         byte b0;
         l2 = b0 = 10;
      } else {
         if (i1 > 3 && i > 3) {
            k2 = 80 - j2;
         }

         l2 = k2;
      }

      return (k2 = l2 - k * 10 - j1 * 10) <= 0 ? null : new sprxrp(spronp, this, k2);
   }

   private boolean spr_u00AE__u2523_(int arg0) {
      if (arg0 == 61) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == 92) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 != 126) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private boolean spr_u322C__u20DD__u2522_(int arg0) {
      if (arg0 == 13) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == 9) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 == 10) {
               return ((1 & 1) != 0);
            } else {
               if (arg0 != 32) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private boolean spr_u250E__u252A_(com.spire.presentation.packages.sprwqp arg0) {
      looprecoveredValue0: while (true) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprwqp)(arg0)).spr_u2156__u2522_();
         int recoveredValue2 = recoveredValue1;
         if (recoveredValue1 < 0) {
            return ((1 & 1) != 0);
         } else {
            if (recoveredValue2 == 45) {
               return ((1 & 1) != 0);
            } else {
               if (recoveredValue2 == 10) {
                  return ((1 & 1) != 0);
               } else {
                  if (recoveredValue2 != 13) {
                     boolean recoveredValue3 = this.spr_u252A__u252A_((int)(recoveredValue2));
                     if ((recoveredValue3 ? 1 : 0) != 0) {
                        continue looprecoveredValue0;
                     } else {
                        return ((0 & 1) != 0);
                     }
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }

   private boolean spr_u252D__u252A_(int arg0) {
      if (arg0 < 65) {
         if (arg0 < 97) {
            if (arg0 < 48) {
               if (arg0 == 39) {
                  return ((1 & 1) != 0);
               } else {
                  if (arg0 == 40) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 41) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 44) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 45) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 46) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 47) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 58) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (!(arg0 != 63)) {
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
            } else {
               if (arg0 <= 57) {
                  return ((1 & 1) != 0);
               } else {
                  if (arg0 == 39) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 40) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 41) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 44) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 45) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 46) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 47) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 58) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (!(arg0 != 63)) {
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
         } else {
            if (arg0 <= 122) {
               return ((1 & 1) != 0);
            } else {
               if (arg0 < 48) {
                  if (arg0 == 39) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 40) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 41) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 44) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 45) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 46) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 47) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 58) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (!(arg0 != 63)) {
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
               } else {
                  if (arg0 <= 57) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 39) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 40) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 41) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 44) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 45) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 46) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 47) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 58) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (!(arg0 != 63)) {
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
      } else {
         if (arg0 <= 90) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 < 97) {
               if (arg0 < 48) {
                  if (arg0 == 39) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 40) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 41) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 44) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 45) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 46) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 47) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 58) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (!(arg0 != 63)) {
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
               } else {
                  if (arg0 <= 57) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 39) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 40) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 41) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 44) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 45) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 46) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 47) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 58) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (!(arg0 != 63)) {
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
            } else {
               if (arg0 <= 122) {
                  return ((1 & 1) != 0);
               } else {
                  if (arg0 < 48) {
                     if (arg0 == 39) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 40) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 41) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 44) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 45) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 46) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 47) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 58) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (!(arg0 != 63)) {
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
                  } else {
                     if (arg0 <= 57) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 39) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 40) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 41) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 44) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 45) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 46) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 47) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (arg0 == 58) {
                                                return ((1 & 1) != 0);
                                             } else {
                                                if (!(arg0 != 63)) {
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
         }
      }
   }

   private boolean spr_u252A__u252A_(int arg0) {
      if (arg0 < 65) {
         if (arg0 < 97) {
            if (arg0 < 48) {
               if (arg0 == 43) {
                  return ((1 & 1) != 0);
               } else {
                  if (arg0 == 92) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 126) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 < 0) {
                           if (arg0 == 11) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 12) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 127) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 < 14) {
                                       return ((0 & 1) != 0);
                                    } else {
                                       if (!(arg0 > 31)) {
                                          return ((1 & 1) != 0);
                                       }
                                       return ((0 & 1) != 0);
                                    }
                                 }
                              }
                           }
                        } else {
                           if (arg0 <= 8) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 11) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 12) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 127) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 < 14) {
                                          return ((0 & 1) != 0);
                                       } else {
                                          if (!(arg0 > 31)) {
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
            } else {
               if (arg0 <= 57) {
                  return ((1 & 1) != 0);
               } else {
                  if (arg0 == 43) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 92) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 126) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 < 0) {
                              if (arg0 == 11) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 12) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 127) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 < 14) {
                                          return ((0 & 1) != 0);
                                       } else {
                                          if (!(arg0 > 31)) {
                                             return ((1 & 1) != 0);
                                          }
                                          return ((0 & 1) != 0);
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (arg0 <= 8) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 11) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 12) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 127) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 < 14) {
                                             return ((0 & 1) != 0);
                                          } else {
                                             if (!(arg0 > 31)) {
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
         } else {
            if (arg0 <= 122) {
               return ((1 & 1) != 0);
            } else {
               if (arg0 < 48) {
                  if (arg0 == 43) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 92) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 126) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 < 0) {
                              if (arg0 == 11) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 12) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 127) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 < 14) {
                                          return ((0 & 1) != 0);
                                       } else {
                                          if (!(arg0 > 31)) {
                                             return ((1 & 1) != 0);
                                          }
                                          return ((0 & 1) != 0);
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (arg0 <= 8) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 11) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 12) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 127) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 < 14) {
                                             return ((0 & 1) != 0);
                                          } else {
                                             if (!(arg0 > 31)) {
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
               } else {
                  if (arg0 <= 57) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 43) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 92) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 126) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 < 0) {
                                 if (arg0 == 11) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 12) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 127) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 < 14) {
                                             return ((0 & 1) != 0);
                                          } else {
                                             if (!(arg0 > 31)) {
                                                return ((1 & 1) != 0);
                                             }
                                             return ((0 & 1) != 0);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (arg0 <= 8) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 11) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 12) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 127) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (arg0 < 14) {
                                                return ((0 & 1) != 0);
                                             } else {
                                                if (!(arg0 > 31)) {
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
         }
      } else {
         if (arg0 <= 90) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 < 97) {
               if (arg0 < 48) {
                  if (arg0 == 43) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 92) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 126) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 < 0) {
                              if (arg0 == 11) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 12) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 127) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 < 14) {
                                          return ((0 & 1) != 0);
                                       } else {
                                          if (!(arg0 > 31)) {
                                             return ((1 & 1) != 0);
                                          }
                                          return ((0 & 1) != 0);
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (arg0 <= 8) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 11) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 12) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 127) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 < 14) {
                                             return ((0 & 1) != 0);
                                          } else {
                                             if (!(arg0 > 31)) {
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
               } else {
                  if (arg0 <= 57) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 43) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 92) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 126) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 < 0) {
                                 if (arg0 == 11) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 12) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 127) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 < 14) {
                                             return ((0 & 1) != 0);
                                          } else {
                                             if (!(arg0 > 31)) {
                                                return ((1 & 1) != 0);
                                             }
                                             return ((0 & 1) != 0);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (arg0 <= 8) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 11) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 12) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 127) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (arg0 < 14) {
                                                return ((0 & 1) != 0);
                                             } else {
                                                if (!(arg0 > 31)) {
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
            } else {
               if (arg0 <= 122) {
                  return ((1 & 1) != 0);
               } else {
                  if (arg0 < 48) {
                     if (arg0 == 43) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 92) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 126) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 < 0) {
                                 if (arg0 == 11) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 12) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 127) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 < 14) {
                                             return ((0 & 1) != 0);
                                          } else {
                                             if (!(arg0 > 31)) {
                                                return ((1 & 1) != 0);
                                             }
                                             return ((0 & 1) != 0);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (arg0 <= 8) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 11) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 12) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 127) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (arg0 < 14) {
                                                return ((0 & 1) != 0);
                                             } else {
                                                if (!(arg0 > 31)) {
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
                  } else {
                     if (arg0 <= 57) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 43) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 92) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 126) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 < 0) {
                                    if (arg0 == 11) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 12) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 127) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (arg0 < 14) {
                                                return ((0 & 1) != 0);
                                             } else {
                                                if (!(arg0 > 31)) {
                                                   return ((1 & 1) != 0);
                                                }
                                                return ((0 & 1) != 0);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    if (arg0 <= 8) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 11) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 12) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (arg0 == 127) {
                                                return ((1 & 1) != 0);
                                             } else {
                                                if (arg0 < 14) {
                                                   return ((0 & 1) != 0);
                                                } else {
                                                   if (!(arg0 > 31)) {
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
            }
         }
      }
   }

   private boolean spr_u2021__u252A_(int arg0) {
      if (arg0 == 33) {
         return ((1 & 1) != 0);
      } else {
         if (arg0 == 34) {
            return ((1 & 1) != 0);
         } else {
            if (arg0 == 35) {
               return ((1 & 1) != 0);
            } else {
               if (arg0 == 36) {
                  return ((1 & 1) != 0);
               } else {
                  if (arg0 == 37) {
                     return ((1 & 1) != 0);
                  } else {
                     if (arg0 == 38) {
                        return ((1 & 1) != 0);
                     } else {
                        if (arg0 == 42) {
                           return ((1 & 1) != 0);
                        } else {
                           if (arg0 == 59) {
                              return ((1 & 1) != 0);
                           } else {
                              if (arg0 == 60) {
                                 return ((1 & 1) != 0);
                              } else {
                                 if (arg0 == 61) {
                                    return ((1 & 1) != 0);
                                 } else {
                                    if (arg0 == 62) {
                                       return ((1 & 1) != 0);
                                    } else {
                                       if (arg0 == 64) {
                                          return ((1 & 1) != 0);
                                       } else {
                                          if (arg0 == 91) {
                                             return ((1 & 1) != 0);
                                          } else {
                                             if (arg0 == 93) {
                                                return ((1 & 1) != 0);
                                             } else {
                                                if (arg0 == 94) {
                                                   return ((1 & 1) != 0);
                                                } else {
                                                   if (arg0 == 95) {
                                                      return ((1 & 1) != 0);
                                                   } else {
                                                      if (arg0 == 39) {
                                                         return ((1 & 1) != 0);
                                                      } else {
                                                         if (arg0 == 123) {
                                                            return ((1 & 1) != 0);
                                                         } else {
                                                            if (arg0 == 124) {
                                                               return ((1 & 1) != 0);
                                                            } else {
                                                               if (!(arg0 != 125)) {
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
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
