/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ProcessProgress extends AbstractModel {

    /**
    * <p>步骤的状态， 包括：notStarted(未开始)、running(运行中)、success(成功)、failed(失败)等</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>进度信息</p>
    */
    @SerializedName("Percent")
    @Expose
    private Long Percent;

    /**
    * <p>总的步骤数</p>
    */
    @SerializedName("StepAll")
    @Expose
    private Long StepAll;

    /**
    * <p>当前进行的步骤</p>
    */
    @SerializedName("StepNow")
    @Expose
    private Long StepNow;

    /**
    * <p>当前步骤输出提示信息</p>
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * <p>步骤信息</p>
    */
    @SerializedName("Steps")
    @Expose
    private StepDetailInfo [] Steps;

    /**
     * Get <p>步骤的状态， 包括：notStarted(未开始)、running(运行中)、success(成功)、failed(失败)等</p> 
     * @return Status <p>步骤的状态， 包括：notStarted(未开始)、running(运行中)、success(成功)、failed(失败)等</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>步骤的状态， 包括：notStarted(未开始)、running(运行中)、success(成功)、failed(失败)等</p>
     * @param Status <p>步骤的状态， 包括：notStarted(未开始)、running(运行中)、success(成功)、failed(失败)等</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>进度信息</p> 
     * @return Percent <p>进度信息</p>
     */
    public Long getPercent() {
        return this.Percent;
    }

    /**
     * Set <p>进度信息</p>
     * @param Percent <p>进度信息</p>
     */
    public void setPercent(Long Percent) {
        this.Percent = Percent;
    }

    /**
     * Get <p>总的步骤数</p> 
     * @return StepAll <p>总的步骤数</p>
     */
    public Long getStepAll() {
        return this.StepAll;
    }

    /**
     * Set <p>总的步骤数</p>
     * @param StepAll <p>总的步骤数</p>
     */
    public void setStepAll(Long StepAll) {
        this.StepAll = StepAll;
    }

    /**
     * Get <p>当前进行的步骤</p> 
     * @return StepNow <p>当前进行的步骤</p>
     */
    public Long getStepNow() {
        return this.StepNow;
    }

    /**
     * Set <p>当前进行的步骤</p>
     * @param StepNow <p>当前进行的步骤</p>
     */
    public void setStepNow(Long StepNow) {
        this.StepNow = StepNow;
    }

    /**
     * Get <p>当前步骤输出提示信息</p> 
     * @return Message <p>当前步骤输出提示信息</p>
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>当前步骤输出提示信息</p>
     * @param Message <p>当前步骤输出提示信息</p>
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get <p>步骤信息</p> 
     * @return Steps <p>步骤信息</p>
     */
    public StepDetailInfo [] getSteps() {
        return this.Steps;
    }

    /**
     * Set <p>步骤信息</p>
     * @param Steps <p>步骤信息</p>
     */
    public void setSteps(StepDetailInfo [] Steps) {
        this.Steps = Steps;
    }

    public ProcessProgress() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProcessProgress(ProcessProgress source) {
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Percent != null) {
            this.Percent = new Long(source.Percent);
        }
        if (source.StepAll != null) {
            this.StepAll = new Long(source.StepAll);
        }
        if (source.StepNow != null) {
            this.StepNow = new Long(source.StepNow);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.Steps != null) {
            this.Steps = new StepDetailInfo[source.Steps.length];
            for (int i = 0; i < source.Steps.length; i++) {
                this.Steps[i] = new StepDetailInfo(source.Steps[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Percent", this.Percent);
        this.setParamSimple(map, prefix + "StepAll", this.StepAll);
        this.setParamSimple(map, prefix + "StepNow", this.StepNow);
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArrayObj(map, prefix + "Steps.", this.Steps);

    }
}

