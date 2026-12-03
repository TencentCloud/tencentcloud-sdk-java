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
package com.tencentcloudapi.adp.v20260520.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CommandExecutionInfo extends AbstractModel {

    /**
    * <p>命令参数；一期为空</p>
    */
    @SerializedName("Args")
    @Expose
    private String Args;

    /**
    * <p>命令名，一期仅支持 goal</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>命令执行状态</p><p>枚举值：</p><ul><li>0： 未指定</li><li>1： 执行中：创建目标后进入执行状态</li><li>2： 已暂停：用户停止生成</li><li>3： 已完成：模型标记目标已达成</li><li>4： 已阻塞：模型标记遇到阻塞或系统熔断</li><li>5： 预算耗尽：执行步数预算耗尽</li><li>6： 失败：Run 执行出错或被审核中断</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>命令结束原因</p>
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
    * <p>命令运行步数</p>
    */
    @SerializedName("Round")
    @Expose
    private Long Round;

    /**
    * <p>命令开始时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>命令结束时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>命令耗时（毫秒）</p>
    */
    @SerializedName("ElapsedMs")
    @Expose
    private String ElapsedMs;

    /**
     * Get <p>命令参数；一期为空</p> 
     * @return Args <p>命令参数；一期为空</p>
     */
    public String getArgs() {
        return this.Args;
    }

    /**
     * Set <p>命令参数；一期为空</p>
     * @param Args <p>命令参数；一期为空</p>
     */
    public void setArgs(String Args) {
        this.Args = Args;
    }

    /**
     * Get <p>命令名，一期仅支持 goal</p> 
     * @return Name <p>命令名，一期仅支持 goal</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>命令名，一期仅支持 goal</p>
     * @param Name <p>命令名，一期仅支持 goal</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>命令执行状态</p><p>枚举值：</p><ul><li>0： 未指定</li><li>1： 执行中：创建目标后进入执行状态</li><li>2： 已暂停：用户停止生成</li><li>3： 已完成：模型标记目标已达成</li><li>4： 已阻塞：模型标记遇到阻塞或系统熔断</li><li>5： 预算耗尽：执行步数预算耗尽</li><li>6： 失败：Run 执行出错或被审核中断</li></ul> 
     * @return Status <p>命令执行状态</p><p>枚举值：</p><ul><li>0： 未指定</li><li>1： 执行中：创建目标后进入执行状态</li><li>2： 已暂停：用户停止生成</li><li>3： 已完成：模型标记目标已达成</li><li>4： 已阻塞：模型标记遇到阻塞或系统熔断</li><li>5： 预算耗尽：执行步数预算耗尽</li><li>6： 失败：Run 执行出错或被审核中断</li></ul>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>命令执行状态</p><p>枚举值：</p><ul><li>0： 未指定</li><li>1： 执行中：创建目标后进入执行状态</li><li>2： 已暂停：用户停止生成</li><li>3： 已完成：模型标记目标已达成</li><li>4： 已阻塞：模型标记遇到阻塞或系统熔断</li><li>5： 预算耗尽：执行步数预算耗尽</li><li>6： 失败：Run 执行出错或被审核中断</li></ul>
     * @param Status <p>命令执行状态</p><p>枚举值：</p><ul><li>0： 未指定</li><li>1： 执行中：创建目标后进入执行状态</li><li>2： 已暂停：用户停止生成</li><li>3： 已完成：模型标记目标已达成</li><li>4： 已阻塞：模型标记遇到阻塞或系统熔断</li><li>5： 预算耗尽：执行步数预算耗尽</li><li>6： 失败：Run 执行出错或被审核中断</li></ul>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>命令结束原因</p> 
     * @return Reason <p>命令结束原因</p>
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set <p>命令结束原因</p>
     * @param Reason <p>命令结束原因</p>
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    /**
     * Get <p>命令运行步数</p> 
     * @return Round <p>命令运行步数</p>
     */
    public Long getRound() {
        return this.Round;
    }

    /**
     * Set <p>命令运行步数</p>
     * @param Round <p>命令运行步数</p>
     */
    public void setRound(Long Round) {
        this.Round = Round;
    }

    /**
     * Get <p>命令开始时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p> 
     * @return StartTime <p>命令开始时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>命令开始时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p>
     * @param StartTime <p>命令开始时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>命令结束时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p> 
     * @return EndTime <p>命令结束时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>命令结束时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p>
     * @param EndTime <p>命令结束时间（毫秒级时间戳）</p><p>参数格式：YYYY-MM-DD hh:mm:ss</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>命令耗时（毫秒）</p> 
     * @return ElapsedMs <p>命令耗时（毫秒）</p>
     */
    public String getElapsedMs() {
        return this.ElapsedMs;
    }

    /**
     * Set <p>命令耗时（毫秒）</p>
     * @param ElapsedMs <p>命令耗时（毫秒）</p>
     */
    public void setElapsedMs(String ElapsedMs) {
        this.ElapsedMs = ElapsedMs;
    }

    public CommandExecutionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CommandExecutionInfo(CommandExecutionInfo source) {
        if (source.Args != null) {
            this.Args = new String(source.Args);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
        }
        if (source.Round != null) {
            this.Round = new Long(source.Round);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ElapsedMs != null) {
            this.ElapsedMs = new String(source.ElapsedMs);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Args", this.Args);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Reason", this.Reason);
        this.setParamSimple(map, prefix + "Round", this.Round);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ElapsedMs", this.ElapsedMs);

    }
}

