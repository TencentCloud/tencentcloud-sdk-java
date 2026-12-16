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
package com.tencentcloudapi.waf.v20180125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AttackLogInfo extends AbstractModel {

    /**
    * <p>攻击日志的详情内容</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>日志文件名称</p>
    */
    @SerializedName("FileName")
    @Expose
    private String FileName;

    /**
    * <p>日志来源</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>日志时间</p>
    */
    @SerializedName("TimeStamp")
    @Expose
    private String TimeStamp;

    /**
     * Get <p>攻击日志的详情内容</p> 
     * @return Content <p>攻击日志的详情内容</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>攻击日志的详情内容</p>
     * @param Content <p>攻击日志的详情内容</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>日志文件名称</p> 
     * @return FileName <p>日志文件名称</p>
     */
    public String getFileName() {
        return this.FileName;
    }

    /**
     * Set <p>日志文件名称</p>
     * @param FileName <p>日志文件名称</p>
     */
    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    /**
     * Get <p>日志来源</p> 
     * @return Source <p>日志来源</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>日志来源</p>
     * @param Source <p>日志来源</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>日志时间</p> 
     * @return TimeStamp <p>日志时间</p>
     */
    public String getTimeStamp() {
        return this.TimeStamp;
    }

    /**
     * Set <p>日志时间</p>
     * @param TimeStamp <p>日志时间</p>
     */
    public void setTimeStamp(String TimeStamp) {
        this.TimeStamp = TimeStamp;
    }

    public AttackLogInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AttackLogInfo(AttackLogInfo source) {
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.FileName != null) {
            this.FileName = new String(source.FileName);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.TimeStamp != null) {
            this.TimeStamp = new String(source.TimeStamp);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "FileName", this.FileName);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "TimeStamp", this.TimeStamp);

    }
}

