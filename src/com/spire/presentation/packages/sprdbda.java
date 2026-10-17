package com.spire.presentation.packages;

public final class sprdbda {
   public static void spr_u2592__u215A_/* $VF was: spr▒⅚ */(long i, byte[] abyte) {
      spr_u00A9__u215A_/* $VF was: spr©⅚ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 12), abyte);
      spr_u232D__u215B_/* $VF was: spr⌭⅛ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i >> 32, 12), abyte, 4);
   }

   public static long spr_u252A__u215A_/* $VF was: spr┪⅚ */(byte[] abyte, int i) {
      long j = spr_u2551__u215A_/* $VF was: spr║⅚ */(abyte, i);
      return spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(spr_u2551__u215A_/* $VF was: spr║⅚ */(abyte, i + 4), 10) << 32 | spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(j, 10);
   }

   public static long spr_u3004__u2159_/* $VF was: spr〄⅙ */(byte[] abyte) {
      return spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
               spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                  spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                        spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                           spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[0], 6), 10)
                              | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                                 spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[1], 6), 10) << 8, 10
                              ),
                           10
                        ),
                        10
                     )
                     | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[2], 6), 10) << 16, 10),
                  10
               ),
               10
            )
            | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[3], 6), 10) << 24, 10),
         10
      );
   }

   public static void spr_u2158__u2159_/* $VF was: spr⅘⅙ */(long i, byte[] abyte) {
      abyte[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 24, 10), 10);
      abyte[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 16, 10), 10);
      abyte[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 8, 10), 10);
      abyte[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 10);
   }

   public static long spr_u2023__u215A_/* $VF was: spr‣⅚ */(byte[] abyte, int i) {
      long j = spr_u2120__u215A_/* $VF was: spr℠⅚ */(abyte, i);
      long k = spr_u2120__u215A_/* $VF was: spr℠⅚ */(abyte, i + 4);
      return spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(j, 10) << 32 | spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(k, 10);
   }

   public static void spr_u2515__u215A_/* $VF was: spr┕⅚ */(long i, byte[] abyte, int j) {
      spr_u2543__u215A_/* $VF was: spr╃⅚ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i >> 32, 12), abyte, j);
      spr_u2543__u215A_/* $VF was: spr╃⅚ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 12), abyte, j + 4);
   }

   public static void spr_u2543__u215A_/* $VF was: spr╃⅚ */(long i, byte[] abyte, int j) {
      int i1 = j;
      byte b2 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 24, 10), 10);
      j++;
      abyte[i1] = b2;
      int l = j;
      byte b1 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 16, 10), 10);
      j++;
      abyte[l] = b1;
      int k = j;
      byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 8, 10), 10);
      j++;
      abyte[k] = b0;
      abyte[j] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 10);
   }

   public static long spr_u2120__u215A_/* $VF was: spr℠⅚ */(byte[] abyte, int i) {
      return spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
               spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                  spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                        spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                           spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                                 spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                                    spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[i], 6), 10) << 24, 10
                                 ),
                                 10
                              )
                              | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                                 spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[++i], 6), 10) << 16, 10
                              ),
                           10
                        ),
                        10
                     )
                     | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[++i], 6), 10) << 8, 10),
                  10
               ),
               10
            )
            | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[++i], 6), 10),
         10
      );
   }

   public static void spr_u2544__u215A_/* $VF was: spr╄⅚ */(long i, byte[] abyte) {
      spr_u2158__u2159_/* $VF was: spr⅘⅙ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i >> 32, 12), abyte);
      spr_u2543__u215A_/* $VF was: spr╃⅚ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 12), abyte, 4);
   }

   public static void spr_u2030__u215A_/* $VF was: spr‰⅚ */(long i, byte[] abyte, int j) {
      spr_u232D__u215B_/* $VF was: spr⌭⅛ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 12), abyte, j);
      spr_u232D__u215B_/* $VF was: spr⌭⅛ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i >> 32, 12), abyte, j + 4);
   }

   public static long spr_u253F__u215A_/* $VF was: spr┿⅚ */(byte[] abyte) {
      return spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
               spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                  spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                        spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                           spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                                 spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                                    spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[0], 6), 10) << 24, 10
                                 ),
                                 10
                              )
                              | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                                 spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[1], 6), 10) << 16, 10
                              ),
                           10
                        ),
                        10
                     )
                     | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[2], 6), 10) << 8, 10),
                  10
               ),
               10
            )
            | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[3], 6), 10),
         10
      );
   }

   public static void spr_u00A9__u215A_/* $VF was: spr©⅚ */(long i, byte[] abyte) {
      abyte[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 10);
      abyte[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 8, 10), 10);
      abyte[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 16, 10), 10);
      abyte[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 24, 10), 10);
   }

   public static long spr_u2551__u215A_/* $VF was: spr║⅚ */(byte[] abyte, int i) {
      return spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
               spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                  spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                        spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                           spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[i], 6), 10)
                              | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                                 spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[++i], 6), 10) << 8, 10
                              ),
                           10
                        ),
                        10
                     )
                     | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[++i], 6), 10) << 16, 10),
                  10
               ),
               10
            )
            | spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(abyte[++i], 6), 10) << 24, 10),
         10
      );
   }

   public static long spr_u2586__u215A_/* $VF was: spr▆⅚ */(byte[] abyte) {
      long i = spr_u3004__u2159_/* $VF was: spr〄⅙ */(abyte);
      return spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(spr_u2551__u215A_/* $VF was: spr║⅚ */(abyte, 4), 10) << 32 | spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(i, 10);
   }

   public static void spr_u232D__u215B_/* $VF was: spr⌭⅛ */(long i, byte[] abyte, int j) {
      int i1 = j;
      byte b2 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 10);
      j++;
      abyte[i1] = b2;
      int l = j;
      byte b1 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 8, 10), 10);
      j++;
      abyte[l] = b1;
      int k = j;
      byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 16, 10), 10);
      j++;
      abyte[k] = b0;
      abyte[j] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 24, 10), 10);
   }

   public static long spr_u2504__u215A_/* $VF was: spr┄⅚ */(byte[] abyte) {
      long i = spr_u253F__u215A_/* $VF was: spr┿⅚ */(abyte);
      long j = spr_u2120__u215A_/* $VF was: spr℠⅚ */(abyte, 4);
      return spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(i, 10) << 32 | spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(j, 10);
   }
}
