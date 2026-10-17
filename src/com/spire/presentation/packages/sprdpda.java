package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprdpda extends sprkxca {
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

      byte b357;
      switch (i) {
         case 161:
            b357 = 33;


            int b356 = 33;
            break;
         case 170:
            byte b355;
            b357 = b355 = 97;
            break;
         case 186:
            byte b354;
            b357 = b354 = 111;
            break;
         case 192:
            byte b353;
            b357 = b353 = 65;
            break;
         case 193:
            byte b352;
            b357 = b352 = 65;
            break;
         case 194:
            byte b351;
            b357 = b351 = 65;
            break;
         case 195:
            byte b350;
            b357 = b350 = 65;
            break;
         case 196:
            byte b349;
            b357 = b349 = 65;
            break;
         case 197:
            byte b348;
            b357 = b348 = 65;
            break;
         case 198:
            byte b347;
            b357 = b347 = 65;
            break;
         case 199:
            byte b346;
            b357 = b346 = 67;
            break;
         case 200:
            byte b345;
            b357 = b345 = 69;
            break;
         case 201:
            byte b344;
            b357 = b344 = 69;
            break;
         case 202:
            byte b343;
            b357 = b343 = 69;
            break;
         case 203:
            byte b342;
            b357 = b342 = 69;
            break;
         case 204:
            byte b341;
            b357 = b341 = 73;
            break;
         case 205:
            byte b340;
            b357 = b340 = 73;
            break;
         case 206:
            byte b339;
            b357 = b339 = 73;
            break;
         case 207:
            byte b338;
            b357 = b338 = 73;
            break;
         case 208:
            byte b337;
            b357 = b337 = 68;
            break;
         case 209:
            byte b336;
            b357 = b336 = 78;
            break;
         case 210:
            byte b335;
            b357 = b335 = 79;
            break;
         case 211:
            byte b334;
            b357 = b334 = 79;
            break;
         case 212:
            byte b333;
            b357 = b333 = 79;
            break;
         case 213:
            byte b332;
            b357 = b332 = 79;
            break;
         case 214:
            byte b331;
            b357 = b331 = 79;
            break;
         case 216:
            byte b330;
            b357 = b330 = 79;
            break;
         case 217:
            byte b329;
            b357 = b329 = 85;
            break;
         case 218:
            byte b328;
            b357 = b328 = 85;
            break;
         case 219:
            byte b327;
            b357 = b327 = 85;
            break;
         case 220:
            byte b326;
            b357 = b326 = 85;
            break;
         case 221:
            byte b325;
            b357 = b325 = 89;
            break;
         case 224:
            byte b324;
            b357 = b324 = 97;
            break;
         case 225:
            byte b323;
            b357 = b323 = 97;
            break;
         case 226:
            byte b322;
            b357 = b322 = 97;
            break;
         case 227:
            byte b321;
            b357 = b321 = 97;
            break;
         case 228:
            byte b320;
            b357 = b320 = 97;
            break;
         case 229:
            byte b319;
            b357 = b319 = 97;
            break;
         case 230:
            byte b318;
            b357 = b318 = 97;
            break;
         case 231:
            byte b317;
            b357 = b317 = 99;
            break;
         case 232:
            byte b316;
            b357 = b316 = 101;
            break;
         case 233:
            byte b315;
            b357 = b315 = 101;
            break;
         case 234:
            byte b314;
            b357 = b314 = 101;
            break;
         case 235:
            byte b313;
            b357 = b313 = 101;
            break;
         case 236:
            byte b312;
            b357 = b312 = 105;
            break;
         case 237:
            byte b311;
            b357 = b311 = 105;
            break;
         case 238:
            byte b310;
            b357 = b310 = 105;
            break;
         case 239:
            byte b309;
            b357 = b309 = 105;
            break;
         case 241:
            byte b308;
            b357 = b308 = 110;
            break;
         case 242:
            byte b307;
            b357 = b307 = 111;
            break;
         case 243:
            byte b306;
            b357 = b306 = 111;
            break;
         case 244:
            byte b305;
            b357 = b305 = 111;
            break;
         case 245:
            byte b304;
            b357 = b304 = 111;
            break;
         case 246:
            byte b303;
            b357 = b303 = 111;
            break;
         case 248:
            byte b302;
            b357 = b302 = 111;
            break;
         case 249:
            byte b301;
            b357 = b301 = 117;
            break;
         case 250:
            byte b300;
            b357 = b300 = 117;
            break;
         case 251:
            byte b299;
            b357 = b299 = 117;
            break;
         case 252:
            byte b298;
            b357 = b298 = 117;
            break;
         case 253:
            byte b297;
            b357 = b297 = 121;
            break;
         case 255:
            byte b296;
            b357 = b296 = 121;
            break;
         case 256:
            byte b295;
            b357 = b295 = 65;
            break;
         case 257:
            byte b294;
            b357 = b294 = 97;
            break;
         case 258:
            byte b293;
            b357 = b293 = 65;
            break;
         case 259:
            byte b292;
            b357 = b292 = 97;
            break;
         case 260:
            byte b291;
            b357 = b291 = 65;
            break;
         case 261:
            byte b290;
            b357 = b290 = 97;
            break;
         case 262:
            byte b289;
            b357 = b289 = 67;
            break;
         case 263:
            byte b288;
            b357 = b288 = 99;
            break;
         case 264:
            byte b287;
            b357 = b287 = 67;
            break;
         case 265:
            byte b286;
            b357 = b286 = 99;
            break;
         case 266:
            byte b285;
            b357 = b285 = 67;
            break;
         case 267:
            byte b284;
            b357 = b284 = 99;
            break;
         case 268:
            byte b283;
            b357 = b283 = 67;
            break;
         case 269:
            byte b282;
            b357 = b282 = 99;
            break;
         case 270:
            byte b281;
            b357 = b281 = 68;
            break;
         case 271:
            byte b280;
            b357 = b280 = 100;
            break;
         case 272:
            byte b279;
            b357 = b279 = 68;
            break;
         case 273:
            byte b278;
            b357 = b278 = 100;
            break;
         case 274:
            byte b277;
            b357 = b277 = 69;
            break;
         case 275:
            byte b276;
            b357 = b276 = 101;
            break;
         case 276:
            byte b275;
            b357 = b275 = 69;
            break;
         case 277:
            byte b274;
            b357 = b274 = 101;
            break;
         case 278:
            byte b273;
            b357 = b273 = 69;
            break;
         case 279:
            byte b272;
            b357 = b272 = 101;
            break;
         case 280:
            byte b271;
            b357 = b271 = 69;
            break;
         case 281:
            byte b270;
            b357 = b270 = 101;
            break;
         case 282:
            byte b269;
            b357 = b269 = 69;
            break;
         case 283:
            byte b268;
            b357 = b268 = 101;
            break;
         case 284:
            byte b267;
            b357 = b267 = 71;
            break;
         case 285:
            byte b266;
            b357 = b266 = 103;
            break;
         case 286:
            byte b265;
            b357 = b265 = 71;
            break;
         case 287:
            byte b264;
            b357 = b264 = 103;
            break;
         case 288:
            byte b263;
            b357 = b263 = 71;
            break;
         case 289:
            byte b262;
            b357 = b262 = 103;
            break;
         case 290:
            byte b261;
            b357 = b261 = 71;
            break;
         case 291:
            byte b260;
            b357 = b260 = 103;
            break;
         case 292:
            byte b259;
            b357 = b259 = 72;
            break;
         case 293:
            byte b258;
            b357 = b258 = 104;
            break;
         case 294:
            byte b257;
            b357 = b257 = 72;
            break;
         case 295:
            byte b256;
            b357 = b256 = 104;
            break;
         case 296:
            byte b255;
            b357 = b255 = 73;
            break;
         case 297:
            byte b254;
            b357 = b254 = 105;
            break;
         case 298:
            byte b253;
            b357 = b253 = 73;
            break;
         case 299:
            byte b252;
            b357 = b252 = 105;
            break;
         case 300:
            byte b251;
            b357 = b251 = 73;
            break;
         case 301:
            byte b250;
            b357 = b250 = 105;
            break;
         case 302:
            byte b249;
            b357 = b249 = 73;
            break;
         case 303:
            byte b248;
            b357 = b248 = 105;
            break;
         case 304:
            byte b247;
            b357 = b247 = 73;
            break;
         case 305:
            byte b246;
            b357 = b246 = 105;
            break;
         case 308:
            byte b245;
            b357 = b245 = 74;
            break;
         case 309:
            byte b244;
            b357 = b244 = 106;
            break;
         case 310:
            byte b243;
            b357 = b243 = 75;
            break;
         case 311:
            byte b242;
            b357 = b242 = 107;
            break;
         case 313:
            byte b241;
            b357 = b241 = 76;
            break;
         case 314:
            byte b240;
            b357 = b240 = 108;
            break;
         case 315:
            byte b239;
            b357 = b239 = 76;
            break;
         case 316:
            byte b238;
            b357 = b238 = 108;
            break;
         case 317:
            byte b237;
            b357 = b237 = 76;
            break;
         case 318:
            byte b236;
            b357 = b236 = 108;
            break;
         case 321:
            byte b235;
            b357 = b235 = 76;
            break;
         case 322:
            byte b234;
            b357 = b234 = 108;
            break;
         case 323:
            byte b233;
            b357 = b233 = 78;
            break;
         case 324:
            byte b232;
            b357 = b232 = 110;
            break;
         case 325:
            byte b231;
            b357 = b231 = 78;
            break;
         case 326:
            byte b230;
            b357 = b230 = 110;
            break;
         case 327:
            byte b229;
            b357 = b229 = 78;
            break;
         case 328:
            byte b228;
            b357 = b228 = 110;
            break;
         case 332:
            byte b227;
            b357 = b227 = 79;
            break;
         case 333:
            byte b226;
            b357 = b226 = 111;
            break;
         case 334:
            byte b225;
            b357 = b225 = 79;
            break;
         case 335:
            byte b224;
            b357 = b224 = 111;
            break;
         case 336:
            byte b223;
            b357 = b223 = 79;
            break;
         case 337:
            byte b222;
            b357 = b222 = 111;
            break;
         case 338:
            byte b221;
            b357 = b221 = 79;
            break;
         case 339:
            byte b220;
            b357 = b220 = 111;
            break;
         case 340:
            byte b219;
            b357 = b219 = 82;
            break;
         case 341:
            byte b218;
            b357 = b218 = 114;
            break;
         case 342:
            byte b217;
            b357 = b217 = 82;
            break;
         case 343:
            byte b216;
            b357 = b216 = 114;
            break;
         case 344:
            byte b215;
            b357 = b215 = 82;
            break;
         case 345:
            byte b214;
            b357 = b214 = 114;
            break;
         case 346:
            byte b213;
            b357 = b213 = 83;
            break;
         case 347:
            byte b212;
            b357 = b212 = 115;
            break;
         case 348:
            byte b211;
            b357 = b211 = 83;
            break;
         case 349:
            byte b210;
            b357 = b210 = 115;
            break;
         case 350:
            byte b209;
            b357 = b209 = 83;
            break;
         case 351:
            byte b208;
            b357 = b208 = 115;
            break;
         case 352:
            byte b207;
            b357 = b207 = 83;
            break;
         case 353:
            byte b206;
            b357 = b206 = 115;
            break;
         case 354:
            byte b205;
            b357 = b205 = 84;
            break;
         case 355:
            byte b204;
            b357 = b204 = 116;
            break;
         case 356:
            byte b203;
            b357 = b203 = 84;
            break;
         case 357:
            byte b202;
            b357 = b202 = 116;
            break;
         case 358:
            byte b201;
            b357 = b201 = 84;
            break;
         case 359:
            byte b200;
            b357 = b200 = 116;
            break;
         case 360:
            byte b199;
            b357 = b199 = 85;
            break;
         case 361:
            byte b198;
            b357 = b198 = 117;
            break;
         case 362:
            byte b197;
            b357 = b197 = 85;
            break;
         case 363:
            byte b196;
            b357 = b196 = 117;
            break;
         case 364:
            byte b195;
            b357 = b195 = 85;
            break;
         case 365:
            byte b194;
            b357 = b194 = 117;
            break;
         case 366:
            byte b193;
            b357 = b193 = 85;
            break;
         case 367:
            byte b192;
            b357 = b192 = 117;
            break;
         case 368:
            byte b191;
            b357 = b191 = 85;
            break;
         case 369:
            byte b190;
            b357 = b190 = 117;
            break;
         case 370:
            byte b189;
            b357 = b189 = 85;
            break;
         case 371:
            byte b188;
            b357 = b188 = 117;
            break;
         case 372:
            byte b187;
            b357 = b187 = 87;
            break;
         case 373:
            byte b186;
            b357 = b186 = 119;
            break;
         case 374:
            byte b185;
            b357 = b185 = 89;
            break;
         case 375:
            byte b184;
            b357 = b184 = 121;
            break;
         case 376:
            byte b183;
            b357 = b183 = 89;
            break;
         case 377:
            byte b182;
            b357 = b182 = 90;
            break;
         case 378:
            byte b181;
            b357 = b181 = 122;
            break;
         case 379:
            byte b180;
            b357 = b180 = 90;
            break;
         case 380:
            byte b179;
            b357 = b179 = 122;
            break;
         case 381:
            byte b178;
            b357 = b178 = 90;
            break;
         case 382:
            byte b177;
            b357 = b177 = 122;
            break;
         case 384:
            byte b176;
            b357 = b176 = 98;
            break;
         case 393:
            byte b175;
            b357 = b175 = 68;
            break;
         case 401:
            byte b174;
            b357 = b174 = 70;
            break;
         case 402:
            byte b173;
            b357 = b173 = 102;
            break;
         case 407:
            byte b172;
            b357 = b172 = 73;
            break;
         case 410:
            byte b171;
            b357 = b171 = 108;
            break;
         case 415:
            byte b170;
            b357 = b170 = 79;
            break;
         case 416:
            byte b169;
            b357 = b169 = 79;
            break;
         case 417:
            byte b168;
            b357 = b168 = 111;
            break;
         case 427:
            byte b167;
            b357 = b167 = 116;
            break;
         case 430:
            byte b166;
            b357 = b166 = 84;
            break;
         case 431:
            byte b165;
            b357 = b165 = 85;
            break;
         case 432:
            byte b164;
            b357 = b164 = 117;
            break;
         case 438:
            byte b163;
            b357 = b163 = 122;
            break;
         case 461:
            byte b162;
            b357 = b162 = 65;
            break;
         case 462:
            byte b161;
            b357 = b161 = 97;
            break;
         case 463:
            byte b160;
            b357 = b160 = 73;
            break;
         case 464:
            byte b159;
            b357 = b159 = 105;
            break;
         case 465:
            byte b158;
            b357 = b158 = 79;
            break;
         case 466:
            byte b157;
            b357 = b157 = 111;
            break;
         case 467:
            byte b156;
            b357 = b156 = 85;
            break;
         case 468:
            byte b155;
            b357 = b155 = 117;
            break;
         case 469:
            byte b154;
            b357 = b154 = 85;
            break;
         case 470:
            byte b153;
            b357 = b153 = 117;
            break;
         case 471:
            byte b152;
            b357 = b152 = 85;
            break;
         case 472:
            byte b151;
            b357 = b151 = 117;
            break;
         case 473:
            byte b150;
            b357 = b150 = 85;
            break;
         case 474:
            byte b149;
            b357 = b149 = 117;
            break;
         case 475:
            byte b148;
            b357 = b148 = 85;
            break;
         case 476:
            byte b147;
            b357 = b147 = 117;
            break;
         case 478:
            byte b146;
            b357 = b146 = 65;
            break;
         case 479:
            byte b145;
            b357 = b145 = 97;
            break;
         case 484:
            byte b144;
            b357 = b144 = 71;
            break;
         case 485:
            byte b143;
            b357 = b143 = 103;
            break;
         case 486:
            byte b142;
            b357 = b142 = 71;
            break;
         case 487:
            byte b141;
            b357 = b141 = 103;
            break;
         case 488:
            byte b140;
            b357 = b140 = 75;
            break;
         case 489:
            byte b139;
            b357 = b139 = 107;
            break;
         case 490:
            byte b138;
            b357 = b138 = 79;
            break;
         case 491:
            byte b137;
            b357 = b137 = 111;
            break;
         case 492:
            byte b136;
            b357 = b136 = 79;
            break;
         case 493:
            byte b135;
            b357 = b135 = 111;
            break;
         case 496:
            byte b134;
            b357 = b134 = 106;
            break;
         case 609:
            byte b133;
            b357 = b133 = 103;
            break;
         case 697:
            byte b132;
            b357 = b132 = 39;
            break;
         case 698:
            byte b131;
            b357 = b131 = 34;
            break;
         case 700:
            byte b130;
            b357 = b130 = 39;
            break;
         case 708:
            byte b129;
            b357 = b129 = 94;
            break;
         case 710:
            byte b128;
            b357 = b128 = 94;
            break;
         case 712:
            byte b127;
            b357 = b127 = 39;
            break;
         case 715:
            byte b126;
            b357 = b126 = 96;
            break;
         case 717:
            byte b125;
            b357 = b125 = 95;
            break;
         case 732:
            byte b124;
            b357 = b124 = 126;
            break;
         case 768:
            byte b123;
            b357 = b123 = 96;
            break;
         case 770:
            byte b122;
            b357 = b122 = 94;
            break;
         case 771:
            byte b121;
            b357 = b121 = 126;
            break;
         case 782:
            byte b120;
            b357 = b120 = 34;
            break;
         case 817:
            byte b119;
            b357 = b119 = 95;
            break;
         case 818:
            byte b118;
            b357 = b118 = 95;
            break;
         case 8192:
            byte b117;
            b357 = b117 = 32;
            break;
         case 8193:
            byte b116;
            b357 = b116 = 32;
            break;
         case 8194:
            byte b115;
            b357 = b115 = 32;
            break;
         case 8195:
            byte b114;
            b357 = b114 = 32;
            break;
         case 8196:
            byte b113;
            b357 = b113 = 32;
            break;
         case 8197:
            byte b112;
            b357 = b112 = 32;
            break;
         case 8198:
            byte b111;
            b357 = b111 = 32;
            break;
         case 8208:
            byte b110;
            b357 = b110 = 45;
            break;
         case 8209:
            byte b109;
            b357 = b109 = 45;
            break;
         case 8211:
            byte b108;
            b357 = b108 = 45;
            break;
         case 8212:
            byte b107;
            b357 = b107 = 45;
            break;
         case 8216:
            byte b106;
            b357 = b106 = 39;
            break;
         case 8217:
            byte b105;
            b357 = b105 = 39;
            break;
         case 8218:
            byte b104;
            b357 = b104 = 44;
            break;
         case 8220:
            byte b103;
            b357 = b103 = 34;
            break;
         case 8221:
            byte b102;
            b357 = b102 = 34;
            break;
         case 8222:
            byte b101;
            b357 = b101 = 34;
            break;
         case 8226:
            byte b100;
            b357 = b100 = 46;
            break;
         case 8230:
            byte b99;
            b357 = b99 = 46;
            break;
         case 8242:
            byte b98;
            b357 = b98 = 39;
            break;
         case 8245:
            byte b97;
            b357 = b97 = 96;
            break;
         case 8249:
            byte b96;
            b357 = b96 = 60;
            break;
         case 8250:
            byte b95;
            b357 = b95 = 62;
            break;
         case 8482:
            byte b94;
            b357 = b94 = 84;
            break;
         case 65281:
            byte b93;
            b357 = b93 = 33;
            break;
         case 65282:
            byte b92;
            b357 = b92 = 34;
            break;
         case 65283:
            byte b91;
            b357 = b91 = 35;
            break;
         case 65284:
            byte b90;
            b357 = b90 = 36;
            break;
         case 65285:
            byte b89;
            b357 = b89 = 37;
            break;
         case 65286:
            byte b88;
            b357 = b88 = 38;
            break;
         case 65287:
            byte b87;
            b357 = b87 = 39;
            break;
         case 65288:
            byte b86;
            b357 = b86 = 40;
            break;
         case 65289:
            byte b85;
            b357 = b85 = 41;
            break;
         case 65290:
            byte b84;
            b357 = b84 = 42;
            break;
         case 65291:
            byte b83;
            b357 = b83 = 43;
            break;
         case 65292:
            byte b82;
            b357 = b82 = 44;
            break;
         case 65293:
            byte b81;
            b357 = b81 = 45;
            break;
         case 65294:
            byte b80;
            b357 = b80 = 46;
            break;
         case 65295:
            byte b79;
            b357 = b79 = 47;
            break;
         case 65296:
            byte b78;
            b357 = b78 = 48;
            break;
         case 65297:
            byte b77;
            b357 = b77 = 49;
            break;
         case 65298:
            byte b76;
            b357 = b76 = 50;
            break;
         case 65299:
            byte b75;
            b357 = b75 = 51;
            break;
         case 65300:
            byte b74;
            b357 = b74 = 52;
            break;
         case 65301:
            byte b73;
            b357 = b73 = 53;
            break;
         case 65302:
            byte b72;
            b357 = b72 = 54;
            break;
         case 65303:
            byte b71;
            b357 = b71 = 55;
            break;
         case 65304:
            byte b70;
            b357 = b70 = 56;
            break;
         case 65305:
            byte b69;
            b357 = b69 = 57;
            break;
         case 65306:
            byte b68;
            b357 = b68 = 58;
            break;
         case 65307:
            byte b67;
            b357 = b67 = 59;
            break;
         case 65308:
            byte b66;
            b357 = b66 = 60;
            break;
         case 65309:
            byte b65;
            b357 = b65 = 61;
            break;
         case 65310:
            byte b64;
            b357 = b64 = 62;
            break;
         case 65312:
            byte b63;
            b357 = b63 = 64;
            break;
         case 65313:
            byte b62;
            b357 = b62 = 65;
            break;
         case 65314:
            byte b61;
            b357 = b61 = 66;
            break;
         case 65315:
            byte b60;
            b357 = b60 = 67;
            break;
         case 65316:
            byte b59;
            b357 = b59 = 68;
            break;
         case 65317:
            byte b58;
            b357 = b58 = 69;
            break;
         case 65318:
            byte b57;
            b357 = b57 = 70;
            break;
         case 65319:
            byte b56;
            b357 = b56 = 71;
            break;
         case 65320:
            byte b55;
            b357 = b55 = 72;
            break;
         case 65321:
            byte b54;
            b357 = b54 = 73;
            break;
         case 65322:
            byte b53;
            b357 = b53 = 74;
            break;
         case 65323:
            byte b52;
            b357 = b52 = 75;
            break;
         case 65324:
            byte b51;
            b357 = b51 = 76;
            break;
         case 65325:
            byte b50;
            b357 = b50 = 77;
            break;
         case 65326:
            byte b49;
            b357 = b49 = 78;
            break;
         case 65327:
            byte b48;
            b357 = b48 = 79;
            break;
         case 65328:
            byte b47;
            b357 = b47 = 80;
            break;
         case 65329:
            byte b46;
            b357 = b46 = 81;
            break;
         case 65330:
            byte b45;
            b357 = b45 = 82;
            break;
         case 65331:
            byte b44;
            b357 = b44 = 83;
            break;
         case 65332:
            byte b43;
            b357 = b43 = 84;
            break;
         case 65333:
            byte b42;
            b357 = b42 = 85;
            break;
         case 65334:
            byte b41;
            b357 = b41 = 86;
            break;
         case 65335:
            byte b40;
            b357 = b40 = 87;
            break;
         case 65336:
            byte b39;
            b357 = b39 = 88;
            break;
         case 65337:
            byte b38;
            b357 = b38 = 89;
            break;
         case 65338:
            byte b37;
            b357 = b37 = 90;
            break;
         case 65339:
            byte b36;
            b357 = b36 = 91;
            break;
         case 65340:
            byte b35;
            b357 = b35 = 92;
            break;
         case 65341:
            byte b34;
            b357 = b34 = 93;
            break;
         case 65342:
            byte b33;
            b357 = b33 = 94;
            break;
         case 65343:
            byte b32;
            b357 = b32 = 95;
            break;
         case 65344:
            byte b31;
            b357 = b31 = 96;
            break;
         case 65345:
            byte b30;
            b357 = b30 = 97;
            break;
         case 65346:
            byte b29;
            b357 = b29 = 98;
            break;
         case 65347:
            byte b28;
            b357 = b28 = 99;
            break;
         case 65348:
            byte b27;
            b357 = b27 = 100;
            break;
         case 65349:
            byte b26;
            b357 = b26 = 101;
            break;
         case 65350:
            byte b25;
            b357 = b25 = 102;
            break;
         case 65351:
            byte b24;
            b357 = b24 = 103;
            break;
         case 65352:
            byte b23;
            b357 = b23 = 104;
            break;
         case 65353:
            byte b22;
            b357 = b22 = 105;
            break;
         case 65354:
            byte b21;
            b357 = b21 = 106;
            break;
         case 65355:
            byte b20;
            b357 = b20 = 107;
            break;
         case 65356:
            byte b19;
            b357 = b19 = 108;
            break;
         case 65357:
            byte b18;
            b357 = b18 = 109;
            break;
         case 65358:
            byte b17;
            b357 = b17 = 110;
            break;
         case 65359:
            byte b16;
            b357 = b16 = 111;
            break;
         case 65360:
            byte b15;
            b357 = b15 = 112;
            break;
         case 65361:
            byte b14;
            b357 = b14 = 113;
            break;
         case 65362:
            byte b13;
            b357 = b13 = 114;
            break;
         case 65363:
            byte b12;
            b357 = b12 = 115;
            break;
         case 65364:
            byte b11;
            b357 = b11 = 116;
            break;
         case 65365:
            byte b10;
            b357 = b10 = 117;
            break;
         case 65366:
            byte b9;
            b357 = b9 = 118;
            break;
         case 65367:
            byte b8;
            b357 = b8 = 119;
            break;
         case 65368:
            byte b7;
            b357 = b7 = 120;
            break;
         case 65369:
            byte b6;
            b357 = b6 = 121;
            break;
         case 65370:
            byte b5;
            b357 = b5 = 122;
            break;
         case 65371:
            byte b4;
            b357 = b4 = 123;
            break;
         case 65372:
            byte b3;
            b357 = b3 = 124;
            break;
         case 65373:
            byte b2;
            b357 = b2 = 125;
            break;
         case 65374:
            byte b1;
            b357 = b1 = 126;
            break;
         default:
            byte b0;
            b357 = b0 = 63;
      }

      return (byte)b357;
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
      spr_u2031_.put(128, 128);
      spr_u2031_.put(129, 129);
      spr_u2031_.put(130, 130);
      spr_u2031_.put(131, 131);
      spr_u2031_.put(132, 132);
      spr_u2031_.put(133, 133);
      spr_u2031_.put(134, 134);
      spr_u2031_.put(135, 135);
      spr_u2031_.put(136, 136);
      spr_u2031_.put(137, 137);
      spr_u2031_.put(138, 138);
      spr_u2031_.put(139, 139);
      spr_u2031_.put(140, 140);
      spr_u2031_.put(141, 141);
      spr_u2031_.put(142, 142);
      spr_u2031_.put(143, 143);
      spr_u2031_.put(144, 144);
      spr_u2031_.put(145, 145);
      spr_u2031_.put(146, 146);
      spr_u2031_.put(147, 147);
      spr_u2031_.put(148, 148);
      spr_u2031_.put(149, 149);
      spr_u2031_.put(150, 150);
      spr_u2031_.put(151, 151);
      spr_u2031_.put(152, 152);
      spr_u2031_.put(153, 153);
      spr_u2031_.put(154, 154);
      spr_u2031_.put(155, 155);
      spr_u2031_.put(156, 156);
      spr_u2031_.put(157, 157);
      spr_u2031_.put(158, 158);
      spr_u2031_.put(159, 159);
      spr_u2031_.put(160, 160);
      spr_u2031_.put(161, 63388);
      spr_u2031_.put(162, 162);
      spr_u2031_.put(163, 163);
      spr_u2031_.put(164, 164);
      spr_u2031_.put(165, 165);
      spr_u2031_.put(166, 166);
      spr_u2031_.put(167, 167);
      spr_u2031_.put(168, 168);
      spr_u2031_.put(169, 169);
      spr_u2031_.put(170, 215);
      spr_u2031_.put(171, 171);
      spr_u2031_.put(172, 172);
      spr_u2031_.put(173, 173);
      spr_u2031_.put(174, 174);
      spr_u2031_.put(175, 8254);
      spr_u2031_.put(176, 176);
      spr_u2031_.put(177, 177);
      spr_u2031_.put(178, 178);
      spr_u2031_.put(179, 179);
      spr_u2031_.put(180, 180);
      spr_u2031_.put(181, 181);
      spr_u2031_.put(182, 182);
      spr_u2031_.put(183, 183);
      spr_u2031_.put(184, 184);
      spr_u2031_.put(185, 185);
      spr_u2031_.put(186, 247);
      spr_u2031_.put(187, 187);
      spr_u2031_.put(188, 188);
      spr_u2031_.put(189, 189);
      spr_u2031_.put(190, 190);
      spr_u2031_.put(191, 63389);
      spr_u2031_.put(192, 63390);
      spr_u2031_.put(193, 63391);
      spr_u2031_.put(194, 63392);
      spr_u2031_.put(195, 63393);
      spr_u2031_.put(196, 63394);
      spr_u2031_.put(197, 63395);
      spr_u2031_.put(198, 63396);
      spr_u2031_.put(199, 63397);
      spr_u2031_.put(200, 63398);
      spr_u2031_.put(201, 63399);
      spr_u2031_.put(202, 63400);
      spr_u2031_.put(203, 63401);
      spr_u2031_.put(204, 63402);
      spr_u2031_.put(205, 63403);
      spr_u2031_.put(206, 63404);
      spr_u2031_.put(207, 63405);
      spr_u2031_.put(208, 63406);
      spr_u2031_.put(209, 63407);
      spr_u2031_.put(210, 63408);
      spr_u2031_.put(211, 63409);
      spr_u2031_.put(212, 63410);
      spr_u2031_.put(213, 63411);
      spr_u2031_.put(214, 63412);
      spr_u2031_.put(215, 63413);
      spr_u2031_.put(216, 63414);
      spr_u2031_.put(217, 63415);
      spr_u2031_.put(218, 63416);
      spr_u2031_.put(219, 63417);
      spr_u2031_.put(220, 63418);
      spr_u2031_.put(221, 63419);
      spr_u2031_.put(222, 63420);
      spr_u2031_.put(223, 8215);
      spr_u2031_.put(224, 1488);
      spr_u2031_.put(225, 1489);
      spr_u2031_.put(226, 1490);
      spr_u2031_.put(227, 1491);
      spr_u2031_.put(228, 1492);
      spr_u2031_.put(229, 1493);
      spr_u2031_.put(230, 1494);
      spr_u2031_.put(231, 1495);
      spr_u2031_.put(232, 1496);
      spr_u2031_.put(233, 1497);
      spr_u2031_.put(234, 1498);
      spr_u2031_.put(235, 1499);
      spr_u2031_.put(236, 1500);
      spr_u2031_.put(237, 1501);
      spr_u2031_.put(238, 1502);
      spr_u2031_.put(239, 1503);
      spr_u2031_.put(240, 1504);
      spr_u2031_.put(241, 1505);
      spr_u2031_.put(242, 1506);
      spr_u2031_.put(243, 1507);
      spr_u2031_.put(244, 1508);
      spr_u2031_.put(245, 1509);
      spr_u2031_.put(246, 1510);
      spr_u2031_.put(247, 1511);
      spr_u2031_.put(248, 1512);
      spr_u2031_.put(249, 1513);
      spr_u2031_.put(250, 1514);
      spr_u2031_.put(251, 63421);
      spr_u2031_.put(252, 63422);
      spr_u2031_.put(253, 63423);
      spr_u2031_.put(254, 63424);
      spr_u2031_.put(255, 63425);
      Iterator iterator = spr_u2031_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u201D_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }

   public sprdpda() {
      super(38598);
   }
}
