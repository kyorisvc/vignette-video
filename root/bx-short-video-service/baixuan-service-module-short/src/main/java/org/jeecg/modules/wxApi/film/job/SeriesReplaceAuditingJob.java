package org.jeecg.modules.wxApi.film.job;

import org.jeecg.modules.wxApi.film.service.IFilmDramaSeriesService;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class SeriesReplaceAuditingJob implements Job {

    @Resource
    private IFilmDramaSeriesService filmDramaSeriesService;

    @Override
    public void execute(JobExecutionContext jobExecutionContext) {
        filmDramaSeriesService.replaceAuditingStatusCheck();
    }
}
