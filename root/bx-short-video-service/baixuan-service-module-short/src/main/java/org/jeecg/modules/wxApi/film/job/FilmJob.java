package org.jeecg.modules.wxApi.film.job;

import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
public class FilmJob implements Job {

    @Resource
    private IFilmDramaSeriesService filmDramaSeriesService;

    @Override
    public void execute(JobExecutionContext jobExecutionContext) {
        filmDramaSeriesService.checkSynchronousStatus();
    }
}
