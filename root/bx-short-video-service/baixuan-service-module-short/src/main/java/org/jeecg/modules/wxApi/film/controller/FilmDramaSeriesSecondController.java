package org.jeecg.modules.wxApi.film.controller;

import org.jeecg.modules.wxApi.film.entity.FilmDramaSeriesSecond;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesSecondService;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.common.system.base.controller.JeecgController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.annotations.Api;

/**
 * @Description: 剧集操作
 * @Author: jeecg-boot
 * @Date:   2024-05-10
 * @Version: V1.0
 */
@Slf4j
@Api(tags="剧集操作")
@RestController
@RequestMapping("/film/filmDramaSeriesSecond")
public class FilmDramaSeriesSecondController extends JeecgController<FilmDramaSeriesSecond, IFilmDramaSeriesSecondService> {
	@Autowired
	private IFilmDramaSeriesSecondService filmDramaSeriesSecondService;


}
