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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InferenceProbe extends AbstractModel {

    /**
    * <p>探针检查类型。</p><p>枚举值：</p><ul><li>HTTPGet： HTTP GET 方式检查；</li><li>TCPSocket： TCP 套接字方式检查；</li><li>GRPC： GRPC 方式检查。</li></ul><p>默认值：HTTPGet</p>
    */
    @SerializedName("ProbeType")
    @Expose
    private String ProbeType;

    /**
    * <p>HTTP GET 请求检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>HTTPGet</code> 时必填。</p><p> 探测    HTTP 响应状态码大于等于 200 且小于 400 时判定为健康。</p>
    */
    @SerializedName("HTTPGet")
    @Expose
    private InferenceProbeHTTPGetConfig HTTPGet;

    /**
    * <p>TCP 套接字检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>TCPSocket</code> 时必填。</p><p>探测成功建立 TCP 连接即视为健康。</p>
    */
    @SerializedName("TCPSocket")
    @Expose
    private InferenceProbeTCPSocketConfig TCPSocket;

    /**
    * <p>GRPC 检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>GRPC</code> 时必填。</p><p>调用 gRPC 健康检查接口，响应的 <code>status</code> 为 <code>SERVING</code> 视为健康。</p>
    */
    @SerializedName("GRPC")
    @Expose
    private InferenceProbeGRPCConfig GRPC;

    /**
    * <p>初始延迟时间。</p><p>取值范围：[0, 600]</p><p>单位：秒</p><p>默认值：0</p>
    */
    @SerializedName("InitialDelaySeconds")
    @Expose
    private Long InitialDelaySeconds;

    /**
    * <p>探测时间间隔。</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：10</p>
    */
    @SerializedName("PeriodSeconds")
    @Expose
    private Long PeriodSeconds;

    /**
    * <p>探测超时时间</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：1</p>
    */
    @SerializedName("TimeoutSeconds")
    @Expose
    private Long TimeoutSeconds;

    /**
    * <p>探测成功阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：1</p><p>启动探针和存活探针取值固定为 1 。</p>
    */
    @SerializedName("SuccessThreshold")
    @Expose
    private Long SuccessThreshold;

    /**
    * <p>探测失败阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：3</p>
    */
    @SerializedName("FailureThreshold")
    @Expose
    private Long FailureThreshold;

    /**
     * Get <p>探针检查类型。</p><p>枚举值：</p><ul><li>HTTPGet： HTTP GET 方式检查；</li><li>TCPSocket： TCP 套接字方式检查；</li><li>GRPC： GRPC 方式检查。</li></ul><p>默认值：HTTPGet</p> 
     * @return ProbeType <p>探针检查类型。</p><p>枚举值：</p><ul><li>HTTPGet： HTTP GET 方式检查；</li><li>TCPSocket： TCP 套接字方式检查；</li><li>GRPC： GRPC 方式检查。</li></ul><p>默认值：HTTPGet</p>
     */
    public String getProbeType() {
        return this.ProbeType;
    }

    /**
     * Set <p>探针检查类型。</p><p>枚举值：</p><ul><li>HTTPGet： HTTP GET 方式检查；</li><li>TCPSocket： TCP 套接字方式检查；</li><li>GRPC： GRPC 方式检查。</li></ul><p>默认值：HTTPGet</p>
     * @param ProbeType <p>探针检查类型。</p><p>枚举值：</p><ul><li>HTTPGet： HTTP GET 方式检查；</li><li>TCPSocket： TCP 套接字方式检查；</li><li>GRPC： GRPC 方式检查。</li></ul><p>默认值：HTTPGet</p>
     */
    public void setProbeType(String ProbeType) {
        this.ProbeType = ProbeType;
    }

    /**
     * Get <p>HTTP GET 请求检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>HTTPGet</code> 时必填。</p><p> 探测    HTTP 响应状态码大于等于 200 且小于 400 时判定为健康。</p> 
     * @return HTTPGet <p>HTTP GET 请求检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>HTTPGet</code> 时必填。</p><p> 探测    HTTP 响应状态码大于等于 200 且小于 400 时判定为健康。</p>
     */
    public InferenceProbeHTTPGetConfig getHTTPGet() {
        return this.HTTPGet;
    }

    /**
     * Set <p>HTTP GET 请求检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>HTTPGet</code> 时必填。</p><p> 探测    HTTP 响应状态码大于等于 200 且小于 400 时判定为健康。</p>
     * @param HTTPGet <p>HTTP GET 请求检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>HTTPGet</code> 时必填。</p><p> 探测    HTTP 响应状态码大于等于 200 且小于 400 时判定为健康。</p>
     */
    public void setHTTPGet(InferenceProbeHTTPGetConfig HTTPGet) {
        this.HTTPGet = HTTPGet;
    }

    /**
     * Get <p>TCP 套接字检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>TCPSocket</code> 时必填。</p><p>探测成功建立 TCP 连接即视为健康。</p> 
     * @return TCPSocket <p>TCP 套接字检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>TCPSocket</code> 时必填。</p><p>探测成功建立 TCP 连接即视为健康。</p>
     */
    public InferenceProbeTCPSocketConfig getTCPSocket() {
        return this.TCPSocket;
    }

    /**
     * Set <p>TCP 套接字检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>TCPSocket</code> 时必填。</p><p>探测成功建立 TCP 连接即视为健康。</p>
     * @param TCPSocket <p>TCP 套接字检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>TCPSocket</code> 时必填。</p><p>探测成功建立 TCP 连接即视为健康。</p>
     */
    public void setTCPSocket(InferenceProbeTCPSocketConfig TCPSocket) {
        this.TCPSocket = TCPSocket;
    }

    /**
     * Get <p>GRPC 检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>GRPC</code> 时必填。</p><p>调用 gRPC 健康检查接口，响应的 <code>status</code> 为 <code>SERVING</code> 视为健康。</p> 
     * @return GRPC <p>GRPC 检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>GRPC</code> 时必填。</p><p>调用 gRPC 健康检查接口，响应的 <code>status</code> 为 <code>SERVING</code> 视为健康。</p>
     */
    public InferenceProbeGRPCConfig getGRPC() {
        return this.GRPC;
    }

    /**
     * Set <p>GRPC 检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>GRPC</code> 时必填。</p><p>调用 gRPC 健康检查接口，响应的 <code>status</code> 为 <code>SERVING</code> 视为健康。</p>
     * @param GRPC <p>GRPC 检查配置。</p><p>入参限制：<code>ProbeType</code> 取值为 <code>GRPC</code> 时必填。</p><p>调用 gRPC 健康检查接口，响应的 <code>status</code> 为 <code>SERVING</code> 视为健康。</p>
     */
    public void setGRPC(InferenceProbeGRPCConfig GRPC) {
        this.GRPC = GRPC;
    }

    /**
     * Get <p>初始延迟时间。</p><p>取值范围：[0, 600]</p><p>单位：秒</p><p>默认值：0</p> 
     * @return InitialDelaySeconds <p>初始延迟时间。</p><p>取值范围：[0, 600]</p><p>单位：秒</p><p>默认值：0</p>
     */
    public Long getInitialDelaySeconds() {
        return this.InitialDelaySeconds;
    }

    /**
     * Set <p>初始延迟时间。</p><p>取值范围：[0, 600]</p><p>单位：秒</p><p>默认值：0</p>
     * @param InitialDelaySeconds <p>初始延迟时间。</p><p>取值范围：[0, 600]</p><p>单位：秒</p><p>默认值：0</p>
     */
    public void setInitialDelaySeconds(Long InitialDelaySeconds) {
        this.InitialDelaySeconds = InitialDelaySeconds;
    }

    /**
     * Get <p>探测时间间隔。</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：10</p> 
     * @return PeriodSeconds <p>探测时间间隔。</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：10</p>
     */
    public Long getPeriodSeconds() {
        return this.PeriodSeconds;
    }

    /**
     * Set <p>探测时间间隔。</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：10</p>
     * @param PeriodSeconds <p>探测时间间隔。</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：10</p>
     */
    public void setPeriodSeconds(Long PeriodSeconds) {
        this.PeriodSeconds = PeriodSeconds;
    }

    /**
     * Get <p>探测超时时间</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：1</p> 
     * @return TimeoutSeconds <p>探测超时时间</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：1</p>
     */
    public Long getTimeoutSeconds() {
        return this.TimeoutSeconds;
    }

    /**
     * Set <p>探测超时时间</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：1</p>
     * @param TimeoutSeconds <p>探测超时时间</p><p>取值范围：[1, 120]</p><p>单位：秒</p><p>默认值：1</p>
     */
    public void setTimeoutSeconds(Long TimeoutSeconds) {
        this.TimeoutSeconds = TimeoutSeconds;
    }

    /**
     * Get <p>探测成功阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：1</p><p>启动探针和存活探针取值固定为 1 。</p> 
     * @return SuccessThreshold <p>探测成功阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：1</p><p>启动探针和存活探针取值固定为 1 。</p>
     */
    public Long getSuccessThreshold() {
        return this.SuccessThreshold;
    }

    /**
     * Set <p>探测成功阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：1</p><p>启动探针和存活探针取值固定为 1 。</p>
     * @param SuccessThreshold <p>探测成功阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：1</p><p>启动探针和存活探针取值固定为 1 。</p>
     */
    public void setSuccessThreshold(Long SuccessThreshold) {
        this.SuccessThreshold = SuccessThreshold;
    }

    /**
     * Get <p>探测失败阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：3</p> 
     * @return FailureThreshold <p>探测失败阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：3</p>
     */
    public Long getFailureThreshold() {
        return this.FailureThreshold;
    }

    /**
     * Set <p>探测失败阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：3</p>
     * @param FailureThreshold <p>探测失败阈值。</p><p>取值范围：[1, 120]</p><p>单位：次</p><p>默认值：3</p>
     */
    public void setFailureThreshold(Long FailureThreshold) {
        this.FailureThreshold = FailureThreshold;
    }

    public InferenceProbe() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InferenceProbe(InferenceProbe source) {
        if (source.ProbeType != null) {
            this.ProbeType = new String(source.ProbeType);
        }
        if (source.HTTPGet != null) {
            this.HTTPGet = new InferenceProbeHTTPGetConfig(source.HTTPGet);
        }
        if (source.TCPSocket != null) {
            this.TCPSocket = new InferenceProbeTCPSocketConfig(source.TCPSocket);
        }
        if (source.GRPC != null) {
            this.GRPC = new InferenceProbeGRPCConfig(source.GRPC);
        }
        if (source.InitialDelaySeconds != null) {
            this.InitialDelaySeconds = new Long(source.InitialDelaySeconds);
        }
        if (source.PeriodSeconds != null) {
            this.PeriodSeconds = new Long(source.PeriodSeconds);
        }
        if (source.TimeoutSeconds != null) {
            this.TimeoutSeconds = new Long(source.TimeoutSeconds);
        }
        if (source.SuccessThreshold != null) {
            this.SuccessThreshold = new Long(source.SuccessThreshold);
        }
        if (source.FailureThreshold != null) {
            this.FailureThreshold = new Long(source.FailureThreshold);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProbeType", this.ProbeType);
        this.setParamObj(map, prefix + "HTTPGet.", this.HTTPGet);
        this.setParamObj(map, prefix + "TCPSocket.", this.TCPSocket);
        this.setParamObj(map, prefix + "GRPC.", this.GRPC);
        this.setParamSimple(map, prefix + "InitialDelaySeconds", this.InitialDelaySeconds);
        this.setParamSimple(map, prefix + "PeriodSeconds", this.PeriodSeconds);
        this.setParamSimple(map, prefix + "TimeoutSeconds", this.TimeoutSeconds);
        this.setParamSimple(map, prefix + "SuccessThreshold", this.SuccessThreshold);
        this.setParamSimple(map, prefix + "FailureThreshold", this.FailureThreshold);

    }
}

