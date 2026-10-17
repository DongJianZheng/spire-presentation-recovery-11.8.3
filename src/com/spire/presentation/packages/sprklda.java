package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprklda extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   public sprklda() {
      super(21866);
   }

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u201D_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u2031_.containsKey(i)) {
         return spr_u2031_.get(i).byteValue();
      }

      short short6;
      switch (i) {
         case 166:
            short6 = 129;


            int short5 = 129;
            break;
         case 167:
            byte b260;
            short6 = b260 = 21;
            break;
         case 171:
            byte b259;
            short6 = b259 = 60;
            break;
         case 172:
            short short4;
            short6 = short4 = 131;
            break;
         case 173:
            byte b258;
            short6 = b258 = 45;
            break;
         case 174:
            byte b257;
            short6 = b257 = 82;
            break;
         case 177:
            byte b256;
            short6 = b256 = 43;
            break;
         case 181:
            short short3;
            short6 = short3 = 222;
            break;
         case 182:
            byte b255;
            short6 = b255 = 20;
            break;
         case 187:
            byte b254;
            short6 = b254 = 62;
            break;
         case 192:
            byte b253;
            short6 = b253 = 65;
            break;
         case 193:
            byte b252;
            short6 = b252 = 65;
            break;
         case 194:
            byte b251;
            short6 = b251 = 65;
            break;
         case 195:
            byte b250;
            short6 = b250 = 65;
            break;
         case 196:
            byte b249;
            short6 = b249 = 65;
            break;
         case 197:
            byte b248;
            short6 = b248 = 65;
            break;
         case 199:
            byte b247;
            short6 = b247 = 67;
            break;
         case 200:
            byte b246;
            short6 = b246 = 69;
            break;
         case 201:
            byte b245;
            short6 = b245 = 69;
            break;
         case 202:
            byte b244;
            short6 = b244 = 69;
            break;
         case 203:
            byte b243;
            short6 = b243 = 69;
            break;
         case 204:
            byte b242;
            short6 = b242 = 73;
            break;
         case 205:
            byte b241;
            short6 = b241 = 73;
            break;
         case 206:
            byte b240;
            short6 = b240 = 73;
            break;
         case 207:
            byte b239;
            short6 = b239 = 73;
            break;
         case 209:
            byte b238;
            short6 = b238 = 78;
            break;
         case 210:
            byte b237;
            short6 = b237 = 79;
            break;
         case 211:
            byte b236;
            short6 = b236 = 79;
            break;
         case 212:
            byte b235;
            short6 = b235 = 79;
            break;
         case 213:
            byte b234;
            short6 = b234 = 79;
            break;
         case 214:
            byte b233;
            short6 = b233 = 79;
            break;
         case 216:
            byte b232;
            short6 = b232 = 79;
            break;
         case 217:
            byte b231;
            short6 = b231 = 85;
            break;
         case 218:
            byte b230;
            short6 = b230 = 85;
            break;
         case 219:
            byte b229;
            short6 = b229 = 85;
            break;
         case 220:
            byte b228;
            short6 = b228 = 85;
            break;
         case 221:
            byte b227;
            short6 = b227 = 89;
            break;
         case 224:
            byte b226;
            short6 = b226 = 97;
            break;
         case 225:
            byte b225;
            short6 = b225 = 97;
            break;
         case 226:
            byte b224;
            short6 = b224 = 97;
            break;
         case 227:
            byte b223;
            short6 = b223 = 97;
            break;
         case 228:
            byte b222;
            short6 = b222 = 97;
            break;
         case 229:
            byte b221;
            short6 = b221 = 97;
            break;
         case 231:
            byte b220;
            short6 = b220 = 99;
            break;
         case 232:
            byte b219;
            short6 = b219 = 101;
            break;
         case 233:
            byte b218;
            short6 = b218 = 101;
            break;
         case 234:
            byte b217;
            short6 = b217 = 101;
            break;
         case 235:
            byte b216;
            short6 = b216 = 101;
            break;
         case 236:
            byte b215;
            short6 = b215 = 105;
            break;
         case 237:
            byte b214;
            short6 = b214 = 105;
            break;
         case 238:
            byte b213;
            short6 = b213 = 105;
            break;
         case 239:
            byte b212;
            short6 = b212 = 105;
            break;
         case 241:
            byte b211;
            short6 = b211 = 110;
            break;
         case 242:
            byte b210;
            short6 = b210 = 111;
            break;
         case 243:
            byte b209;
            short6 = b209 = 111;
            break;
         case 244:
            byte b208;
            short6 = b208 = 111;
            break;
         case 245:
            byte b207;
            short6 = b207 = 111;
            break;
         case 246:
            byte b206;
            short6 = b206 = 111;
            break;
         case 248:
            byte b205;
            short6 = b205 = 111;
            break;
         case 249:
            byte b204;
            short6 = b204 = 117;
            break;
         case 250:
            byte b203;
            short6 = b203 = 117;
            break;
         case 251:
            byte b202;
            short6 = b202 = 117;
            break;
         case 252:
            byte b201;
            short6 = b201 = 117;
            break;
         case 253:
            byte b200;
            short6 = b200 = 121;
            break;
         case 255:
            byte b199;
            short6 = b199 = 121;
            break;
         case 256:
            byte b198;
            short6 = b198 = 65;
            break;
         case 257:
            byte b197;
            short6 = b197 = 97;
            break;
         case 258:
            byte b196;
            short6 = b196 = 65;
            break;
         case 259:
            byte b195;
            short6 = b195 = 97;
            break;
         case 260:
            byte b194;
            short6 = b194 = 65;
            break;
         case 261:
            byte b193;
            short6 = b193 = 97;
            break;
         case 262:
            byte b192;
            short6 = b192 = 67;
            break;
         case 263:
            byte b191;
            short6 = b191 = 99;
            break;
         case 264:
            byte b190;
            short6 = b190 = 67;
            break;
         case 265:
            byte b189;
            short6 = b189 = 99;
            break;
         case 266:
            byte b188;
            short6 = b188 = 67;
            break;
         case 267:
            byte b187;
            short6 = b187 = 99;
            break;
         case 268:
            byte b186;
            short6 = b186 = 67;
            break;
         case 269:
            byte b185;
            short6 = b185 = 99;
            break;
         case 270:
            byte b184;
            short6 = b184 = 68;
            break;
         case 271:
            byte b183;
            short6 = b183 = 100;
            break;
         case 272:
            byte b182;
            short6 = b182 = 68;
            break;
         case 273:
            byte b181;
            short6 = b181 = 100;
            break;
         case 274:
            byte b180;
            short6 = b180 = 69;
            break;
         case 275:
            byte b179;
            short6 = b179 = 101;
            break;
         case 276:
            byte b178;
            short6 = b178 = 69;
            break;
         case 277:
            byte b177;
            short6 = b177 = 101;
            break;
         case 278:
            byte b176;
            short6 = b176 = 69;
            break;
         case 279:
            byte b175;
            short6 = b175 = 101;
            break;
         case 280:
            byte b174;
            short6 = b174 = 69;
            break;
         case 281:
            byte b173;
            short6 = b173 = 101;
            break;
         case 282:
            byte b172;
            short6 = b172 = 69;
            break;
         case 283:
            byte b171;
            short6 = b171 = 101;
            break;
         case 284:
            byte b170;
            short6 = b170 = 71;
            break;
         case 285:
            byte b169;
            short6 = b169 = 103;
            break;
         case 286:
            byte b168;
            short6 = b168 = 71;
            break;
         case 287:
            byte b167;
            short6 = b167 = 103;
            break;
         case 288:
            byte b166;
            short6 = b166 = 71;
            break;
         case 289:
            byte b165;
            short6 = b165 = 103;
            break;
         case 290:
            byte b164;
            short6 = b164 = 71;
            break;
         case 291:
            byte b163;
            short6 = b163 = 103;
            break;
         case 292:
            byte b162;
            short6 = b162 = 72;
            break;
         case 293:
            byte b161;
            short6 = b161 = 104;
            break;
         case 294:
            byte b160;
            short6 = b160 = 72;
            break;
         case 295:
            byte b159;
            short6 = b159 = 104;
            break;
         case 296:
            byte b158;
            short6 = b158 = 73;
            break;
         case 297:
            byte b157;
            short6 = b157 = 105;
            break;
         case 298:
            byte b156;
            short6 = b156 = 73;
            break;
         case 299:
            byte b155;
            short6 = b155 = 105;
            break;
         case 300:
            byte b154;
            short6 = b154 = 73;
            break;
         case 301:
            byte b153;
            short6 = b153 = 105;
            break;
         case 302:
            byte b152;
            short6 = b152 = 73;
            break;
         case 303:
            byte b151;
            short6 = b151 = 105;
            break;
         case 304:
            byte b150;
            short6 = b150 = 73;
            break;
         case 308:
            byte b149;
            short6 = b149 = 74;
            break;
         case 309:
            byte b148;
            short6 = b148 = 106;
            break;
         case 310:
            byte b147;
            short6 = b147 = 75;
            break;
         case 311:
            byte b146;
            short6 = b146 = 107;
            break;
         case 313:
            byte b145;
            short6 = b145 = 76;
            break;
         case 314:
            byte b144;
            short6 = b144 = 108;
            break;
         case 315:
            byte b143;
            short6 = b143 = 76;
            break;
         case 316:
            byte b142;
            short6 = b142 = 108;
            break;
         case 317:
            byte b141;
            short6 = b141 = 76;
            break;
         case 318:
            byte b140;
            short6 = b140 = 108;
            break;
         case 321:
            byte b139;
            short6 = b139 = 76;
            break;
         case 322:
            byte b138;
            short6 = b138 = 108;
            break;
         case 323:
            byte b137;
            short6 = b137 = 78;
            break;
         case 324:
            byte b136;
            short6 = b136 = 110;
            break;
         case 325:
            byte b135;
            short6 = b135 = 78;
            break;
         case 326:
            byte b134;
            short6 = b134 = 110;
            break;
         case 327:
            byte b133;
            short6 = b133 = 78;
            break;
         case 328:
            byte b132;
            short6 = b132 = 110;
            break;
         case 332:
            byte b131;
            short6 = b131 = 79;
            break;
         case 333:
            byte b130;
            short6 = b130 = 111;
            break;
         case 334:
            byte b129;
            short6 = b129 = 79;
            break;
         case 335:
            byte b128;
            short6 = b128 = 111;
            break;
         case 336:
            byte b127;
            short6 = b127 = 79;
            break;
         case 337:
            byte b126;
            short6 = b126 = 111;
            break;
         case 340:
            byte b125;
            short6 = b125 = 82;
            break;
         case 341:
            byte b124;
            short6 = b124 = 114;
            break;
         case 342:
            byte b123;
            short6 = b123 = 82;
            break;
         case 343:
            byte b122;
            short6 = b122 = 114;
            break;
         case 344:
            byte b121;
            short6 = b121 = 82;
            break;
         case 345:
            byte b120;
            short6 = b120 = 114;
            break;
         case 346:
            byte b119;
            short6 = b119 = 83;
            break;
         case 347:
            byte b118;
            short6 = b118 = 115;
            break;
         case 348:
            byte b117;
            short6 = b117 = 83;
            break;
         case 349:
            byte b116;
            short6 = b116 = 115;
            break;
         case 350:
            byte b115;
            short6 = b115 = 83;
            break;
         case 351:
            byte b114;
            short6 = b114 = 115;
            break;
         case 352:
            byte b113;
            short6 = b113 = 83;
            break;
         case 353:
            byte b112;
            short6 = b112 = 115;
            break;
         case 354:
            byte b111;
            short6 = b111 = 84;
            break;
         case 355:
            byte b110;
            short6 = b110 = 116;
            break;
         case 356:
            byte b109;
            short6 = b109 = 84;
            break;
         case 357:
            byte b108;
            short6 = b108 = 116;
            break;
         case 358:
            byte b107;
            short6 = b107 = 84;
            break;
         case 359:
            byte b106;
            short6 = b106 = 116;
            break;
         case 360:
            byte b105;
            short6 = b105 = 85;
            break;
         case 361:
            byte b104;
            short6 = b104 = 117;
            break;
         case 362:
            byte b103;
            short6 = b103 = 85;
            break;
         case 363:
            byte b102;
            short6 = b102 = 117;
            break;
         case 364:
            byte b101;
            short6 = b101 = 85;
            break;
         case 365:
            byte b100;
            short6 = b100 = 117;
            break;
         case 366:
            byte b99;
            short6 = b99 = 85;
            break;
         case 367:
            byte b98;
            short6 = b98 = 117;
            break;
         case 368:
            byte b97;
            short6 = b97 = 85;
            break;
         case 369:
            byte b96;
            short6 = b96 = 117;
            break;
         case 370:
            byte b95;
            short6 = b95 = 85;
            break;
         case 371:
            byte b94;
            short6 = b94 = 117;
            break;
         case 372:
            byte b93;
            short6 = b93 = 87;
            break;
         case 373:
            byte b92;
            short6 = b92 = 119;
            break;
         case 374:
            byte b91;
            short6 = b91 = 89;
            break;
         case 375:
            byte b90;
            short6 = b90 = 121;
            break;
         case 376:
            byte b89;
            short6 = b89 = 89;
            break;
         case 377:
            byte b88;
            short6 = b88 = 90;
            break;
         case 378:
            byte b87;
            short6 = b87 = 122;
            break;
         case 379:
            byte b86;
            short6 = b86 = 90;
            break;
         case 380:
            byte b85;
            short6 = b85 = 122;
            break;
         case 381:
            byte b84;
            short6 = b84 = 90;
            break;
         case 382:
            byte b83;
            short6 = b83 = 122;
            break;
         case 384:
            byte b82;
            short6 = b82 = 98;
            break;
         case 407:
            byte b81;
            short6 = b81 = 73;
            break;
         case 410:
            byte b80;
            short6 = b80 = 108;
            break;
         case 415:
            byte b79;
            short6 = b79 = 79;
            break;
         case 416:
            byte b78;
            short6 = b78 = 79;
            break;
         case 417:
            byte b77;
            short6 = b77 = 111;
            break;
         case 427:
            byte b76;
            short6 = b76 = 116;
            break;
         case 430:
            byte b75;
            short6 = b75 = 84;
            break;
         case 431:
            byte b74;
            short6 = b74 = 85;
            break;
         case 432:
            byte b73;
            short6 = b73 = 117;
            break;
         case 461:
            byte b72;
            short6 = b72 = 65;
            break;
         case 462:
            byte b71;
            short6 = b71 = 97;
            break;
         case 463:
            byte b70;
            short6 = b70 = 73;
            break;
         case 464:
            byte b69;
            short6 = b69 = 105;
            break;
         case 465:
            byte b68;
            short6 = b68 = 79;
            break;
         case 466:
            byte b67;
            short6 = b67 = 111;
            break;
         case 467:
            byte b66;
            short6 = b66 = 85;
            break;
         case 468:
            byte b65;
            short6 = b65 = 117;
            break;
         case 469:
            byte b64;
            short6 = b64 = 85;
            break;
         case 470:
            byte b63;
            short6 = b63 = 117;
            break;
         case 471:
            byte b62;
            short6 = b62 = 85;
            break;
         case 472:
            byte b61;
            short6 = b61 = 117;
            break;
         case 473:
            byte b60;
            short6 = b60 = 85;
            break;
         case 474:
            byte b59;
            short6 = b59 = 117;
            break;
         case 475:
            byte b58;
            short6 = b58 = 85;
            break;
         case 476:
            byte b57;
            short6 = b57 = 117;
            break;
         case 478:
            byte b56;
            short6 = b56 = 65;
            break;
         case 479:
            byte b55;
            short6 = b55 = 97;
            break;
         case 484:
            byte b54;
            short6 = b54 = 71;
            break;
         case 485:
            byte b53;
            short6 = b53 = 103;
            break;
         case 486:
            byte b52;
            short6 = b52 = 71;
            break;
         case 487:
            byte b51;
            short6 = b51 = 103;
            break;
         case 488:
            byte b50;
            short6 = b50 = 75;
            break;
         case 489:
            byte b49;
            short6 = b49 = 107;
            break;
         case 490:
            byte b48;
            short6 = b48 = 79;
            break;
         case 491:
            byte b47;
            short6 = b47 = 111;
            break;
         case 492:
            byte b46;
            short6 = b46 = 79;
            break;
         case 493:
            byte b45;
            short6 = b45 = 111;
            break;
         case 496:
            byte b44;
            short6 = b44 = 106;
            break;
         case 8211:
            byte b43;
            short6 = b43 = 45;
            break;
         case 8212:
            byte b42;
            short6 = b42 = 45;
            break;
         case 8216:
            byte b41;
            short6 = b41 = 39;
            break;
         case 8217:
            byte b40;
            short6 = b40 = 39;
            break;
         case 8218:
            byte b39;
            short6 = b39 = 39;
            break;
         case 8220:
            byte b38;
            short6 = b38 = 34;
            break;
         case 8221:
            byte b37;
            short6 = b37 = 34;
            break;
         case 8222:
            byte b36;
            short6 = b36 = 34;
            break;
         case 8224:
            short short2;
            short6 = short2 = 138;
            break;
         case 8225:
            short short1;
            short6 = short1 = 188;
            break;
         case 8226:
            byte b35;
            short6 = b35 = 7;
            break;
         case 8230:
            byte b34;
            short6 = b34 = 58;
            break;
         case 8240:
            byte b33;
            short6 = b33 = 37;
            break;
         case 8249:
            byte b32;
            short6 = b32 = 60;
            break;
         case 8250:
            byte b31;
            short6 = b31 = 62;
            break;
         case 8252:
            byte b30;
            short6 = b30 = 19;
            break;
         case 8482:
            byte b29;
            short6 = b29 = 84;
            break;
         case 8592:
            byte b28;
            short6 = b28 = 27;
            break;
         case 8593:
            byte b27;
            short6 = b27 = 24;
            break;
         case 8594:
            byte b26;
            short6 = b26 = 26;
            break;
         case 8595:
            byte b25;
            short6 = b25 = 25;
            break;
         case 8596:
            byte b24;
            short6 = b24 = 29;
            break;
         case 8597:
            byte b23;
            short6 = b23 = 18;
            break;
         case 8616:
            byte b22;
            short6 = b22 = 23;
            break;
         case 8735:
            byte b21;
            short6 = b21 = 28;
            break;
         case 8962:
            byte b20;
            short6 = b20 = 127;
            break;
         case 9644:
            byte b19;
            short6 = b19 = 22;
            break;
         case 9650:
            byte b18;
            short6 = b18 = 30;
            break;
         case 9658:
            byte b17;
            short6 = b17 = 16;
            break;
         case 9660:
            byte b16;
            short6 = b16 = 31;
            break;
         case 9668:
            byte b15;
            short6 = b15 = 17;
            break;
         case 9675:
            byte b14;
            short6 = b14 = 9;
            break;
         case 9688:
            byte b13;
            short6 = b13 = 8;
            break;
         case 9689:
            byte b12;
            short6 = b12 = 10;
            break;
         case 9786:
            byte b11;
            short6 = b11 = 1;
            break;
         case 9787:
            byte b10;
            short6 = b10 = 2;
            break;
         case 9788:
            byte b9;
            short6 = b9 = 15;
            break;
         case 9792:
            byte b8;
            short6 = b8 = 12;
            break;
         case 9794:
            byte b7;
            short6 = b7 = 11;
            break;
         case 9824:
            byte b6;
            short6 = b6 = 6;
            break;
         case 9827:
            byte b5;
            short6 = b5 = 5;
            break;
         case 9829:
            byte b4;
            short6 = b4 = 3;
            break;
         case 9830:
            byte b3;
            short6 = b3 = 4;
            break;
         case 9834:
            byte b2;
            short6 = b2 = 13;
            break;
         case 9835:
            byte b1;
            short6 = b1 = 14;
            break;
         default:
            byte b0;
            short6 = b0 = 63;
      }

      return (byte)short6;
   }

   static {
      spr_u201D_.put(0, 0);
      spr_u201D_.put(1, 1);
      spr_u201D_.put(2, 2);
      spr_u201D_.put(3, 3);
      spr_u201D_.put(4, 4);
      spr_u201D_.put(5, 5);
      spr_u201D_.put(6, 6);
      spr_u201D_.put(7, 7);
      spr_u201D_.put(8, 8);
      spr_u201D_.put(9, 9);
      spr_u201D_.put(10, 10);
      spr_u201D_.put(11, 11);
      spr_u201D_.put(12, 12);
      spr_u201D_.put(13, 13);
      spr_u201D_.put(14, 14);
      spr_u201D_.put(15, 15);
      spr_u201D_.put(16, 16);
      spr_u201D_.put(17, 17);
      spr_u201D_.put(18, 18);
      spr_u201D_.put(19, 19);
      spr_u201D_.put(20, 20);
      spr_u201D_.put(21, 21);
      spr_u201D_.put(22, 22);
      spr_u201D_.put(23, 23);
      spr_u201D_.put(24, 24);
      spr_u201D_.put(25, 25);
      spr_u201D_.put(26, 26);
      spr_u201D_.put(27, 27);
      spr_u201D_.put(28, 28);
      spr_u201D_.put(29, 29);
      spr_u201D_.put(30, 30);
      spr_u201D_.put(31, 31);
      spr_u201D_.put(32, 32);
      spr_u201D_.put(33, 33);
      spr_u201D_.put(34, 34);
      spr_u201D_.put(35, 35);
      spr_u201D_.put(36, 36);
      spr_u201D_.put(37, 37);
      spr_u201D_.put(38, 38);
      spr_u201D_.put(39, 39);
      spr_u201D_.put(40, 40);
      spr_u201D_.put(41, 41);
      spr_u201D_.put(42, 42);
      spr_u201D_.put(43, 43);
      spr_u201D_.put(44, 44);
      spr_u201D_.put(45, 45);
      spr_u201D_.put(46, 46);
      spr_u201D_.put(47, 47);
      spr_u201D_.put(48, 48);
      spr_u201D_.put(49, 49);
      spr_u201D_.put(50, 50);
      spr_u201D_.put(51, 51);
      spr_u201D_.put(52, 52);
      spr_u201D_.put(53, 53);
      spr_u201D_.put(54, 54);
      spr_u201D_.put(55, 55);
      spr_u201D_.put(56, 56);
      spr_u201D_.put(57, 57);
      spr_u201D_.put(58, 58);
      spr_u201D_.put(59, 59);
      spr_u201D_.put(60, 60);
      spr_u201D_.put(61, 61);
      spr_u201D_.put(62, 62);
      spr_u201D_.put(63, 63);
      spr_u201D_.put(64, 64);
      spr_u201D_.put(65, 65);
      spr_u201D_.put(66, 66);
      spr_u201D_.put(67, 67);
      spr_u201D_.put(68, 68);
      spr_u201D_.put(69, 69);
      spr_u201D_.put(70, 70);
      spr_u201D_.put(71, 71);
      spr_u201D_.put(72, 72);
      spr_u201D_.put(73, 73);
      spr_u201D_.put(74, 74);
      spr_u201D_.put(75, 75);
      spr_u201D_.put(76, 76);
      spr_u201D_.put(77, 77);
      spr_u201D_.put(78, 78);
      spr_u201D_.put(79, 79);
      spr_u201D_.put(80, 80);
      spr_u201D_.put(81, 81);
      spr_u201D_.put(82, 82);
      spr_u201D_.put(83, 83);
      spr_u201D_.put(84, 84);
      spr_u201D_.put(85, 85);
      spr_u201D_.put(86, 86);
      spr_u201D_.put(87, 87);
      spr_u201D_.put(88, 88);
      spr_u201D_.put(89, 89);
      spr_u201D_.put(90, 90);
      spr_u201D_.put(91, 91);
      spr_u201D_.put(92, 92);
      spr_u201D_.put(93, 93);
      spr_u201D_.put(94, 94);
      spr_u201D_.put(95, 95);
      spr_u201D_.put(96, 96);
      spr_u201D_.put(97, 97);
      spr_u201D_.put(98, 98);
      spr_u201D_.put(99, 99);
      spr_u201D_.put(100, 100);
      spr_u201D_.put(101, 101);
      spr_u201D_.put(102, 102);
      spr_u201D_.put(103, 103);
      spr_u201D_.put(104, 104);
      spr_u201D_.put(105, 105);
      spr_u201D_.put(106, 106);
      spr_u201D_.put(107, 107);
      spr_u201D_.put(108, 108);
      spr_u201D_.put(109, 109);
      spr_u201D_.put(110, 110);
      spr_u201D_.put(111, 111);
      spr_u201D_.put(112, 112);
      spr_u201D_.put(113, 113);
      spr_u201D_.put(114, 114);
      spr_u201D_.put(115, 115);
      spr_u201D_.put(116, 116);
      spr_u201D_.put(117, 117);
      spr_u201D_.put(118, 118);
      spr_u201D_.put(119, 119);
      spr_u201D_.put(120, 120);
      spr_u201D_.put(121, 121);
      spr_u201D_.put(122, 122);
      spr_u201D_.put(123, 123);
      spr_u201D_.put(124, 124);
      spr_u201D_.put(125, 125);
      spr_u201D_.put(126, 126);
      spr_u201D_.put(127, 127);
      spr_u201D_.put(128, 9472);
      spr_u201D_.put(129, 9474);
      spr_u201D_.put(130, 9484);
      spr_u201D_.put(131, 9488);
      spr_u201D_.put(132, 9492);
      spr_u201D_.put(133, 9496);
      spr_u201D_.put(134, 9500);
      spr_u201D_.put(135, 9508);
      spr_u201D_.put(136, 9516);
      spr_u201D_.put(137, 9524);
      spr_u201D_.put(138, 9532);
      spr_u201D_.put(139, 9600);
      spr_u201D_.put(140, 9604);
      spr_u201D_.put(141, 9608);
      spr_u201D_.put(142, 9612);
      spr_u201D_.put(143, 9616);
      spr_u201D_.put(144, 9617);
      spr_u201D_.put(145, 9618);
      spr_u201D_.put(146, 9619);
      spr_u201D_.put(147, 8992);
      spr_u201D_.put(148, 9632);
      spr_u201D_.put(149, 8729);
      spr_u201D_.put(150, 8730);
      spr_u201D_.put(151, 8776);
      spr_u201D_.put(152, 8804);
      spr_u201D_.put(153, 8805);
      spr_u201D_.put(154, 160);
      spr_u201D_.put(155, 8993);
      spr_u201D_.put(156, 176);
      spr_u201D_.put(157, 178);
      spr_u201D_.put(158, 183);
      spr_u201D_.put(159, 247);
      spr_u201D_.put(160, 9552);
      spr_u201D_.put(161, 9553);
      spr_u201D_.put(162, 9554);
      spr_u201D_.put(163, 1105);
      spr_u201D_.put(164, 1108);
      spr_u201D_.put(165, 9556);
      spr_u201D_.put(166, 1110);
      spr_u201D_.put(167, 1111);
      spr_u201D_.put(168, 9559);
      spr_u201D_.put(169, 9560);
      spr_u201D_.put(170, 9561);
      spr_u201D_.put(171, 9562);
      spr_u201D_.put(172, 9563);
      spr_u201D_.put(173, 1169);
      spr_u201D_.put(174, 1118);
      spr_u201D_.put(175, 9566);
      spr_u201D_.put(176, 9567);
      spr_u201D_.put(177, 9568);
      spr_u201D_.put(178, 9569);
      spr_u201D_.put(179, 1025);
      spr_u201D_.put(180, 1028);
      spr_u201D_.put(181, 9571);
      spr_u201D_.put(182, 1030);
      spr_u201D_.put(183, 1031);
      spr_u201D_.put(184, 9574);
      spr_u201D_.put(185, 9575);
      spr_u201D_.put(186, 9576);
      spr_u201D_.put(187, 9577);
      spr_u201D_.put(188, 9578);
      spr_u201D_.put(189, 1168);
      spr_u201D_.put(190, 1038);
      spr_u201D_.put(191, 169);
      spr_u201D_.put(192, 1102);
      spr_u201D_.put(193, 1072);
      spr_u201D_.put(194, 1073);
      spr_u201D_.put(195, 1094);
      spr_u201D_.put(196, 1076);
      spr_u201D_.put(197, 1077);
      spr_u201D_.put(198, 1092);
      spr_u201D_.put(199, 1075);
      spr_u201D_.put(200, 1093);
      spr_u201D_.put(201, 1080);
      spr_u201D_.put(202, 1081);
      spr_u201D_.put(203, 1082);
      spr_u201D_.put(204, 1083);
      spr_u201D_.put(205, 1084);
      spr_u201D_.put(206, 1085);
      spr_u201D_.put(207, 1086);
      spr_u201D_.put(208, 1087);
      spr_u201D_.put(209, 1103);
      spr_u201D_.put(210, 1088);
      spr_u201D_.put(211, 1089);
      spr_u201D_.put(212, 1090);
      spr_u201D_.put(213, 1091);
      spr_u201D_.put(214, 1078);
      spr_u201D_.put(215, 1074);
      spr_u201D_.put(216, 1100);
      spr_u201D_.put(217, 1099);
      spr_u201D_.put(218, 1079);
      spr_u201D_.put(219, 1096);
      spr_u201D_.put(220, 1101);
      spr_u201D_.put(221, 1097);
      spr_u201D_.put(222, 1095);
      spr_u201D_.put(223, 1098);
      spr_u201D_.put(224, 1070);
      spr_u201D_.put(225, 1040);
      spr_u201D_.put(226, 1041);
      spr_u201D_.put(227, 1062);
      spr_u201D_.put(228, 1044);
      spr_u201D_.put(229, 1045);
      spr_u201D_.put(230, 1060);
      spr_u201D_.put(231, 1043);
      spr_u201D_.put(232, 1061);
      spr_u201D_.put(233, 1048);
      spr_u201D_.put(234, 1049);
      spr_u201D_.put(235, 1050);
      spr_u201D_.put(236, 1051);
      spr_u201D_.put(237, 1052);
      spr_u201D_.put(238, 1053);
      spr_u201D_.put(239, 1054);
      spr_u201D_.put(240, 1055);
      spr_u201D_.put(241, 1071);
      spr_u201D_.put(242, 1056);
      spr_u201D_.put(243, 1057);
      spr_u201D_.put(244, 1058);
      spr_u201D_.put(245, 1059);
      spr_u201D_.put(246, 1046);
      spr_u201D_.put(247, 1042);
      spr_u201D_.put(248, 1068);
      spr_u201D_.put(249, 1067);
      spr_u201D_.put(250, 1047);
      spr_u201D_.put(251, 1064);
      spr_u201D_.put(252, 1069);
      spr_u201D_.put(253, 1065);
      spr_u201D_.put(254, 1063);
      spr_u201D_.put(255, 1066);
      Iterator iterator = spr_u201D_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u2031_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }
}
