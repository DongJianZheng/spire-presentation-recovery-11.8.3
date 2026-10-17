package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprtida extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u2031_.get(i & 0xFF).intValue();
   }

   public sprtida() {
      super(1250);
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u201D_.containsKey(i)) {
         return spr_u201D_.get(i).byteValue();
      }

      short short61;
      switch (i) {
         case 161:
            short61 = 33;


            int b375 = 33;
            break;
         case 162:
            byte b374;
            short61 = b374 = 99;
            break;
         case 163:
            byte b373;
            short61 = b373 = 76;
            break;
         case 165:
            byte b372;
            short61 = b372 = 89;
            break;
         case 170:
            byte b371;
            short61 = b371 = 97;
            break;
         case 175:
            short short60;
            short61 = short60 = 151;
            break;
         case 178:
            byte b370;
            short61 = b370 = 50;
            break;
         case 179:
            byte b369;
            short61 = b369 = 51;
            break;
         case 185:
            byte b368;
            short61 = b368 = 49;
            break;
         case 186:
            byte b367;
            short61 = b367 = 111;
            break;
         case 188:
            byte b366;
            short61 = b366 = 49;
            break;
         case 189:
            byte b365;
            short61 = b365 = 49;
            break;
         case 190:
            byte b364;
            short61 = b364 = 51;
            break;
         case 192:
            byte b363;
            short61 = b363 = 65;
            break;
         case 195:
            byte b362;
            short61 = b362 = 65;
            break;
         case 197:
            byte b361;
            short61 = b361 = 65;
            break;
         case 198:
            byte b360;
            short61 = b360 = 65;
            break;
         case 200:
            byte b359;
            short61 = b359 = 69;
            break;
         case 202:
            byte b358;
            short61 = b358 = 69;
            break;
         case 204:
            byte b357;
            short61 = b357 = 73;
            break;
         case 207:
            byte b356;
            short61 = b356 = 73;
            break;
         case 209:
            byte b355;
            short61 = b355 = 78;
            break;
         case 210:
            byte b354;
            short61 = b354 = 79;
            break;
         case 213:
            byte b353;
            short61 = b353 = 79;
            break;
         case 216:
            byte b352;
            short61 = b352 = 79;
            break;
         case 217:
            byte b351;
            short61 = b351 = 85;
            break;
         case 219:
            byte b350;
            short61 = b350 = 85;
            break;
         case 224:
            byte b349;
            short61 = b349 = 97;
            break;
         case 227:
            byte b348;
            short61 = b348 = 97;
            break;
         case 229:
            byte b347;
            short61 = b347 = 97;
            break;
         case 230:
            byte b346;
            short61 = b346 = 97;
            break;
         case 232:
            byte b345;
            short61 = b345 = 101;
            break;
         case 234:
            byte b344;
            short61 = b344 = 101;
            break;
         case 236:
            byte b343;
            short61 = b343 = 105;
            break;
         case 239:
            byte b342;
            short61 = b342 = 105;
            break;
         case 241:
            byte b341;
            short61 = b341 = 110;
            break;
         case 242:
            byte b340;
            short61 = b340 = 111;
            break;
         case 245:
            byte b339;
            short61 = b339 = 111;
            break;
         case 248:
            byte b338;
            short61 = b338 = 111;
            break;
         case 249:
            byte b337;
            short61 = b337 = 117;
            break;
         case 251:
            byte b336;
            short61 = b336 = 117;
            break;
         case 255:
            byte b335;
            short61 = b335 = 121;
            break;
         case 256:
            byte b334;
            short61 = b334 = 65;
            break;
         case 257:
            byte b333;
            short61 = b333 = 97;
            break;
         case 264:
            byte b332;
            short61 = b332 = 67;
            break;
         case 265:
            byte b331;
            short61 = b331 = 99;
            break;
         case 266:
            byte b330;
            short61 = b330 = 67;
            break;
         case 267:
            byte b329;
            short61 = b329 = 99;
            break;
         case 274:
            byte b328;
            short61 = b328 = 69;
            break;
         case 275:
            byte b327;
            short61 = b327 = 101;
            break;
         case 276:
            byte b326;
            short61 = b326 = 69;
            break;
         case 277:
            byte b325;
            short61 = b325 = 101;
            break;
         case 278:
            byte b324;
            short61 = b324 = 69;
            break;
         case 279:
            byte b323;
            short61 = b323 = 101;
            break;
         case 284:
            byte b322;
            short61 = b322 = 71;
            break;
         case 285:
            byte b321;
            short61 = b321 = 103;
            break;
         case 286:
            byte b320;
            short61 = b320 = 71;
            break;
         case 287:
            byte b319;
            short61 = b319 = 103;
            break;
         case 288:
            byte b318;
            short61 = b318 = 71;
            break;
         case 289:
            byte b317;
            short61 = b317 = 103;
            break;
         case 290:
            byte b316;
            short61 = b316 = 71;
            break;
         case 291:
            byte b315;
            short61 = b315 = 103;
            break;
         case 292:
            byte b314;
            short61 = b314 = 72;
            break;
         case 293:
            byte b313;
            short61 = b313 = 104;
            break;
         case 294:
            byte b312;
            short61 = b312 = 72;
            break;
         case 295:
            byte b311;
            short61 = b311 = 104;
            break;
         case 296:
            byte b310;
            short61 = b310 = 73;
            break;
         case 297:
            byte b309;
            short61 = b309 = 105;
            break;
         case 298:
            byte b308;
            short61 = b308 = 73;
            break;
         case 299:
            byte b307;
            short61 = b307 = 105;
            break;
         case 300:
            byte b306;
            short61 = b306 = 73;
            break;
         case 301:
            byte b305;
            short61 = b305 = 105;
            break;
         case 302:
            byte b304;
            short61 = b304 = 73;
            break;
         case 303:
            byte b303;
            short61 = b303 = 105;
            break;
         case 304:
            byte b302;
            short61 = b302 = 73;
            break;
         case 305:
            byte b301;
            short61 = b301 = 105;
            break;
         case 308:
            byte b300;
            short61 = b300 = 74;
            break;
         case 309:
            byte b299;
            short61 = b299 = 106;
            break;
         case 310:
            byte b298;
            short61 = b298 = 75;
            break;
         case 311:
            byte b297;
            short61 = b297 = 107;
            break;
         case 315:
            byte b296;
            short61 = b296 = 76;
            break;
         case 316:
            byte b295;
            short61 = b295 = 108;
            break;
         case 325:
            byte b294;
            short61 = b294 = 78;
            break;
         case 326:
            byte b293;
            short61 = b293 = 110;
            break;
         case 332:
            byte b292;
            short61 = b292 = 79;
            break;
         case 333:
            byte b291;
            short61 = b291 = 111;
            break;
         case 334:
            byte b290;
            short61 = b290 = 79;
            break;
         case 335:
            byte b289;
            short61 = b289 = 111;
            break;
         case 338:
            byte b288;
            short61 = b288 = 79;
            break;
         case 339:
            byte b287;
            short61 = b287 = 111;
            break;
         case 342:
            byte b286;
            short61 = b286 = 82;
            break;
         case 343:
            byte b285;
            short61 = b285 = 114;
            break;
         case 348:
            byte b284;
            short61 = b284 = 83;
            break;
         case 349:
            byte b283;
            short61 = b283 = 115;
            break;
         case 358:
            byte b282;
            short61 = b282 = 84;
            break;
         case 359:
            byte b281;
            short61 = b281 = 116;
            break;
         case 360:
            byte b280;
            short61 = b280 = 85;
            break;
         case 361:
            byte b279;
            short61 = b279 = 117;
            break;
         case 362:
            byte b278;
            short61 = b278 = 85;
            break;
         case 363:
            byte b277;
            short61 = b277 = 117;
            break;
         case 364:
            byte b276;
            short61 = b276 = 85;
            break;
         case 365:
            byte b275;
            short61 = b275 = 117;
            break;
         case 370:
            byte b274;
            short61 = b274 = 85;
            break;
         case 371:
            byte b273;
            short61 = b273 = 117;
            break;
         case 372:
            byte b272;
            short61 = b272 = 87;
            break;
         case 373:
            byte b271;
            short61 = b271 = 119;
            break;
         case 374:
            byte b270;
            short61 = b270 = 89;
            break;
         case 375:
            byte b269;
            short61 = b269 = 121;
            break;
         case 376:
            byte b268;
            short61 = b268 = 89;
            break;
         case 384:
            byte b267;
            short61 = b267 = 98;
            break;
         case 393:
            short short59;
            short61 = short59 = 208;
            break;
         case 401:
            byte b266;
            short61 = b266 = 70;
            break;
         case 402:
            byte b265;
            short61 = b265 = 102;
            break;
         case 407:
            byte b264;
            short61 = b264 = 73;
            break;
         case 410:
            byte b263;
            short61 = b263 = 108;
            break;
         case 415:
            byte b262;
            short61 = b262 = 79;
            break;
         case 416:
            byte b261;
            short61 = b261 = 79;
            break;
         case 417:
            byte b260;
            short61 = b260 = 111;
            break;
         case 427:
            byte b259;
            short61 = b259 = 116;
            break;
         case 430:
            byte b258;
            short61 = b258 = 84;
            break;
         case 431:
            byte b257;
            short61 = b257 = 85;
            break;
         case 432:
            byte b256;
            short61 = b256 = 117;
            break;
         case 438:
            byte b255;
            short61 = b255 = 122;
            break;
         case 448:
            byte b254;
            short61 = b254 = 124;
            break;
         case 451:
            byte b253;
            short61 = b253 = 33;
            break;
         case 461:
            byte b252;
            short61 = b252 = 65;
            break;
         case 462:
            byte b251;
            short61 = b251 = 97;
            break;
         case 463:
            byte b250;
            short61 = b250 = 73;
            break;
         case 464:
            byte b249;
            short61 = b249 = 105;
            break;
         case 465:
            byte b248;
            short61 = b248 = 79;
            break;
         case 466:
            byte b247;
            short61 = b247 = 111;
            break;
         case 467:
            byte b246;
            short61 = b246 = 85;
            break;
         case 468:
            byte b245;
            short61 = b245 = 117;
            break;
         case 469:
            byte b244;
            short61 = b244 = 85;
            break;
         case 470:
            byte b243;
            short61 = b243 = 117;
            break;
         case 471:
            byte b242;
            short61 = b242 = 85;
            break;
         case 472:
            byte b241;
            short61 = b241 = 117;
            break;
         case 473:
            byte b240;
            short61 = b240 = 85;
            break;
         case 474:
            byte b239;
            short61 = b239 = 117;
            break;
         case 475:
            byte b238;
            short61 = b238 = 85;
            break;
         case 476:
            byte b237;
            short61 = b237 = 117;
            break;
         case 478:
            byte b236;
            short61 = b236 = 65;
            break;
         case 479:
            byte b235;
            short61 = b235 = 97;
            break;
         case 484:
            byte b234;
            short61 = b234 = 71;
            break;
         case 485:
            byte b233;
            short61 = b233 = 103;
            break;
         case 486:
            byte b232;
            short61 = b232 = 71;
            break;
         case 487:
            byte b231;
            short61 = b231 = 103;
            break;
         case 488:
            byte b230;
            short61 = b230 = 75;
            break;
         case 489:
            byte b229;
            short61 = b229 = 107;
            break;
         case 490:
            byte b228;
            short61 = b228 = 79;
            break;
         case 491:
            byte b227;
            short61 = b227 = 111;
            break;
         case 492:
            byte b226;
            short61 = b226 = 79;
            break;
         case 493:
            byte b225;
            short61 = b225 = 111;
            break;
         case 496:
            byte b224;
            short61 = b224 = 106;
            break;
         case 609:
            byte b223;
            short61 = b223 = 103;
            break;
         case 697:
            byte b222;
            short61 = b222 = 39;
            break;
         case 698:
            byte b221;
            short61 = b221 = 34;
            break;
         case 699:
            short short58;
            short61 = short58 = 145;
            break;
         case 700:
            byte b220;
            short61 = b220 = 39;
            break;
         case 708:
            byte b219;
            short61 = b219 = 94;
            break;
         case 710:
            byte b218;
            short61 = b218 = 94;
            break;
         case 712:
            byte b217;
            short61 = b217 = 39;
            break;
         case 713:
            short short57;
            short61 = short57 = 175;
            break;
         case 714:
            short short56;
            short61 = short56 = 180;
            break;
         case 715:
            byte b216;
            short61 = b216 = 96;
            break;
         case 717:
            byte b215;
            short61 = b215 = 95;
            break;
         case 730:
            short short55;
            short61 = short55 = 176;
            break;
         case 732:
            byte b214;
            short61 = b214 = 126;
            break;
         case 768:
            byte b213;
            short61 = b213 = 96;
            break;
         case 769:
            short short54;
            short61 = short54 = 180;
            break;
         case 770:
            byte b212;
            short61 = b212 = 94;
            break;
         case 771:
            byte b211;
            short61 = b211 = 126;
            break;
         case 772:
            short short53;
            short61 = short53 = 175;
            break;
         case 773:
            short short52;
            short61 = short52 = 175;
            break;
         case 774:
            short short51;
            short61 = short51 = 162;
            break;
         case 775:
            short short50;
            short61 = short50 = 255;
            break;
         case 776:
            short short49;
            short61 = short49 = 168;
            break;
         case 778:
            short short48;
            short61 = short48 = 176;
            break;
         case 780:
            short short47;
            short61 = short47 = 161;
            break;
         case 782:
            byte b210;
            short61 = b210 = 34;
            break;
         case 807:
            short short46;
            short61 = short46 = 184;
            break;
         case 817:
            byte b209;
            short61 = b209 = 95;
            break;
         case 818:
            byte b208;
            short61 = b208 = 95;
            break;
         case 894:
            byte b207;
            short61 = b207 = 59;
            break;
         case 946:
            short short45;
            short61 = short45 = 223;
            break;
         case 956:
            short short44;
            short61 = short44 = 181;
            break;
         case 1211:
            byte b206;
            short61 = b206 = 104;
            break;
         case 1417:
            byte b205;
            short61 = b205 = 58;
            break;
         case 1642:
            byte b204;
            short61 = b204 = 37;
            break;
         case 8192:
            byte b203;
            short61 = b203 = 32;
            break;
         case 8193:
            byte b202;
            short61 = b202 = 32;
            break;
         case 8194:
            byte b201;
            short61 = b201 = 32;
            break;
         case 8195:
            byte b200;
            short61 = b200 = 32;
            break;
         case 8196:
            byte b199;
            short61 = b199 = 32;
            break;
         case 8197:
            byte b198;
            short61 = b198 = 32;
            break;
         case 8198:
            byte b197;
            short61 = b197 = 32;
            break;
         case 8208:
            byte b196;
            short61 = b196 = 45;
            break;
         case 8209:
            byte b195;
            short61 = b195 = 45;
            break;
         case 8228:
            short short43;
            short61 = short43 = 149;
            break;
         case 8242:
            byte b194;
            short61 = b194 = 39;
            break;
         case 8243:
            short short42;
            short61 = short42 = 148;
            break;
         case 8245:
            byte b193;
            short61 = b193 = 96;
            break;
         case 8252:
            byte b192;
            short61 = b192 = 33;
            break;
         case 8260:
            byte b191;
            short61 = b191 = 47;
            break;
         case 8304:
            short short41;
            short61 = short41 = 176;
            break;
         case 8308:
            byte b190;
            short61 = b190 = 52;
            break;
         case 8309:
            byte b189;
            short61 = b189 = 53;
            break;
         case 8310:
            byte b188;
            short61 = b188 = 54;
            break;
         case 8311:
            byte b187;
            short61 = b187 = 55;
            break;
         case 8312:
            byte b186;
            short61 = b186 = 56;
            break;
         case 8320:
            byte b185;
            short61 = b185 = 48;
            break;
         case 8321:
            byte b184;
            short61 = b184 = 49;
            break;
         case 8322:
            byte b183;
            short61 = b183 = 50;
            break;
         case 8323:
            byte b182;
            short61 = b182 = 51;
            break;
         case 8324:
            byte b181;
            short61 = b181 = 52;
            break;
         case 8325:
            byte b180;
            short61 = b180 = 53;
            break;
         case 8326:
            byte b179;
            short61 = b179 = 54;
            break;
         case 8327:
            byte b178;
            short61 = b178 = 55;
            break;
         case 8328:
            byte b177;
            short61 = b177 = 56;
            break;
         case 8329:
            byte b176;
            short61 = b176 = 57;
            break;
         case 8356:
            short short40;
            short61 = short40 = 163;
            break;
         case 8450:
            byte b175;
            short61 = b175 = 67;
            break;
         case 8455:
            byte b174;
            short61 = b174 = 69;
            break;
         case 8458:
            byte b173;
            short61 = b173 = 103;
            break;
         case 8459:
            byte b172;
            short61 = b172 = 72;
            break;
         case 8460:
            byte b171;
            short61 = b171 = 72;
            break;
         case 8461:
            byte b170;
            short61 = b170 = 72;
            break;
         case 8462:
            byte b169;
            short61 = b169 = 104;
            break;
         case 8464:
            byte b168;
            short61 = b168 = 73;
            break;
         case 8465:
            byte b167;
            short61 = b167 = 73;
            break;
         case 8466:
            byte b166;
            short61 = b166 = 76;
            break;
         case 8467:
            byte b165;
            short61 = b165 = 108;
            break;
         case 8469:
            byte b164;
            short61 = b164 = 78;
            break;
         case 8472:
            byte b163;
            short61 = b163 = 80;
            break;
         case 8473:
            byte b162;
            short61 = b162 = 80;
            break;
         case 8474:
            byte b161;
            short61 = b161 = 81;
            break;
         case 8475:
            byte b160;
            short61 = b160 = 82;
            break;
         case 8476:
            byte b159;
            short61 = b159 = 82;
            break;
         case 8477:
            byte b158;
            short61 = b158 = 82;
            break;
         case 8484:
            byte b157;
            short61 = b157 = 90;
            break;
         case 8488:
            byte b156;
            short61 = b156 = 90;
            break;
         case 8490:
            byte b155;
            short61 = b155 = 75;
            break;
         case 8491:
            short short39;
            short61 = short39 = 197;
            break;
         case 8492:
            byte b154;
            short61 = b154 = 66;
            break;
         case 8493:
            byte b153;
            short61 = b153 = 67;
            break;
         case 8494:
            byte b152;
            short61 = b152 = 101;
            break;
         case 8495:
            byte b151;
            short61 = b151 = 101;
            break;
         case 8496:
            byte b150;
            short61 = b150 = 69;
            break;
         case 8497:
            byte b149;
            short61 = b149 = 70;
            break;
         case 8499:
            byte b148;
            short61 = b148 = 77;
            break;
         case 8500:
            byte b147;
            short61 = b147 = 111;
            break;
         case 8592:
            short short38;
            short61 = short38 = 139;
            break;
         case 8593:
            byte b146;
            short61 = b146 = 94;
            break;
         case 8594:
            short short37;
            short61 = short37 = 155;
            break;
         case 8595:
            short short36;
            short61 = short36 = 161;
            break;
         case 8596:
            byte b145;
            short61 = b145 = 45;
            break;
         case 8597:
            byte b144;
            short61 = b144 = 124;
            break;
         case 8616:
            byte b143;
            short61 = b143 = 124;
            break;
         case 8709:
            short short35;
            short61 = short35 = 216;
            break;
         case 8722:
            byte b142;
            short61 = b142 = 45;
            break;
         case 8723:
            short short34;
            short61 = short34 = 177;
            break;
         case 8725:
            byte b141;
            short61 = b141 = 47;
            break;
         case 8726:
            byte b140;
            short61 = b140 = 92;
            break;
         case 8727:
            byte b139;
            short61 = b139 = 42;
            break;
         case 8728:
            short short33;
            short61 = short33 = 176;
            break;
         case 8729:
            short short32;
            short61 = short32 = 149;
            break;
         case 8735:
            byte b138;
            short61 = b138 = 76;
            break;
         case 8739:
            byte b137;
            short61 = b137 = 124;
            break;
         case 8758:
            byte b136;
            short61 = b136 = 58;
            break;
         case 8764:
            byte b135;
            short61 = b135 = 126;
            break;
         case 8810:
            short short31;
            short61 = short31 = 171;
            break;
         case 8811:
            short short30;
            short61 = short30 = 187;
            break;
         case 8901:
            short short29;
            short61 = short29 = 183;
            break;
         case 8962:
            short short28;
            short61 = short28 = 166;
            break;
         case 8963:
            byte b134;
            short61 = b134 = 94;
            break;
         case 9001:
            byte b133;
            short61 = b133 = 60;
            break;
         case 9002:
            byte b132;
            short61 = b132 = 62;
            break;
         case 9472:
            short short27;
            short61 = short27 = 166;
            break;
         case 9474:
            byte b131;
            short61 = b131 = 45;
            break;
         case 9484:
            byte b130;
            short61 = b130 = 45;
            break;
         case 9488:
            short short26;
            short61 = short26 = 172;
            break;
         case 9492:
            byte b129;
            short61 = b129 = 76;
            break;
         case 9496:
            byte b128;
            short61 = b128 = 45;
            break;
         case 9500:
            byte b127;
            short61 = b127 = 43;
            break;
         case 9508:
            byte b126;
            short61 = b126 = 43;
            break;
         case 9516:
            byte b125;
            short61 = b125 = 84;
            break;
         case 9524:
            byte b124;
            short61 = b124 = 43;
            break;
         case 9532:
            byte b123;
            short61 = b123 = 43;
            break;
         case 9552:
            byte b122;
            short61 = b122 = 61;
            break;
         case 9553:
            short short25;
            short61 = short25 = 166;
            break;
         case 9556:
            byte b121;
            short61 = b121 = 45;
            break;
         case 9559:
            short short24;
            short61 = short24 = 172;
            break;
         case 9562:
            byte b120;
            short61 = b120 = 76;
            break;
         case 9565:
            byte b119;
            short61 = b119 = 45;
            break;
         case 9568:
            short short23;
            short61 = short23 = 166;
            break;
         case 9571:
            short short22;
            short61 = short22 = 166;
            break;
         case 9574:
            byte b118;
            short61 = b118 = 84;
            break;
         case 9577:
            short short21;
            short61 = short21 = 166;
            break;
         case 9580:
            byte b117;
            short61 = b117 = 43;
            break;
         case 9600:
            byte b116;
            short61 = b116 = 45;
            break;
         case 9604:
            byte b115;
            short61 = b115 = 45;
            break;
         case 9608:
            byte b114;
            short61 = b114 = 45;
            break;
         case 9617:
            byte b113;
            short61 = b113 = 45;
            break;
         case 9618:
            byte b112;
            short61 = b112 = 45;
            break;
         case 9619:
            byte b111;
            short61 = b111 = 45;
            break;
         case 9632:
            short short20;
            short61 = short20 = 166;
            break;
         case 9644:
            byte b110;
            short61 = b110 = 45;
            break;
         case 9650:
            byte b109;
            short61 = b109 = 94;
            break;
         case 9658:
            byte b108;
            short61 = b108 = 62;
            break;
         case 9660:
            short short19;
            short61 = short19 = 161;
            break;
         case 9668:
            byte b107;
            short61 = b107 = 60;
            break;
         case 9675:
            byte b106;
            short61 = b106 = 48;
            break;
         case 9688:
            short short18;
            short61 = short18 = 149;
            break;
         case 9689:
            byte b105;
            short61 = b105 = 48;
            break;
         case 9786:
            short short17;
            short61 = short17 = 162;
            break;
         case 9787:
            short short16;
            short61 = short16 = 162;
            break;
         case 9788:
            byte b104;
            short61 = b104 = 48;
            break;
         case 9792:
            byte b103;
            short61 = b103 = 43;
            break;
         case 9794:
            byte b102;
            short61 = b102 = 62;
            break;
         case 9824:
            short short15;
            short61 = short15 = 166;
            break;
         case 9827:
            short short14;
            short61 = short14 = 166;
            break;
         case 9829:
            short short13;
            short61 = short13 = 166;
            break;
         case 9830:
            short short12;
            short61 = short12 = 166;
            break;
         case 9834:
            byte b101;
            short61 = b101 = 100;
            break;
         case 9835:
            byte b100;
            short61 = b100 = 100;
            break;
         case 10072:
            byte b99;
            short61 = b99 = 124;
            break;
         case 10075:
            short short11;
            short61 = short11 = 145;
            break;
         case 10076:
            short short10;
            short61 = short10 = 146;
            break;
         case 10077:
            short short9;
            short61 = short9 = 147;
            break;
         case 10078:
            short short8;
            short61 = short8 = 148;
            break;
         case 12288:
            byte b98;
            short61 = b98 = 32;
            break;
         case 12296:
            byte b97;
            short61 = b97 = 60;
            break;
         case 12297:
            byte b96;
            short61 = b96 = 62;
            break;
         case 12298:
            short short7;
            short61 = short7 = 171;
            break;
         case 12299:
            short short6;
            short61 = short6 = 187;
            break;
         case 12314:
            byte b95;
            short61 = b95 = 91;
            break;
         case 12315:
            byte b94;
            short61 = b94 = 93;
            break;
         case 12317:
            short short5;
            short61 = short5 = 147;
            break;
         case 12318:
            short short4;
            short61 = short4 = 148;
            break;
         case 12319:
            short short3;
            short61 = short3 = 132;
            break;
         case 12539:
            short short2;
            short61 = short2 = 183;
            break;
         case 12540:
            short short1;
            short61 = short1 = 151;
            break;
         case 65281:
            byte b93;
            short61 = b93 = 33;
            break;
         case 65282:
            byte b92;
            short61 = b92 = 34;
            break;
         case 65283:
            byte b91;
            short61 = b91 = 35;
            break;
         case 65284:
            byte b90;
            short61 = b90 = 36;
            break;
         case 65285:
            byte b89;
            short61 = b89 = 37;
            break;
         case 65286:
            byte b88;
            short61 = b88 = 38;
            break;
         case 65287:
            byte b87;
            short61 = b87 = 39;
            break;
         case 65288:
            byte b86;
            short61 = b86 = 40;
            break;
         case 65289:
            byte b85;
            short61 = b85 = 41;
            break;
         case 65290:
            byte b84;
            short61 = b84 = 42;
            break;
         case 65291:
            byte b83;
            short61 = b83 = 43;
            break;
         case 65292:
            byte b82;
            short61 = b82 = 44;
            break;
         case 65293:
            byte b81;
            short61 = b81 = 45;
            break;
         case 65294:
            byte b80;
            short61 = b80 = 46;
            break;
         case 65295:
            byte b79;
            short61 = b79 = 47;
            break;
         case 65296:
            byte b78;
            short61 = b78 = 48;
            break;
         case 65297:
            byte b77;
            short61 = b77 = 49;
            break;
         case 65298:
            byte b76;
            short61 = b76 = 50;
            break;
         case 65299:
            byte b75;
            short61 = b75 = 51;
            break;
         case 65300:
            byte b74;
            short61 = b74 = 52;
            break;
         case 65301:
            byte b73;
            short61 = b73 = 53;
            break;
         case 65302:
            byte b72;
            short61 = b72 = 54;
            break;
         case 65303:
            byte b71;
            short61 = b71 = 55;
            break;
         case 65304:
            byte b70;
            short61 = b70 = 56;
            break;
         case 65305:
            byte b69;
            short61 = b69 = 57;
            break;
         case 65306:
            byte b68;
            short61 = b68 = 58;
            break;
         case 65307:
            byte b67;
            short61 = b67 = 59;
            break;
         case 65308:
            byte b66;
            short61 = b66 = 60;
            break;
         case 65309:
            byte b65;
            short61 = b65 = 61;
            break;
         case 65310:
            byte b64;
            short61 = b64 = 62;
            break;
         case 65312:
            byte b63;
            short61 = b63 = 64;
            break;
         case 65313:
            byte b62;
            short61 = b62 = 65;
            break;
         case 65314:
            byte b61;
            short61 = b61 = 66;
            break;
         case 65315:
            byte b60;
            short61 = b60 = 67;
            break;
         case 65316:
            byte b59;
            short61 = b59 = 68;
            break;
         case 65317:
            byte b58;
            short61 = b58 = 69;
            break;
         case 65318:
            byte b57;
            short61 = b57 = 70;
            break;
         case 65319:
            byte b56;
            short61 = b56 = 71;
            break;
         case 65320:
            byte b55;
            short61 = b55 = 72;
            break;
         case 65321:
            byte b54;
            short61 = b54 = 73;
            break;
         case 65322:
            byte b53;
            short61 = b53 = 74;
            break;
         case 65323:
            byte b52;
            short61 = b52 = 75;
            break;
         case 65324:
            byte b51;
            short61 = b51 = 76;
            break;
         case 65325:
            byte b50;
            short61 = b50 = 77;
            break;
         case 65326:
            byte b49;
            short61 = b49 = 78;
            break;
         case 65327:
            byte b48;
            short61 = b48 = 79;
            break;
         case 65328:
            byte b47;
            short61 = b47 = 80;
            break;
         case 65329:
            byte b46;
            short61 = b46 = 81;
            break;
         case 65330:
            byte b45;
            short61 = b45 = 82;
            break;
         case 65331:
            byte b44;
            short61 = b44 = 83;
            break;
         case 65332:
            byte b43;
            short61 = b43 = 84;
            break;
         case 65333:
            byte b42;
            short61 = b42 = 85;
            break;
         case 65334:
            byte b41;
            short61 = b41 = 86;
            break;
         case 65335:
            byte b40;
            short61 = b40 = 87;
            break;
         case 65336:
            byte b39;
            short61 = b39 = 88;
            break;
         case 65337:
            byte b38;
            short61 = b38 = 89;
            break;
         case 65338:
            byte b37;
            short61 = b37 = 90;
            break;
         case 65339:
            byte b36;
            short61 = b36 = 91;
            break;
         case 65340:
            byte b35;
            short61 = b35 = 92;
            break;
         case 65341:
            byte b34;
            short61 = b34 = 93;
            break;
         case 65342:
            byte b33;
            short61 = b33 = 94;
            break;
         case 65343:
            byte b32;
            short61 = b32 = 95;
            break;
         case 65344:
            byte b31;
            short61 = b31 = 96;
            break;
         case 65345:
            byte b30;
            short61 = b30 = 97;
            break;
         case 65346:
            byte b29;
            short61 = b29 = 98;
            break;
         case 65347:
            byte b28;
            short61 = b28 = 99;
            break;
         case 65348:
            byte b27;
            short61 = b27 = 100;
            break;
         case 65349:
            byte b26;
            short61 = b26 = 101;
            break;
         case 65350:
            byte b25;
            short61 = b25 = 102;
            break;
         case 65351:
            byte b24;
            short61 = b24 = 103;
            break;
         case 65352:
            byte b23;
            short61 = b23 = 104;
            break;
         case 65353:
            byte b22;
            short61 = b22 = 105;
            break;
         case 65354:
            byte b21;
            short61 = b21 = 106;
            break;
         case 65355:
            byte b20;
            short61 = b20 = 107;
            break;
         case 65356:
            byte b19;
            short61 = b19 = 108;
            break;
         case 65357:
            byte b18;
            short61 = b18 = 109;
            break;
         case 65358:
            byte b17;
            short61 = b17 = 110;
            break;
         case 65359:
            byte b16;
            short61 = b16 = 111;
            break;
         case 65360:
            byte b15;
            short61 = b15 = 112;
            break;
         case 65361:
            byte b14;
            short61 = b14 = 113;
            break;
         case 65362:
            byte b13;
            short61 = b13 = 114;
            break;
         case 65363:
            byte b12;
            short61 = b12 = 115;
            break;
         case 65364:
            byte b11;
            short61 = b11 = 116;
            break;
         case 65365:
            byte b10;
            short61 = b10 = 117;
            break;
         case 65366:
            byte b9;
            short61 = b9 = 118;
            break;
         case 65367:
            byte b8;
            short61 = b8 = 119;
            break;
         case 65368:
            byte b7;
            short61 = b7 = 120;
            break;
         case 65369:
            byte b6;
            short61 = b6 = 121;
            break;
         case 65370:
            byte b5;
            short61 = b5 = 122;
            break;
         case 65371:
            byte b4;
            short61 = b4 = 123;
            break;
         case 65372:
            byte b3;
            short61 = b3 = 124;
            break;
         case 65373:
            byte b2;
            short61 = b2 = 125;
            break;
         case 65374:
            byte b1;
            short61 = b1 = 126;
            break;
         default:
            byte b0;
            short61 = b0 = 63;
      }

      return (byte)short61;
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
      spr_u2031_.put(128, 8364);
      spr_u2031_.put(129, 129);
      spr_u2031_.put(130, 8218);
      spr_u2031_.put(131, 131);
      spr_u2031_.put(132, 8222);
      spr_u2031_.put(133, 8230);
      spr_u2031_.put(134, 8224);
      spr_u2031_.put(135, 8225);
      spr_u2031_.put(136, 136);
      spr_u2031_.put(137, 8240);
      spr_u2031_.put(138, 352);
      spr_u2031_.put(139, 8249);
      spr_u2031_.put(140, 346);
      spr_u2031_.put(141, 356);
      spr_u2031_.put(142, 381);
      spr_u2031_.put(143, 377);
      spr_u2031_.put(144, 144);
      spr_u2031_.put(145, 8216);
      spr_u2031_.put(146, 8217);
      spr_u2031_.put(147, 8220);
      spr_u2031_.put(148, 8221);
      spr_u2031_.put(149, 8226);
      spr_u2031_.put(150, 8211);
      spr_u2031_.put(151, 8212);
      spr_u2031_.put(152, 152);
      spr_u2031_.put(153, 8482);
      spr_u2031_.put(154, 353);
      spr_u2031_.put(155, 8250);
      spr_u2031_.put(156, 347);
      spr_u2031_.put(157, 357);
      spr_u2031_.put(158, 382);
      spr_u2031_.put(159, 378);
      spr_u2031_.put(160, 160);
      spr_u2031_.put(161, 711);
      spr_u2031_.put(162, 728);
      spr_u2031_.put(163, 321);
      spr_u2031_.put(164, 164);
      spr_u2031_.put(165, 260);
      spr_u2031_.put(166, 166);
      spr_u2031_.put(167, 167);
      spr_u2031_.put(168, 168);
      spr_u2031_.put(169, 169);
      spr_u2031_.put(170, 350);
      spr_u2031_.put(171, 171);
      spr_u2031_.put(172, 172);
      spr_u2031_.put(173, 173);
      spr_u2031_.put(174, 174);
      spr_u2031_.put(175, 379);
      spr_u2031_.put(176, 176);
      spr_u2031_.put(177, 177);
      spr_u2031_.put(178, 731);
      spr_u2031_.put(179, 322);
      spr_u2031_.put(180, 180);
      spr_u2031_.put(181, 181);
      spr_u2031_.put(182, 182);
      spr_u2031_.put(183, 183);
      spr_u2031_.put(184, 184);
      spr_u2031_.put(185, 261);
      spr_u2031_.put(186, 351);
      spr_u2031_.put(187, 187);
      spr_u2031_.put(188, 317);
      spr_u2031_.put(189, 733);
      spr_u2031_.put(190, 318);
      spr_u2031_.put(191, 380);
      spr_u2031_.put(192, 340);
      spr_u2031_.put(193, 193);
      spr_u2031_.put(194, 194);
      spr_u2031_.put(195, 258);
      spr_u2031_.put(196, 196);
      spr_u2031_.put(197, 313);
      spr_u2031_.put(198, 262);
      spr_u2031_.put(199, 199);
      spr_u2031_.put(200, 268);
      spr_u2031_.put(201, 201);
      spr_u2031_.put(202, 280);
      spr_u2031_.put(203, 203);
      spr_u2031_.put(204, 282);
      spr_u2031_.put(205, 205);
      spr_u2031_.put(206, 206);
      spr_u2031_.put(207, 270);
      spr_u2031_.put(208, 272);
      spr_u2031_.put(209, 323);
      spr_u2031_.put(210, 327);
      spr_u2031_.put(211, 211);
      spr_u2031_.put(212, 212);
      spr_u2031_.put(213, 336);
      spr_u2031_.put(214, 214);
      spr_u2031_.put(215, 215);
      spr_u2031_.put(216, 344);
      spr_u2031_.put(217, 366);
      spr_u2031_.put(218, 218);
      spr_u2031_.put(219, 368);
      spr_u2031_.put(220, 220);
      spr_u2031_.put(221, 221);
      spr_u2031_.put(222, 354);
      spr_u2031_.put(223, 223);
      spr_u2031_.put(224, 341);
      spr_u2031_.put(225, 225);
      spr_u2031_.put(226, 226);
      spr_u2031_.put(227, 259);
      spr_u2031_.put(228, 228);
      spr_u2031_.put(229, 314);
      spr_u2031_.put(230, 263);
      spr_u2031_.put(231, 231);
      spr_u2031_.put(232, 269);
      spr_u2031_.put(233, 233);
      spr_u2031_.put(234, 281);
      spr_u2031_.put(235, 235);
      spr_u2031_.put(236, 283);
      spr_u2031_.put(237, 237);
      spr_u2031_.put(238, 238);
      spr_u2031_.put(239, 271);
      spr_u2031_.put(240, 273);
      spr_u2031_.put(241, 324);
      spr_u2031_.put(242, 328);
      spr_u2031_.put(243, 243);
      spr_u2031_.put(244, 244);
      spr_u2031_.put(245, 337);
      spr_u2031_.put(246, 246);
      spr_u2031_.put(247, 247);
      spr_u2031_.put(248, 345);
      spr_u2031_.put(249, 367);
      spr_u2031_.put(250, 250);
      spr_u2031_.put(251, 369);
      spr_u2031_.put(252, 252);
      spr_u2031_.put(253, 253);
      spr_u2031_.put(254, 355);
      spr_u2031_.put(255, 729);
      Iterator iterator = spr_u2031_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u201D_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }
}
