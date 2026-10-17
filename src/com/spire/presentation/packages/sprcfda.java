package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprcfda extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u201D_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u2031_.containsKey(i)) {
         return spr_u2031_.get(i).byteValue();
      }

      byte b290;
      switch (i) {
         case 161:
            b290 = 33;


            int b289 = 33;
            break;
         case 162:
            byte b288;
            b290 = b288 = 99;
            break;
         case 165:
            byte b287;
            b290 = b287 = 89;
            break;
         case 166:
            byte b286;
            b290 = b286 = 124;
            break;
         case 169:
            byte b285;
            b290 = b285 = 67;
            break;
         case 170:
            byte b284;
            b290 = b284 = 97;
            break;
         case 171:
            byte b283;
            b290 = b283 = 60;
            break;
         case 174:
            byte b282;
            b290 = b282 = 82;
            break;
         case 178:
            byte b281;
            b290 = b281 = 50;
            break;
         case 179:
            byte b280;
            b290 = b280 = 51;
            break;
         case 183:
            byte b279;
            b290 = b279 = 46;
            break;
         case 185:
            byte b278;
            b290 = b278 = 49;
            break;
         case 186:
            byte b277;
            b290 = b277 = 111;
            break;
         case 187:
            byte b276;
            b290 = b276 = 62;
            break;
         case 192:
            byte b275;
            b290 = b275 = 65;
            break;
         case 199:
            byte b274;
            b290 = b274 = 67;
            break;
         case 200:
            byte b273;
            b290 = b273 = 69;
            break;
         case 202:
            byte b272;
            b290 = b272 = 69;
            break;
         case 204:
            byte b271;
            b290 = b271 = 73;
            break;
         case 207:
            byte b270;
            b290 = b270 = 73;
            break;
         case 208:
            byte b269;
            b290 = b269 = 68;
            break;
         case 209:
            byte b268;
            b290 = b268 = 78;
            break;
         case 210:
            byte b267;
            b290 = b267 = 79;
            break;
         case 211:
            byte b266;
            b290 = b266 = 79;
            break;
         case 217:
            byte b265;
            b290 = b265 = 85;
            break;
         case 221:
            byte b264;
            b290 = b264 = 89;
            break;
         case 224:
            byte b263;
            b290 = b263 = 97;
            break;
         case 231:
            byte b262;
            b290 = b262 = 99;
            break;
         case 232:
            byte b261;
            b290 = b261 = 101;
            break;
         case 234:
            byte b260;
            b290 = b260 = 101;
            break;
         case 236:
            byte b259;
            b290 = b259 = 105;
            break;
         case 239:
            byte b258;
            b290 = b258 = 105;
            break;
         case 241:
            byte b257;
            b290 = b257 = 110;
            break;
         case 242:
            byte b256;
            b290 = b256 = 111;
            break;
         case 243:
            byte b255;
            b290 = b255 = 111;
            break;
         case 249:
            byte b254;
            b290 = b254 = 117;
            break;
         case 253:
            byte b253;
            b290 = b253 = 121;
            break;
         case 255:
            byte b252;
            b290 = b252 = 121;
            break;
         case 258:
            byte b251;
            b290 = b251 = 65;
            break;
         case 259:
            byte b250;
            b290 = b250 = 97;
            break;
         case 262:
            byte b249;
            b290 = b249 = 67;
            break;
         case 263:
            byte b248;
            b290 = b248 = 99;
            break;
         case 264:
            byte b247;
            b290 = b247 = 67;
            break;
         case 265:
            byte b246;
            b290 = b246 = 99;
            break;
         case 266:
            byte b245;
            b290 = b245 = 67;
            break;
         case 267:
            byte b244;
            b290 = b244 = 99;
            break;
         case 270:
            byte b243;
            b290 = b243 = 68;
            break;
         case 271:
            byte b242;
            b290 = b242 = 100;
            break;
         case 276:
            byte b241;
            b290 = b241 = 69;
            break;
         case 277:
            byte b240;
            b290 = b240 = 101;
            break;
         case 282:
            byte b239;
            b290 = b239 = 69;
            break;
         case 283:
            byte b238;
            b290 = b238 = 101;
            break;
         case 284:
            byte b237;
            b290 = b237 = 71;
            break;
         case 285:
            byte b236;
            b290 = b236 = 103;
            break;
         case 286:
            byte b235;
            b290 = b235 = 71;
            break;
         case 287:
            byte b234;
            b290 = b234 = 103;
            break;
         case 288:
            byte b233;
            b290 = b233 = 71;
            break;
         case 289:
            byte b232;
            b290 = b232 = 103;
            break;
         case 292:
            byte b231;
            b290 = b231 = 72;
            break;
         case 293:
            byte b230;
            b290 = b230 = 104;
            break;
         case 294:
            byte b229;
            b290 = b229 = 72;
            break;
         case 295:
            byte b228;
            b290 = b228 = 104;
            break;
         case 300:
            byte b227;
            b290 = b227 = 73;
            break;
         case 301:
            byte b226;
            b290 = b226 = 105;
            break;
         case 304:
            byte b225;
            b290 = b225 = 73;
            break;
         case 305:
            byte b224;
            b290 = b224 = 105;
            break;
         case 308:
            byte b223;
            b290 = b223 = 74;
            break;
         case 309:
            byte b222;
            b290 = b222 = 106;
            break;
         case 313:
            byte b221;
            b290 = b221 = 76;
            break;
         case 314:
            byte b220;
            b290 = b220 = 108;
            break;
         case 317:
            byte b219;
            b290 = b219 = 76;
            break;
         case 318:
            byte b218;
            b290 = b218 = 108;
            break;
         case 321:
            byte b217;
            b290 = b217 = 76;
            break;
         case 322:
            byte b216;
            b290 = b216 = 108;
            break;
         case 323:
            byte b215;
            b290 = b215 = 78;
            break;
         case 324:
            byte b214;
            b290 = b214 = 110;
            break;
         case 327:
            byte b213;
            b290 = b213 = 78;
            break;
         case 328:
            byte b212;
            b290 = b212 = 110;
            break;
         case 334:
            byte b211;
            b290 = b211 = 79;
            break;
         case 335:
            byte b210;
            b290 = b210 = 111;
            break;
         case 336:
            byte b209;
            b290 = b209 = 79;
            break;
         case 337:
            byte b208;
            b290 = b208 = 111;
            break;
         case 338:
            byte b207;
            b290 = b207 = 79;
            break;
         case 339:
            byte b206;
            b290 = b206 = 111;
            break;
         case 340:
            byte b205;
            b290 = b205 = 82;
            break;
         case 341:
            byte b204;
            b290 = b204 = 114;
            break;
         case 344:
            byte b203;
            b290 = b203 = 82;
            break;
         case 345:
            byte b202;
            b290 = b202 = 114;
            break;
         case 346:
            byte b201;
            b290 = b201 = 83;
            break;
         case 347:
            byte b200;
            b290 = b200 = 115;
            break;
         case 348:
            byte b199;
            b290 = b199 = 83;
            break;
         case 349:
            byte b198;
            b290 = b198 = 115;
            break;
         case 350:
            byte b197;
            b290 = b197 = 83;
            break;
         case 351:
            byte b196;
            b290 = b196 = 115;
            break;
         case 354:
            byte b195;
            b290 = b195 = 84;
            break;
         case 355:
            byte b194;
            b290 = b194 = 116;
            break;
         case 356:
            byte b193;
            b290 = b193 = 84;
            break;
         case 357:
            byte b192;
            b290 = b192 = 116;
            break;
         case 364:
            byte b191;
            b290 = b191 = 85;
            break;
         case 365:
            byte b190;
            b290 = b190 = 117;
            break;
         case 366:
            byte b189;
            b290 = b189 = 85;
            break;
         case 367:
            byte b188;
            b290 = b188 = 117;
            break;
         case 368:
            byte b187;
            b290 = b187 = 85;
            break;
         case 369:
            byte b186;
            b290 = b186 = 117;
            break;
         case 372:
            byte b185;
            b290 = b185 = 87;
            break;
         case 373:
            byte b184;
            b290 = b184 = 119;
            break;
         case 374:
            byte b183;
            b290 = b183 = 89;
            break;
         case 375:
            byte b182;
            b290 = b182 = 121;
            break;
         case 376:
            byte b181;
            b290 = b181 = 89;
            break;
         case 377:
            byte b180;
            b290 = b180 = 90;
            break;
         case 378:
            byte b179;
            b290 = b179 = 122;
            break;
         case 379:
            byte b178;
            b290 = b178 = 90;
            break;
         case 380:
            byte b177;
            b290 = b177 = 122;
            break;
         case 384:
            byte b176;
            b290 = b176 = 98;
            break;
         case 393:
            byte b175;
            b290 = b175 = 68;
            break;
         case 401:
            byte b174;
            b290 = b174 = 70;
            break;
         case 402:
            byte b173;
            b290 = b173 = 102;
            break;
         case 407:
            byte b172;
            b290 = b172 = 73;
            break;
         case 410:
            byte b171;
            b290 = b171 = 108;
            break;
         case 415:
            byte b170;
            b290 = b170 = 79;
            break;
         case 416:
            byte b169;
            b290 = b169 = 79;
            break;
         case 417:
            byte b168;
            b290 = b168 = 111;
            break;
         case 427:
            byte b167;
            b290 = b167 = 116;
            break;
         case 430:
            byte b166;
            b290 = b166 = 84;
            break;
         case 431:
            byte b165;
            b290 = b165 = 85;
            break;
         case 432:
            byte b164;
            b290 = b164 = 117;
            break;
         case 438:
            byte b163;
            b290 = b163 = 122;
            break;
         case 461:
            byte b162;
            b290 = b162 = 65;
            break;
         case 462:
            byte b161;
            b290 = b161 = 97;
            break;
         case 463:
            byte b160;
            b290 = b160 = 73;
            break;
         case 464:
            byte b159;
            b290 = b159 = 105;
            break;
         case 465:
            byte b158;
            b290 = b158 = 79;
            break;
         case 466:
            byte b157;
            b290 = b157 = 111;
            break;
         case 467:
            byte b156;
            b290 = b156 = 85;
            break;
         case 468:
            byte b155;
            b290 = b155 = 117;
            break;
         case 469:
            byte b154;
            b290 = b154 = 85;
            break;
         case 470:
            byte b153;
            b290 = b153 = 117;
            break;
         case 471:
            byte b152;
            b290 = b152 = 85;
            break;
         case 472:
            byte b151;
            b290 = b151 = 117;
            break;
         case 473:
            byte b150;
            b290 = b150 = 85;
            break;
         case 474:
            byte b149;
            b290 = b149 = 117;
            break;
         case 475:
            byte b148;
            b290 = b148 = 85;
            break;
         case 476:
            byte b147;
            b290 = b147 = 117;
            break;
         case 478:
            byte b146;
            b290 = b146 = 65;
            break;
         case 479:
            byte b145;
            b290 = b145 = 97;
            break;
         case 484:
            byte b144;
            b290 = b144 = 71;
            break;
         case 485:
            byte b143;
            b290 = b143 = 103;
            break;
         case 486:
            byte b142;
            b290 = b142 = 71;
            break;
         case 487:
            byte b141;
            b290 = b141 = 103;
            break;
         case 488:
            byte b140;
            b290 = b140 = 75;
            break;
         case 489:
            byte b139;
            b290 = b139 = 107;
            break;
         case 490:
            byte b138;
            b290 = b138 = 79;
            break;
         case 491:
            byte b137;
            b290 = b137 = 111;
            break;
         case 492:
            byte b136;
            b290 = b136 = 79;
            break;
         case 493:
            byte b135;
            b290 = b135 = 111;
            break;
         case 496:
            byte b134;
            b290 = b134 = 106;
            break;
         case 609:
            byte b133;
            b290 = b133 = 103;
            break;
         case 697:
            byte b132;
            b290 = b132 = 39;
            break;
         case 698:
            byte b131;
            b290 = b131 = 34;
            break;
         case 700:
            byte b130;
            b290 = b130 = 39;
            break;
         case 708:
            byte b129;
            b290 = b129 = 94;
            break;
         case 710:
            byte b128;
            b290 = b128 = 94;
            break;
         case 712:
            byte b127;
            b290 = b127 = 39;
            break;
         case 715:
            byte b126;
            b290 = b126 = 96;
            break;
         case 717:
            byte b125;
            b290 = b125 = 95;
            break;
         case 732:
            byte b124;
            b290 = b124 = 126;
            break;
         case 768:
            byte b123;
            b290 = b123 = 96;
            break;
         case 770:
            byte b122;
            b290 = b122 = 94;
            break;
         case 771:
            byte b121;
            b290 = b121 = 126;
            break;
         case 782:
            byte b120;
            b290 = b120 = 34;
            break;
         case 817:
            byte b119;
            b290 = b119 = 95;
            break;
         case 818:
            byte b118;
            b290 = b118 = 95;
            break;
         case 8192:
            byte b117;
            b290 = b117 = 32;
            break;
         case 8193:
            byte b116;
            b290 = b116 = 32;
            break;
         case 8194:
            byte b115;
            b290 = b115 = 32;
            break;
         case 8195:
            byte b114;
            b290 = b114 = 32;
            break;
         case 8196:
            byte b113;
            b290 = b113 = 32;
            break;
         case 8197:
            byte b112;
            b290 = b112 = 32;
            break;
         case 8198:
            byte b111;
            b290 = b111 = 32;
            break;
         case 8208:
            byte b110;
            b290 = b110 = 45;
            break;
         case 8209:
            byte b109;
            b290 = b109 = 45;
            break;
         case 8211:
            byte b108;
            b290 = b108 = 45;
            break;
         case 8212:
            byte b107;
            b290 = b107 = 45;
            break;
         case 8216:
            byte b106;
            b290 = b106 = 39;
            break;
         case 8217:
            byte b105;
            b290 = b105 = 39;
            break;
         case 8218:
            byte b104;
            b290 = b104 = 44;
            break;
         case 8220:
            byte b103;
            b290 = b103 = 34;
            break;
         case 8221:
            byte b102;
            b290 = b102 = 34;
            break;
         case 8222:
            byte b101;
            b290 = b101 = 34;
            break;
         case 8226:
            byte b100;
            b290 = b100 = 46;
            break;
         case 8230:
            byte b99;
            b290 = b99 = 46;
            break;
         case 8242:
            byte b98;
            b290 = b98 = 39;
            break;
         case 8245:
            byte b97;
            b290 = b97 = 96;
            break;
         case 8249:
            byte b96;
            b290 = b96 = 60;
            break;
         case 8250:
            byte b95;
            b290 = b95 = 62;
            break;
         case 8482:
            byte b94;
            b290 = b94 = 84;
            break;
         case 65281:
            byte b93;
            b290 = b93 = 33;
            break;
         case 65282:
            byte b92;
            b290 = b92 = 34;
            break;
         case 65283:
            byte b91;
            b290 = b91 = 35;
            break;
         case 65284:
            byte b90;
            b290 = b90 = 36;
            break;
         case 65285:
            byte b89;
            b290 = b89 = 37;
            break;
         case 65286:
            byte b88;
            b290 = b88 = 38;
            break;
         case 65287:
            byte b87;
            b290 = b87 = 39;
            break;
         case 65288:
            byte b86;
            b290 = b86 = 40;
            break;
         case 65289:
            byte b85;
            b290 = b85 = 41;
            break;
         case 65290:
            byte b84;
            b290 = b84 = 42;
            break;
         case 65291:
            byte b83;
            b290 = b83 = 43;
            break;
         case 65292:
            byte b82;
            b290 = b82 = 44;
            break;
         case 65293:
            byte b81;
            b290 = b81 = 45;
            break;
         case 65294:
            byte b80;
            b290 = b80 = 46;
            break;
         case 65295:
            byte b79;
            b290 = b79 = 47;
            break;
         case 65296:
            byte b78;
            b290 = b78 = 48;
            break;
         case 65297:
            byte b77;
            b290 = b77 = 49;
            break;
         case 65298:
            byte b76;
            b290 = b76 = 50;
            break;
         case 65299:
            byte b75;
            b290 = b75 = 51;
            break;
         case 65300:
            byte b74;
            b290 = b74 = 52;
            break;
         case 65301:
            byte b73;
            b290 = b73 = 53;
            break;
         case 65302:
            byte b72;
            b290 = b72 = 54;
            break;
         case 65303:
            byte b71;
            b290 = b71 = 55;
            break;
         case 65304:
            byte b70;
            b290 = b70 = 56;
            break;
         case 65305:
            byte b69;
            b290 = b69 = 57;
            break;
         case 65306:
            byte b68;
            b290 = b68 = 58;
            break;
         case 65307:
            byte b67;
            b290 = b67 = 59;
            break;
         case 65308:
            byte b66;
            b290 = b66 = 60;
            break;
         case 65309:
            byte b65;
            b290 = b65 = 61;
            break;
         case 65310:
            byte b64;
            b290 = b64 = 62;
            break;
         case 65312:
            byte b63;
            b290 = b63 = 64;
            break;
         case 65313:
            byte b62;
            b290 = b62 = 65;
            break;
         case 65314:
            byte b61;
            b290 = b61 = 66;
            break;
         case 65315:
            byte b60;
            b290 = b60 = 67;
            break;
         case 65316:
            byte b59;
            b290 = b59 = 68;
            break;
         case 65317:
            byte b58;
            b290 = b58 = 69;
            break;
         case 65318:
            byte b57;
            b290 = b57 = 70;
            break;
         case 65319:
            byte b56;
            b290 = b56 = 71;
            break;
         case 65320:
            byte b55;
            b290 = b55 = 72;
            break;
         case 65321:
            byte b54;
            b290 = b54 = 73;
            break;
         case 65322:
            byte b53;
            b290 = b53 = 74;
            break;
         case 65323:
            byte b52;
            b290 = b52 = 75;
            break;
         case 65324:
            byte b51;
            b290 = b51 = 76;
            break;
         case 65325:
            byte b50;
            b290 = b50 = 77;
            break;
         case 65326:
            byte b49;
            b290 = b49 = 78;
            break;
         case 65327:
            byte b48;
            b290 = b48 = 79;
            break;
         case 65328:
            byte b47;
            b290 = b47 = 80;
            break;
         case 65329:
            byte b46;
            b290 = b46 = 81;
            break;
         case 65330:
            byte b45;
            b290 = b45 = 82;
            break;
         case 65331:
            byte b44;
            b290 = b44 = 83;
            break;
         case 65332:
            byte b43;
            b290 = b43 = 84;
            break;
         case 65333:
            byte b42;
            b290 = b42 = 85;
            break;
         case 65334:
            byte b41;
            b290 = b41 = 86;
            break;
         case 65335:
            byte b40;
            b290 = b40 = 87;
            break;
         case 65336:
            byte b39;
            b290 = b39 = 88;
            break;
         case 65337:
            byte b38;
            b290 = b38 = 89;
            break;
         case 65338:
            byte b37;
            b290 = b37 = 90;
            break;
         case 65339:
            byte b36;
            b290 = b36 = 91;
            break;
         case 65340:
            byte b35;
            b290 = b35 = 92;
            break;
         case 65341:
            byte b34;
            b290 = b34 = 93;
            break;
         case 65342:
            byte b33;
            b290 = b33 = 94;
            break;
         case 65343:
            byte b32;
            b290 = b32 = 95;
            break;
         case 65344:
            byte b31;
            b290 = b31 = 96;
            break;
         case 65345:
            byte b30;
            b290 = b30 = 97;
            break;
         case 65346:
            byte b29;
            b290 = b29 = 98;
            break;
         case 65347:
            byte b28;
            b290 = b28 = 99;
            break;
         case 65348:
            byte b27;
            b290 = b27 = 100;
            break;
         case 65349:
            byte b26;
            b290 = b26 = 101;
            break;
         case 65350:
            byte b25;
            b290 = b25 = 102;
            break;
         case 65351:
            byte b24;
            b290 = b24 = 103;
            break;
         case 65352:
            byte b23;
            b290 = b23 = 104;
            break;
         case 65353:
            byte b22;
            b290 = b22 = 105;
            break;
         case 65354:
            byte b21;
            b290 = b21 = 106;
            break;
         case 65355:
            byte b20;
            b290 = b20 = 107;
            break;
         case 65356:
            byte b19;
            b290 = b19 = 108;
            break;
         case 65357:
            byte b18;
            b290 = b18 = 109;
            break;
         case 65358:
            byte b17;
            b290 = b17 = 110;
            break;
         case 65359:
            byte b16;
            b290 = b16 = 111;
            break;
         case 65360:
            byte b15;
            b290 = b15 = 112;
            break;
         case 65361:
            byte b14;
            b290 = b14 = 113;
            break;
         case 65362:
            byte b13;
            b290 = b13 = 114;
            break;
         case 65363:
            byte b12;
            b290 = b12 = 115;
            break;
         case 65364:
            byte b11;
            b290 = b11 = 116;
            break;
         case 65365:
            byte b10;
            b290 = b10 = 117;
            break;
         case 65366:
            byte b9;
            b290 = b9 = 118;
            break;
         case 65367:
            byte b8;
            b290 = b8 = 119;
            break;
         case 65368:
            byte b7;
            b290 = b7 = 120;
            break;
         case 65369:
            byte b6;
            b290 = b6 = 121;
            break;
         case 65370:
            byte b5;
            b290 = b5 = 122;
            break;
         case 65371:
            byte b4;
            b290 = b4 = 123;
            break;
         case 65372:
            byte b3;
            b290 = b3 = 124;
            break;
         case 65373:
            byte b2;
            b290 = b2 = 125;
            break;
         case 65374:
            byte b1;
            b290 = b1 = 126;
            break;
         default:
            byte b0;
            b290 = b0 = 63;
      }

      return (byte)b290;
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
      spr_u201D_.put(128, 128);
      spr_u201D_.put(129, 129);
      spr_u201D_.put(130, 130);
      spr_u201D_.put(131, 131);
      spr_u201D_.put(132, 132);
      spr_u201D_.put(133, 133);
      spr_u201D_.put(134, 134);
      spr_u201D_.put(135, 135);
      spr_u201D_.put(136, 136);
      spr_u201D_.put(137, 137);
      spr_u201D_.put(138, 138);
      spr_u201D_.put(139, 139);
      spr_u201D_.put(140, 140);
      spr_u201D_.put(141, 141);
      spr_u201D_.put(142, 142);
      spr_u201D_.put(143, 143);
      spr_u201D_.put(144, 144);
      spr_u201D_.put(145, 145);
      spr_u201D_.put(146, 146);
      spr_u201D_.put(147, 147);
      spr_u201D_.put(148, 148);
      spr_u201D_.put(149, 149);
      spr_u201D_.put(150, 150);
      spr_u201D_.put(151, 151);
      spr_u201D_.put(152, 152);
      spr_u201D_.put(153, 153);
      spr_u201D_.put(154, 154);
      spr_u201D_.put(155, 155);
      spr_u201D_.put(156, 156);
      spr_u201D_.put(157, 157);
      spr_u201D_.put(158, 158);
      spr_u201D_.put(159, 159);
      spr_u201D_.put(160, 160);
      spr_u201D_.put(161, 260);
      spr_u201D_.put(162, 312);
      spr_u201D_.put(163, 342);
      spr_u201D_.put(164, 164);
      spr_u201D_.put(165, 296);
      spr_u201D_.put(166, 315);
      spr_u201D_.put(167, 167);
      spr_u201D_.put(168, 168);
      spr_u201D_.put(169, 352);
      spr_u201D_.put(170, 274);
      spr_u201D_.put(171, 290);
      spr_u201D_.put(172, 358);
      spr_u201D_.put(173, 173);
      spr_u201D_.put(174, 381);
      spr_u201D_.put(175, 175);
      spr_u201D_.put(176, 176);
      spr_u201D_.put(177, 261);
      spr_u201D_.put(178, 731);
      spr_u201D_.put(179, 343);
      spr_u201D_.put(180, 180);
      spr_u201D_.put(181, 297);
      spr_u201D_.put(182, 316);
      spr_u201D_.put(183, 711);
      spr_u201D_.put(184, 184);
      spr_u201D_.put(185, 353);
      spr_u201D_.put(186, 275);
      spr_u201D_.put(187, 291);
      spr_u201D_.put(188, 359);
      spr_u201D_.put(189, 330);
      spr_u201D_.put(190, 382);
      spr_u201D_.put(191, 331);
      spr_u201D_.put(192, 256);
      spr_u201D_.put(193, 193);
      spr_u201D_.put(194, 194);
      spr_u201D_.put(195, 195);
      spr_u201D_.put(196, 196);
      spr_u201D_.put(197, 197);
      spr_u201D_.put(198, 198);
      spr_u201D_.put(199, 302);
      spr_u201D_.put(200, 268);
      spr_u201D_.put(201, 201);
      spr_u201D_.put(202, 280);
      spr_u201D_.put(203, 203);
      spr_u201D_.put(204, 278);
      spr_u201D_.put(205, 205);
      spr_u201D_.put(206, 206);
      spr_u201D_.put(207, 298);
      spr_u201D_.put(208, 272);
      spr_u201D_.put(209, 325);
      spr_u201D_.put(210, 332);
      spr_u201D_.put(211, 310);
      spr_u201D_.put(212, 212);
      spr_u201D_.put(213, 213);
      spr_u201D_.put(214, 214);
      spr_u201D_.put(215, 215);
      spr_u201D_.put(216, 216);
      spr_u201D_.put(217, 370);
      spr_u201D_.put(218, 218);
      spr_u201D_.put(219, 219);
      spr_u201D_.put(220, 220);
      spr_u201D_.put(221, 360);
      spr_u201D_.put(222, 362);
      spr_u201D_.put(223, 223);
      spr_u201D_.put(224, 257);
      spr_u201D_.put(225, 225);
      spr_u201D_.put(226, 226);
      spr_u201D_.put(227, 227);
      spr_u201D_.put(228, 228);
      spr_u201D_.put(229, 229);
      spr_u201D_.put(230, 230);
      spr_u201D_.put(231, 303);
      spr_u201D_.put(232, 269);
      spr_u201D_.put(233, 233);
      spr_u201D_.put(234, 281);
      spr_u201D_.put(235, 235);
      spr_u201D_.put(236, 279);
      spr_u201D_.put(237, 237);
      spr_u201D_.put(238, 238);
      spr_u201D_.put(239, 299);
      spr_u201D_.put(240, 273);
      spr_u201D_.put(241, 326);
      spr_u201D_.put(242, 333);
      spr_u201D_.put(243, 311);
      spr_u201D_.put(244, 244);
      spr_u201D_.put(245, 245);
      spr_u201D_.put(246, 246);
      spr_u201D_.put(247, 247);
      spr_u201D_.put(248, 248);
      spr_u201D_.put(249, 371);
      spr_u201D_.put(250, 250);
      spr_u201D_.put(251, 251);
      spr_u201D_.put(252, 252);
      spr_u201D_.put(253, 361);
      spr_u201D_.put(254, 363);
      spr_u201D_.put(255, 729);
      Iterator iterator = spr_u201D_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u2031_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }

   public sprcfda() {
      super(28594);
   }
}
