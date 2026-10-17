package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprqdda extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u2031_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u201D_.containsKey(i)) {
         return spr_u201D_.get(i).byteValue();
      }

      short short27;
      switch (i) {
         case 164:
            short27 = 15;


            int b354 = 15;
            break;
         case 165:
            byte b353;
            short27 = b353 = 89;
            break;
         case 166:
            short short26;
            short27 = short26 = 179;
            break;
         case 167:
            byte b352;
            short27 = b352 = 21;
            break;
         case 168:
            byte b351;
            short27 = b351 = 34;
            break;
         case 169:
            byte b350;
            short27 = b350 = 99;
            break;
         case 173:
            byte b349;
            short27 = b349 = 95;
            break;
         case 174:
            byte b348;
            short27 = b348 = 114;
            break;
         case 175:
            byte b347;
            short27 = b347 = 22;
            break;
         case 179:
            byte b346;
            short27 = b346 = 51;
            break;
         case 180:
            byte b345;
            short27 = b345 = 47;
            break;
         case 182:
            byte b344;
            short27 = b344 = 20;
            break;
         case 184:
            byte b343;
            short27 = b343 = 44;
            break;
         case 185:
            byte b342;
            short27 = b342 = 49;
            break;
         case 190:
            byte b341;
            short27 = b341 = 51;
            break;
         case 196:
            byte b340;
            short27 = b340 = 65;
            break;
         case 197:
            byte b339;
            short27 = b339 = 65;
            break;
         case 198:
            byte b338;
            short27 = b338 = 65;
            break;
         case 203:
            byte b337;
            short27 = b337 = 69;
            break;
         case 206:
            byte b336;
            short27 = b336 = 73;
            break;
         case 207:
            byte b335;
            short27 = b335 = 73;
            break;
         case 208:
            byte b334;
            short27 = b334 = 68;
            break;
         case 214:
            byte b333;
            short27 = b333 = 79;
            break;
         case 215:
            byte b332;
            short27 = b332 = 88;
            break;
         case 216:
            byte b331;
            short27 = b331 = 79;
            break;
         case 219:
            byte b330;
            short27 = b330 = 85;
            break;
         case 221:
            byte b329;
            short27 = b329 = 89;
            break;
         case 222:
            byte b328;
            short27 = b328 = 84;
            break;
         case 228:
            byte b327;
            short27 = b327 = 97;
            break;
         case 229:
            byte b326;
            short27 = b326 = 97;
            break;
         case 230:
            byte b325;
            short27 = b325 = 97;
            break;
         case 235:
            byte b324;
            short27 = b324 = 101;
            break;
         case 238:
            byte b323;
            short27 = b323 = 105;
            break;
         case 239:
            byte b322;
            short27 = b322 = 105;
            break;
         case 240:
            byte b321;
            short27 = b321 = 100;
            break;
         case 246:
            byte b320;
            short27 = b320 = 111;
            break;
         case 248:
            byte b319;
            short27 = b319 = 111;
            break;
         case 251:
            byte b318;
            short27 = b318 = 117;
            break;
         case 253:
            byte b317;
            short27 = b317 = 121;
            break;
         case 254:
            byte b316;
            short27 = b316 = 116;
            break;
         case 255:
            byte b315;
            short27 = b315 = 121;
            break;
         case 256:
            byte b314;
            short27 = b314 = 65;
            break;
         case 257:
            byte b313;
            short27 = b313 = 97;
            break;
         case 258:
            byte b312;
            short27 = b312 = 65;
            break;
         case 259:
            byte b311;
            short27 = b311 = 97;
            break;
         case 260:
            byte b310;
            short27 = b310 = 65;
            break;
         case 261:
            byte b309;
            short27 = b309 = 97;
            break;
         case 262:
            byte b308;
            short27 = b308 = 67;
            break;
         case 263:
            byte b307;
            short27 = b307 = 99;
            break;
         case 264:
            byte b306;
            short27 = b306 = 67;
            break;
         case 265:
            byte b305;
            short27 = b305 = 99;
            break;
         case 266:
            byte b304;
            short27 = b304 = 67;
            break;
         case 267:
            byte b303;
            short27 = b303 = 99;
            break;
         case 268:
            byte b302;
            short27 = b302 = 67;
            break;
         case 269:
            byte b301;
            short27 = b301 = 99;
            break;
         case 270:
            byte b300;
            short27 = b300 = 68;
            break;
         case 271:
            byte b299;
            short27 = b299 = 100;
            break;
         case 272:
            byte b298;
            short27 = b298 = 68;
            break;
         case 273:
            byte b297;
            short27 = b297 = 100;
            break;
         case 274:
            byte b296;
            short27 = b296 = 69;
            break;
         case 275:
            byte b295;
            short27 = b295 = 101;
            break;
         case 276:
            byte b294;
            short27 = b294 = 69;
            break;
         case 277:
            byte b293;
            short27 = b293 = 101;
            break;
         case 278:
            byte b292;
            short27 = b292 = 69;
            break;
         case 279:
            byte b291;
            short27 = b291 = 101;
            break;
         case 280:
            byte b290;
            short27 = b290 = 69;
            break;
         case 281:
            byte b289;
            short27 = b289 = 101;
            break;
         case 282:
            byte b288;
            short27 = b288 = 69;
            break;
         case 283:
            byte b287;
            short27 = b287 = 101;
            break;
         case 284:
            byte b286;
            short27 = b286 = 71;
            break;
         case 285:
            byte b285;
            short27 = b285 = 103;
            break;
         case 286:
            byte b284;
            short27 = b284 = 71;
            break;
         case 287:
            byte b283;
            short27 = b283 = 103;
            break;
         case 288:
            byte b282;
            short27 = b282 = 71;
            break;
         case 289:
            byte b281;
            short27 = b281 = 103;
            break;
         case 290:
            byte b280;
            short27 = b280 = 71;
            break;
         case 291:
            byte b279;
            short27 = b279 = 103;
            break;
         case 292:
            byte b278;
            short27 = b278 = 72;
            break;
         case 293:
            byte b277;
            short27 = b277 = 104;
            break;
         case 294:
            byte b276;
            short27 = b276 = 72;
            break;
         case 295:
            byte b275;
            short27 = b275 = 104;
            break;
         case 296:
            byte b274;
            short27 = b274 = 73;
            break;
         case 297:
            byte b273;
            short27 = b273 = 105;
            break;
         case 298:
            byte b272;
            short27 = b272 = 73;
            break;
         case 299:
            byte b271;
            short27 = b271 = 105;
            break;
         case 300:
            byte b270;
            short27 = b270 = 73;
            break;
         case 301:
            byte b269;
            short27 = b269 = 105;
            break;
         case 302:
            byte b268;
            short27 = b268 = 73;
            break;
         case 303:
            byte b267;
            short27 = b267 = 105;
            break;
         case 304:
            byte b266;
            short27 = b266 = 73;
            break;
         case 305:
            byte b265;
            short27 = b265 = 105;
            break;
         case 308:
            byte b264;
            short27 = b264 = 74;
            break;
         case 309:
            byte b263;
            short27 = b263 = 106;
            break;
         case 310:
            byte b262;
            short27 = b262 = 75;
            break;
         case 311:
            byte b261;
            short27 = b261 = 107;
            break;
         case 313:
            byte b260;
            short27 = b260 = 76;
            break;
         case 314:
            byte b259;
            short27 = b259 = 108;
            break;
         case 315:
            byte b258;
            short27 = b258 = 76;
            break;
         case 316:
            byte b257;
            short27 = b257 = 108;
            break;
         case 317:
            byte b256;
            short27 = b256 = 76;
            break;
         case 318:
            byte b255;
            short27 = b255 = 108;
            break;
         case 321:
            byte b254;
            short27 = b254 = 76;
            break;
         case 322:
            byte b253;
            short27 = b253 = 108;
            break;
         case 323:
            byte b252;
            short27 = b252 = 78;
            break;
         case 324:
            byte b251;
            short27 = b251 = 110;
            break;
         case 325:
            byte b250;
            short27 = b250 = 78;
            break;
         case 326:
            byte b249;
            short27 = b249 = 110;
            break;
         case 327:
            byte b248;
            short27 = b248 = 78;
            break;
         case 328:
            byte b247;
            short27 = b247 = 110;
            break;
         case 332:
            byte b246;
            short27 = b246 = 79;
            break;
         case 333:
            byte b245;
            short27 = b245 = 111;
            break;
         case 334:
            byte b244;
            short27 = b244 = 79;
            break;
         case 335:
            byte b243;
            short27 = b243 = 111;
            break;
         case 336:
            byte b242;
            short27 = b242 = 79;
            break;
         case 337:
            byte b241;
            short27 = b241 = 111;
            break;
         case 338:
            byte b240;
            short27 = b240 = 79;
            break;
         case 339:
            byte b239;
            short27 = b239 = 111;
            break;
         case 340:
            byte b238;
            short27 = b238 = 82;
            break;
         case 341:
            byte b237;
            short27 = b237 = 114;
            break;
         case 342:
            byte b236;
            short27 = b236 = 82;
            break;
         case 343:
            byte b235;
            short27 = b235 = 114;
            break;
         case 344:
            byte b234;
            short27 = b234 = 82;
            break;
         case 345:
            byte b233;
            short27 = b233 = 114;
            break;
         case 346:
            byte b232;
            short27 = b232 = 83;
            break;
         case 347:
            byte b231;
            short27 = b231 = 115;
            break;
         case 348:
            byte b230;
            short27 = b230 = 83;
            break;
         case 349:
            byte b229;
            short27 = b229 = 115;
            break;
         case 350:
            byte b228;
            short27 = b228 = 83;
            break;
         case 351:
            byte b227;
            short27 = b227 = 115;
            break;
         case 352:
            byte b226;
            short27 = b226 = 92;
            break;
         case 353:
            byte b225;
            short27 = b225 = 124;
            break;
         case 354:
            byte b224;
            short27 = b224 = 84;
            break;
         case 355:
            byte b223;
            short27 = b223 = 116;
            break;
         case 356:
            byte b222;
            short27 = b222 = 84;
            break;
         case 357:
            byte b221;
            short27 = b221 = 116;
            break;
         case 358:
            byte b220;
            short27 = b220 = 84;
            break;
         case 359:
            byte b219;
            short27 = b219 = 116;
            break;
         case 360:
            byte b218;
            short27 = b218 = 85;
            break;
         case 361:
            byte b217;
            short27 = b217 = 117;
            break;
         case 362:
            byte b216;
            short27 = b216 = 85;
            break;
         case 363:
            byte b215;
            short27 = b215 = 117;
            break;
         case 364:
            byte b214;
            short27 = b214 = 85;
            break;
         case 365:
            byte b213;
            short27 = b213 = 117;
            break;
         case 366:
            byte b212;
            short27 = b212 = 85;
            break;
         case 367:
            byte b211;
            short27 = b211 = 117;
            break;
         case 368:
            byte b210;
            short27 = b210 = 85;
            break;
         case 369:
            byte b209;
            short27 = b209 = 117;
            break;
         case 370:
            byte b208;
            short27 = b208 = 85;
            break;
         case 371:
            byte b207;
            short27 = b207 = 117;
            break;
         case 372:
            byte b206;
            short27 = b206 = 87;
            break;
         case 373:
            byte b205;
            short27 = b205 = 119;
            break;
         case 374:
            byte b204;
            short27 = b204 = 89;
            break;
         case 375:
            byte b203;
            short27 = b203 = 121;
            break;
         case 376:
            byte b202;
            short27 = b202 = 89;
            break;
         case 377:
            byte b201;
            short27 = b201 = 90;
            break;
         case 378:
            byte b200;
            short27 = b200 = 122;
            break;
         case 379:
            byte b199;
            short27 = b199 = 90;
            break;
         case 380:
            byte b198;
            short27 = b198 = 122;
            break;
         case 381:
            byte b197;
            short27 = b197 = 90;
            break;
         case 382:
            byte b196;
            short27 = b196 = 122;
            break;
         case 384:
            byte b195;
            short27 = b195 = 98;
            break;
         case 393:
            byte b194;
            short27 = b194 = 68;
            break;
         case 401:
            byte b193;
            short27 = b193 = 70;
            break;
         case 402:
            byte b192;
            short27 = b192 = 102;
            break;
         case 407:
            byte b191;
            short27 = b191 = 73;
            break;
         case 410:
            byte b190;
            short27 = b190 = 108;
            break;
         case 415:
            byte b189;
            short27 = b189 = 79;
            break;
         case 416:
            byte b188;
            short27 = b188 = 79;
            break;
         case 417:
            byte b187;
            short27 = b187 = 111;
            break;
         case 425:
            short short25;
            short27 = short25 = 228;
            break;
         case 427:
            byte b186;
            short27 = b186 = 116;
            break;
         case 430:
            byte b185;
            short27 = b185 = 84;
            break;
         case 431:
            byte b184;
            short27 = b184 = 85;
            break;
         case 432:
            byte b183;
            short27 = b183 = 117;
            break;
         case 438:
            byte b182;
            short27 = b182 = 122;
            break;
         case 448:
            byte b181;
            short27 = b181 = 124;
            break;
         case 451:
            byte b180;
            short27 = b180 = 33;
            break;
         case 461:
            byte b179;
            short27 = b179 = 65;
            break;
         case 462:
            byte b178;
            short27 = b178 = 97;
            break;
         case 463:
            byte b177;
            short27 = b177 = 73;
            break;
         case 464:
            byte b176;
            short27 = b176 = 105;
            break;
         case 465:
            byte b175;
            short27 = b175 = 79;
            break;
         case 466:
            byte b174;
            short27 = b174 = 111;
            break;
         case 467:
            byte b173;
            short27 = b173 = 85;
            break;
         case 468:
            byte b172;
            short27 = b172 = 117;
            break;
         case 469:
            byte b171;
            short27 = b171 = 85;
            break;
         case 470:
            byte b170;
            short27 = b170 = 117;
            break;
         case 471:
            byte b169;
            short27 = b169 = 85;
            break;
         case 472:
            byte b168;
            short27 = b168 = 117;
            break;
         case 473:
            byte b167;
            short27 = b167 = 85;
            break;
         case 474:
            byte b166;
            short27 = b166 = 117;
            break;
         case 475:
            byte b165;
            short27 = b165 = 85;
            break;
         case 476:
            byte b164;
            short27 = b164 = 117;
            break;
         case 478:
            byte b163;
            short27 = b163 = 65;
            break;
         case 479:
            byte b162;
            short27 = b162 = 97;
            break;
         case 484:
            byte b161;
            short27 = b161 = 71;
            break;
         case 485:
            byte b160;
            short27 = b160 = 103;
            break;
         case 486:
            byte b159;
            short27 = b159 = 71;
            break;
         case 487:
            byte b158;
            short27 = b158 = 103;
            break;
         case 488:
            byte b157;
            short27 = b157 = 75;
            break;
         case 489:
            byte b156;
            short27 = b156 = 107;
            break;
         case 490:
            byte b155;
            short27 = b155 = 79;
            break;
         case 491:
            byte b154;
            short27 = b154 = 111;
            break;
         case 492:
            byte b153;
            short27 = b153 = 79;
            break;
         case 493:
            byte b152;
            short27 = b152 = 111;
            break;
         case 496:
            byte b151;
            short27 = b151 = 106;
            break;
         case 609:
            byte b150;
            short27 = b150 = 103;
            break;
         case 632:
            byte b149;
            short27 = b149 = 102;
            break;
         case 697:
            byte b148;
            short27 = b148 = 39;
            break;
         case 698:
            byte b147;
            short27 = b147 = 34;
            break;
         case 700:
            byte b146;
            short27 = b146 = 39;
            break;
         case 708:
            byte b145;
            short27 = b145 = 94;
            break;
         case 710:
            byte b144;
            short27 = b144 = 94;
            break;
         case 712:
            byte b143;
            short27 = b143 = 39;
            break;
         case 713:
            byte b142;
            short27 = b142 = 22;
            break;
         case 714:
            byte b141;
            short27 = b141 = 47;
            break;
         case 715:
            byte b140;
            short27 = b140 = 96;
            break;
         case 717:
            byte b139;
            short27 = b139 = 95;
            break;
         case 730:
            short short24;
            short27 = short24 = 248;
            break;
         case 732:
            byte b138;
            short27 = b138 = 126;
            break;
         case 768:
            byte b137;
            short27 = b137 = 96;
            break;
         case 769:
            byte b136;
            short27 = b136 = 47;
            break;
         case 770:
            byte b135;
            short27 = b135 = 94;
            break;
         case 771:
            byte b134;
            short27 = b134 = 126;
            break;
         case 772:
            byte b133;
            short27 = b133 = 22;
            break;
         case 773:
            byte b132;
            short27 = b132 = 22;
            break;
         case 776:
            byte b131;
            short27 = b131 = 34;
            break;
         case 778:
            short short23;
            short27 = short23 = 248;
            break;
         case 782:
            byte b130;
            short27 = b130 = 34;
            break;
         case 807:
            byte b129;
            short27 = b129 = 44;
            break;
         case 817:
            byte b128;
            short27 = b128 = 95;
            break;
         case 818:
            byte b127;
            short27 = b127 = 95;
            break;
         case 894:
            byte b126;
            short27 = b126 = 59;
            break;
         case 913:
            short short22;
            short27 = short22 = 224;
            break;
         case 916:
            short short21;
            short27 = short21 = 235;
            break;
         case 917:
            short short20;
            short27 = short20 = 238;
            break;
         case 928:
            short short19;
            short27 = short19 = 227;
            break;
         case 932:
            short short18;
            short27 = short18 = 231;
            break;
         case 946:
            short short17;
            short27 = short17 = 225;
            break;
         case 956:
            short short16;
            short27 = short16 = 230;
            break;
         case 1211:
            byte b125;
            short27 = b125 = 104;
            break;
         case 1417:
            byte b124;
            short27 = b124 = 58;
            break;
         case 1642:
            byte b123;
            short27 = b123 = 37;
            break;
         case 8192:
            byte b122;
            short27 = b122 = 32;
            break;
         case 8193:
            byte b121;
            short27 = b121 = 32;
            break;
         case 8194:
            byte b120;
            short27 = b120 = 32;
            break;
         case 8195:
            byte b119;
            short27 = b119 = 32;
            break;
         case 8196:
            byte b118;
            short27 = b118 = 32;
            break;
         case 8197:
            byte b117;
            short27 = b117 = 32;
            break;
         case 8198:
            byte b116;
            short27 = b116 = 32;
            break;
         case 8208:
            byte b115;
            short27 = b115 = 95;
            break;
         case 8209:
            byte b114;
            short27 = b114 = 95;
            break;
         case 8211:
            byte b113;
            short27 = b113 = 95;
            break;
         case 8212:
            byte b112;
            short27 = b112 = 95;
            break;
         case 8215:
            byte b111;
            short27 = b111 = 95;
            break;
         case 8216:
            byte b110;
            short27 = b110 = 39;
            break;
         case 8217:
            byte b109;
            short27 = b109 = 39;
            break;
         case 8218:
            byte b108;
            short27 = b108 = 44;
            break;
         case 8220:
            byte b107;
            short27 = b107 = 34;
            break;
         case 8221:
            byte b106;
            short27 = b106 = 34;
            break;
         case 8222:
            byte b105;
            short27 = b105 = 34;
            break;
         case 8224:
            short short15;
            short27 = short15 = 197;
            break;
         case 8225:
            short short14;
            short27 = short14 = 216;
            break;
         case 8226:
            byte b104;
            short27 = b104 = 7;
            break;
         case 8228:
            byte b103;
            short27 = b103 = 7;
            break;
         case 8230:
            byte b102;
            short27 = b102 = 46;
            break;
         case 8240:
            byte b101;
            short27 = b101 = 37;
            break;
         case 8242:
            byte b100;
            short27 = b100 = 39;
            break;
         case 8245:
            byte b99;
            short27 = b99 = 96;
            break;
         case 8249:
            byte b98;
            short27 = b98 = 60;
            break;
         case 8250:
            byte b97;
            short27 = b97 = 62;
            break;
         case 8252:
            byte b96;
            short27 = b96 = 19;
            break;
         case 8260:
            byte b95;
            short27 = b95 = 47;
            break;
         case 8304:
            byte b94;
            short27 = b94 = 48;
            break;
         case 8308:
            byte b93;
            short27 = b93 = 52;
            break;
         case 8309:
            byte b92;
            short27 = b92 = 53;
            break;
         case 8310:
            byte b91;
            short27 = b91 = 54;
            break;
         case 8311:
            byte b90;
            short27 = b90 = 55;
            break;
         case 8312:
            byte b89;
            short27 = b89 = 56;
            break;
         case 8320:
            byte b88;
            short27 = b88 = 48;
            break;
         case 8321:
            byte b87;
            short27 = b87 = 49;
            break;
         case 8322:
            short short13;
            short27 = short13 = 253;
            break;
         case 8323:
            byte b86;
            short27 = b86 = 51;
            break;
         case 8324:
            byte b85;
            short27 = b85 = 52;
            break;
         case 8325:
            byte b84;
            short27 = b84 = 53;
            break;
         case 8326:
            byte b83;
            short27 = b83 = 54;
            break;
         case 8327:
            byte b82;
            short27 = b82 = 55;
            break;
         case 8328:
            byte b81;
            short27 = b81 = 56;
            break;
         case 8329:
            byte b80;
            short27 = b80 = 57;
            break;
         case 8356:
            short short12;
            short27 = short12 = 156;
            break;
         case 8413:
            byte b79;
            short27 = b79 = 79;
            break;
         case 8450:
            byte b78;
            short27 = b78 = 67;
            break;
         case 8455:
            byte b77;
            short27 = b77 = 69;
            break;
         case 8458:
            byte b76;
            short27 = b76 = 103;
            break;
         case 8459:
            byte b75;
            short27 = b75 = 72;
            break;
         case 8460:
            byte b74;
            short27 = b74 = 72;
            break;
         case 8461:
            byte b73;
            short27 = b73 = 72;
            break;
         case 8462:
            byte b72;
            short27 = b72 = 104;
            break;
         case 8464:
            byte b71;
            short27 = b71 = 73;
            break;
         case 8465:
            byte b70;
            short27 = b70 = 73;
            break;
         case 8466:
            byte b69;
            short27 = b69 = 76;
            break;
         case 8467:
            byte b68;
            short27 = b68 = 108;
            break;
         case 8469:
            byte b67;
            short27 = b67 = 78;
            break;
         case 8472:
            byte b66;
            short27 = b66 = 112;
            break;
         case 8473:
            byte b65;
            short27 = b65 = 80;
            break;
         case 8474:
            byte b64;
            short27 = b64 = 81;
            break;
         case 8475:
            byte b63;
            short27 = b63 = 82;
            break;
         case 8476:
            byte b62;
            short27 = b62 = 82;
            break;
         case 8477:
            byte b61;
            short27 = b61 = 82;
            break;
         case 8482:
            byte b60;
            short27 = b60 = 116;
            break;
         case 8484:
            byte b59;
            short27 = b59 = 90;
            break;
         case 8486:
            short short11;
            short27 = short11 = 234;
            break;
         case 8488:
            byte b58;
            short27 = b58 = 90;
            break;
         case 8490:
            byte b57;
            short27 = b57 = 75;
            break;
         case 8491:
            byte b56;
            short27 = b56 = 65;
            break;
         case 8492:
            byte b55;
            short27 = b55 = 66;
            break;
         case 8493:
            byte b54;
            short27 = b54 = 67;
            break;
         case 8494:
            byte b53;
            short27 = b53 = 101;
            break;
         case 8495:
            byte b52;
            short27 = b52 = 101;
            break;
         case 8496:
            byte b51;
            short27 = b51 = 69;
            break;
         case 8497:
            byte b50;
            short27 = b50 = 70;
            break;
         case 8499:
            byte b49;
            short27 = b49 = 77;
            break;
         case 8500:
            byte b48;
            short27 = b48 = 111;
            break;
         case 8592:
            byte b47;
            short27 = b47 = 27;
            break;
         case 8593:
            byte b46;
            short27 = b46 = 24;
            break;
         case 8594:
            byte b45;
            short27 = b45 = 26;
            break;
         case 8595:
            byte b44;
            short27 = b44 = 25;
            break;
         case 8596:
            byte b43;
            short27 = b43 = 29;
            break;
         case 8597:
            byte b42;
            short27 = b42 = 18;
            break;
         case 8616:
            byte b41;
            short27 = b41 = 23;
            break;
         case 8709:
            byte b40;
            short27 = b40 = 79;
            break;
         case 8721:
            short short10;
            short27 = short10 = 228;
            break;
         case 8722:
            byte b39;
            short27 = b39 = 95;
            break;
         case 8723:
            short short9;
            short27 = short9 = 241;
            break;
         case 8725:
            byte b38;
            short27 = b38 = 47;
            break;
         case 8726:
            byte b37;
            short27 = b37 = 92;
            break;
         case 8727:
            byte b36;
            short27 = b36 = 42;
            break;
         case 8728:
            short short8;
            short27 = short8 = 248;
            break;
         case 8735:
            byte b35;
            short27 = b35 = 28;
            break;
         case 8739:
            byte b34;
            short27 = b34 = 124;
            break;
         case 8758:
            byte b33;
            short27 = b33 = 58;
            break;
         case 8764:
            byte b32;
            short27 = b32 = 126;
            break;
         case 8810:
            short short7;
            short27 = short7 = 174;
            break;
         case 8811:
            short short6;
            short27 = short6 = 175;
            break;
         case 8901:
            byte b31;
            short27 = b31 = 7;
            break;
         case 8962:
            byte b30;
            short27 = b30 = 127;
            break;
         case 8963:
            byte b29;
            short27 = b29 = 94;
            break;
         case 8976:
            short short5;
            short27 = short5 = 170;
            break;
         case 9001:
            byte b28;
            short27 = b28 = 60;
            break;
         case 9002:
            byte b27;
            short27 = b27 = 62;
            break;
         case 9644:
            byte b26;
            short27 = b26 = 22;
            break;
         case 9650:
            byte b25;
            short27 = b25 = 30;
            break;
         case 9658:
            byte b24;
            short27 = b24 = 16;
            break;
         case 9660:
            byte b23;
            short27 = b23 = 31;
            break;
         case 9668:
            byte b22;
            short27 = b22 = 17;
            break;
         case 9675:
            byte b21;
            short27 = b21 = 9;
            break;
         case 9688:
            byte b20;
            short27 = b20 = 8;
            break;
         case 9689:
            byte b19;
            short27 = b19 = 10;
            break;
         case 9786:
            byte b18;
            short27 = b18 = 1;
            break;
         case 9787:
            byte b17;
            short27 = b17 = 2;
            break;
         case 9788:
            byte b16;
            short27 = b16 = 15;
            break;
         case 9792:
            byte b15;
            short27 = b15 = 12;
            break;
         case 9794:
            byte b14;
            short27 = b14 = 11;
            break;
         case 9824:
            byte b13;
            short27 = b13 = 6;
            break;
         case 9827:
            byte b12;
            short27 = b12 = 5;
            break;
         case 9829:
            byte b11;
            short27 = b11 = 3;
            break;
         case 9830:
            byte b10;
            short27 = b10 = 4;
            break;
         case 9834:
            byte b9;
            short27 = b9 = 13;
            break;
         case 9835:
            byte b8;
            short27 = b8 = 14;
            break;
         case 10003:
            short short4;
            short27 = short4 = 251;
            break;
         case 10072:
            short short3;
            short27 = short3 = 179;
            break;
         case 12288:
            byte b7;
            short27 = b7 = 32;
            break;
         case 12295:
            byte b6;
            short27 = b6 = 79;
            break;
         case 12296:
            byte b5;
            short27 = b5 = 60;
            break;
         case 12297:
            byte b4;
            short27 = b4 = 62;
            break;
         case 12298:
            short short2;
            short27 = short2 = 174;
            break;
         case 12299:
            short short1;
            short27 = short1 = 175;
            break;
         case 12314:
            byte b3;
            short27 = b3 = 91;
            break;
         case 12315:
            byte b2;
            short27 = b2 = 93;
            break;
         case 12539:
            byte b1;
            short27 = b1 = 7;
            break;
         default:
            byte b0;
            short27 = b0 = 63;
      }

      return (byte)short27;
   }

   public sprqdda() {
      super(860);
   }

   static {
      spr_u2031_.put(0, 0);
      spr_u2031_.put(1, 1);
      spr_u2031_.put(2, 2);
      spr_u2031_.put(3, 3);
      spr_u2031_.put(4, 4);
      spr_u2031_.put(5, 5);
      spr_u2031_.put(6, 6);
      spr_u2031_.put(7, 7);
      spr_u2031_.put(8, 8);
      spr_u2031_.put(9, 9);
      spr_u2031_.put(10, 10);
      spr_u2031_.put(11, 11);
      spr_u2031_.put(12, 12);
      spr_u2031_.put(13, 13);
      spr_u2031_.put(14, 14);
      spr_u2031_.put(15, 15);
      spr_u2031_.put(16, 16);
      spr_u2031_.put(17, 17);
      spr_u2031_.put(18, 18);
      spr_u2031_.put(19, 19);
      spr_u2031_.put(20, 20);
      spr_u2031_.put(21, 21);
      spr_u2031_.put(22, 22);
      spr_u2031_.put(23, 23);
      spr_u2031_.put(24, 24);
      spr_u2031_.put(25, 25);
      spr_u2031_.put(26, 26);
      spr_u2031_.put(27, 27);
      spr_u2031_.put(28, 28);
      spr_u2031_.put(29, 29);
      spr_u2031_.put(30, 30);
      spr_u2031_.put(31, 31);
      spr_u2031_.put(32, 32);
      spr_u2031_.put(33, 33);
      spr_u2031_.put(34, 34);
      spr_u2031_.put(35, 35);
      spr_u2031_.put(36, 36);
      spr_u2031_.put(37, 37);
      spr_u2031_.put(38, 38);
      spr_u2031_.put(39, 39);
      spr_u2031_.put(40, 40);
      spr_u2031_.put(41, 41);
      spr_u2031_.put(42, 42);
      spr_u2031_.put(43, 43);
      spr_u2031_.put(44, 44);
      spr_u2031_.put(45, 45);
      spr_u2031_.put(46, 46);
      spr_u2031_.put(47, 47);
      spr_u2031_.put(48, 48);
      spr_u2031_.put(49, 49);
      spr_u2031_.put(50, 50);
      spr_u2031_.put(51, 51);
      spr_u2031_.put(52, 52);
      spr_u2031_.put(53, 53);
      spr_u2031_.put(54, 54);
      spr_u2031_.put(55, 55);
      spr_u2031_.put(56, 56);
      spr_u2031_.put(57, 57);
      spr_u2031_.put(58, 58);
      spr_u2031_.put(59, 59);
      spr_u2031_.put(60, 60);
      spr_u2031_.put(61, 61);
      spr_u2031_.put(62, 62);
      spr_u2031_.put(63, 63);
      spr_u2031_.put(64, 64);
      spr_u2031_.put(65, 65);
      spr_u2031_.put(66, 66);
      spr_u2031_.put(67, 67);
      spr_u2031_.put(68, 68);
      spr_u2031_.put(69, 69);
      spr_u2031_.put(70, 70);
      spr_u2031_.put(71, 71);
      spr_u2031_.put(72, 72);
      spr_u2031_.put(73, 73);
      spr_u2031_.put(74, 74);
      spr_u2031_.put(75, 75);
      spr_u2031_.put(76, 76);
      spr_u2031_.put(77, 77);
      spr_u2031_.put(78, 78);
      spr_u2031_.put(79, 79);
      spr_u2031_.put(80, 80);
      spr_u2031_.put(81, 81);
      spr_u2031_.put(82, 82);
      spr_u2031_.put(83, 83);
      spr_u2031_.put(84, 84);
      spr_u2031_.put(85, 85);
      spr_u2031_.put(86, 86);
      spr_u2031_.put(87, 87);
      spr_u2031_.put(88, 88);
      spr_u2031_.put(89, 89);
      spr_u2031_.put(90, 90);
      spr_u2031_.put(91, 91);
      spr_u2031_.put(92, 92);
      spr_u2031_.put(93, 93);
      spr_u2031_.put(94, 94);
      spr_u2031_.put(95, 95);
      spr_u2031_.put(96, 96);
      spr_u2031_.put(97, 97);
      spr_u2031_.put(98, 98);
      spr_u2031_.put(99, 99);
      spr_u2031_.put(100, 100);
      spr_u2031_.put(101, 101);
      spr_u2031_.put(102, 102);
      spr_u2031_.put(103, 103);
      spr_u2031_.put(104, 104);
      spr_u2031_.put(105, 105);
      spr_u2031_.put(106, 106);
      spr_u2031_.put(107, 107);
      spr_u2031_.put(108, 108);
      spr_u2031_.put(109, 109);
      spr_u2031_.put(110, 110);
      spr_u2031_.put(111, 111);
      spr_u2031_.put(112, 112);
      spr_u2031_.put(113, 113);
      spr_u2031_.put(114, 114);
      spr_u2031_.put(115, 115);
      spr_u2031_.put(116, 116);
      spr_u2031_.put(117, 117);
      spr_u2031_.put(118, 118);
      spr_u2031_.put(119, 119);
      spr_u2031_.put(120, 120);
      spr_u2031_.put(121, 121);
      spr_u2031_.put(122, 122);
      spr_u2031_.put(123, 123);
      spr_u2031_.put(124, 124);
      spr_u2031_.put(125, 125);
      spr_u2031_.put(126, 126);
      spr_u2031_.put(127, 127);
      spr_u2031_.put(128, 199);
      spr_u2031_.put(129, 252);
      spr_u2031_.put(130, 233);
      spr_u2031_.put(131, 226);
      spr_u2031_.put(132, 227);
      spr_u2031_.put(133, 224);
      spr_u2031_.put(134, 193);
      spr_u2031_.put(135, 231);
      spr_u2031_.put(136, 234);
      spr_u2031_.put(137, 202);
      spr_u2031_.put(138, 232);
      spr_u2031_.put(139, 205);
      spr_u2031_.put(140, 212);
      spr_u2031_.put(141, 236);
      spr_u2031_.put(142, 195);
      spr_u2031_.put(143, 194);
      spr_u2031_.put(144, 201);
      spr_u2031_.put(145, 192);
      spr_u2031_.put(146, 200);
      spr_u2031_.put(147, 244);
      spr_u2031_.put(148, 245);
      spr_u2031_.put(149, 242);
      spr_u2031_.put(150, 218);
      spr_u2031_.put(151, 249);
      spr_u2031_.put(152, 204);
      spr_u2031_.put(153, 213);
      spr_u2031_.put(154, 220);
      spr_u2031_.put(155, 162);
      spr_u2031_.put(156, 163);
      spr_u2031_.put(157, 217);
      spr_u2031_.put(158, 8359);
      spr_u2031_.put(159, 211);
      spr_u2031_.put(160, 225);
      spr_u2031_.put(161, 237);
      spr_u2031_.put(162, 243);
      spr_u2031_.put(163, 250);
      spr_u2031_.put(164, 241);
      spr_u2031_.put(165, 209);
      spr_u2031_.put(166, 170);
      spr_u2031_.put(167, 186);
      spr_u2031_.put(168, 191);
      spr_u2031_.put(169, 210);
      spr_u2031_.put(170, 172);
      spr_u2031_.put(171, 189);
      spr_u2031_.put(172, 188);
      spr_u2031_.put(173, 161);
      spr_u2031_.put(174, 171);
      spr_u2031_.put(175, 187);
      spr_u2031_.put(176, 9617);
      spr_u2031_.put(177, 9618);
      spr_u2031_.put(178, 9619);
      spr_u2031_.put(179, 9474);
      spr_u2031_.put(180, 9508);
      spr_u2031_.put(181, 9569);
      spr_u2031_.put(182, 9570);
      spr_u2031_.put(183, 9558);
      spr_u2031_.put(184, 9557);
      spr_u2031_.put(185, 9571);
      spr_u2031_.put(186, 9553);
      spr_u2031_.put(187, 9559);
      spr_u2031_.put(188, 9565);
      spr_u2031_.put(189, 9564);
      spr_u2031_.put(190, 9563);
      spr_u2031_.put(191, 9488);
      spr_u2031_.put(192, 9492);
      spr_u2031_.put(193, 9524);
      spr_u2031_.put(194, 9516);
      spr_u2031_.put(195, 9500);
      spr_u2031_.put(196, 9472);
      spr_u2031_.put(197, 9532);
      spr_u2031_.put(198, 9566);
      spr_u2031_.put(199, 9567);
      spr_u2031_.put(200, 9562);
      spr_u2031_.put(201, 9556);
      spr_u2031_.put(202, 9577);
      spr_u2031_.put(203, 9574);
      spr_u2031_.put(204, 9568);
      spr_u2031_.put(205, 9552);
      spr_u2031_.put(206, 9580);
      spr_u2031_.put(207, 9575);
      spr_u2031_.put(208, 9576);
      spr_u2031_.put(209, 9572);
      spr_u2031_.put(210, 9573);
      spr_u2031_.put(211, 9561);
      spr_u2031_.put(212, 9560);
      spr_u2031_.put(213, 9554);
      spr_u2031_.put(214, 9555);
      spr_u2031_.put(215, 9579);
      spr_u2031_.put(216, 9578);
      spr_u2031_.put(217, 9496);
      spr_u2031_.put(218, 9484);
      spr_u2031_.put(219, 9608);
      spr_u2031_.put(220, 9604);
      spr_u2031_.put(221, 9612);
      spr_u2031_.put(222, 9616);
      spr_u2031_.put(223, 9600);
      spr_u2031_.put(224, 945);
      spr_u2031_.put(225, 223);
      spr_u2031_.put(226, 915);
      spr_u2031_.put(227, 960);
      spr_u2031_.put(228, 931);
      spr_u2031_.put(229, 963);
      spr_u2031_.put(230, 181);
      spr_u2031_.put(231, 964);
      spr_u2031_.put(232, 934);
      spr_u2031_.put(233, 920);
      spr_u2031_.put(234, 937);
      spr_u2031_.put(235, 948);
      spr_u2031_.put(236, 8734);
      spr_u2031_.put(237, 966);
      spr_u2031_.put(238, 949);
      spr_u2031_.put(239, 8745);
      spr_u2031_.put(240, 8801);
      spr_u2031_.put(241, 177);
      spr_u2031_.put(242, 8805);
      spr_u2031_.put(243, 8804);
      spr_u2031_.put(244, 8992);
      spr_u2031_.put(245, 8993);
      spr_u2031_.put(246, 247);
      spr_u2031_.put(247, 8776);
      spr_u2031_.put(248, 176);
      spr_u2031_.put(249, 8729);
      spr_u2031_.put(250, 183);
      spr_u2031_.put(251, 8730);
      spr_u2031_.put(252, 8319);
      spr_u2031_.put(253, 178);
      spr_u2031_.put(254, 9632);
      spr_u2031_.put(255, 160);
      Iterator iterator = spr_u2031_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u201D_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }
}
