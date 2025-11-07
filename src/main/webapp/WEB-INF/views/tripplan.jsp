<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List, com.ssafy.model.dto.Attraction" %>
<%
    List<Attraction> attractions = (List<Attraction>)request.getAttribute("attractions");
    String msg = (String)request.getAttribute("msg");
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8" />
    <title>여행계획 만들기</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" />
    <script>
    function addPlaceRow() {
        var row = document.querySelector('.place-row-template').cloneNode(true);
        row.classList.remove('place-row-template');
        row.style.display = '';
        // name에 [] 붙이기
        row.querySelector('select[name="placeId"]').setAttribute('name', 'placeId[]');
        row.querySelector('input[name="orderNum"]').setAttribute('name', 'orderNum[]');
        row.querySelector('input[name="memo"]').setAttribute('name', 'memo[]');
        document.getElementById('places').appendChild(row);
    }
    function removePlaceRow(btn) {
        btn.closest('.row').remove();
    }
    window.onload = function() {
        // 첫 행에도 name에 [] 붙이기
        var firstRow = document.querySelector('#places .row:not(.place-row-template)');
        if (firstRow) {
            firstRow.querySelector('select[name="placeId"]').setAttribute('name', 'placeId[]');
            firstRow.querySelector('input[name="orderNum"]').setAttribute('name', 'orderNum[]');
            firstRow.querySelector('input[name="memo"]').setAttribute('name', 'memo[]');
        }
        // 폼 제출 전 관광지, 순서 검증
        document.querySelector('form[method="post"]').onsubmit = function() {
            var rows = document.querySelectorAll('#places .row');
            for (var row of rows) {
                // placeId와 orderNum이 없거나 빈 값이면 제출 막기
                var placeId = row.querySelector('select[name="placeId[]"]').value;
                var orderNum = row.querySelector('input[name="orderNum[]"]').value;
                if (!placeId || !orderNum) {
                    alert("관광지와 순서는 반드시 선택해주세요.");
                    return false;
                }
            }
            return true;
        };
    }
    </script>
</head>
<body>
<div class="container py-5">
    <h2 class="mb-4">여행계획 만들기</h2>
    <% if (msg != null) { %>
        <div class="alert alert-danger"><%=msg%></div>
    <% } %>

    <!-- 관광지 검색 폼 -->
    <form method="get" action="tripplan" class="mb-3">
        <input type="hidden" name="action" value="searchPlace" />
        <input type="text" class="form-control" name="keyword" placeholder="관광지명으로 검색" style="width:70%;display:inline-block;" />
        <button type="submit" class="btn btn-secondary" style="width:28%;">검색</button>
    </form>

    <!-- 여행계획 등록 폼: 항상 노출 -->
    <form method="post" action="tripplan">
        <input type="hidden" name="action" value="create" />
        <div class="mb-3">
            <label class="form-label">여행 제목</label>
            <input type="text" class="form-control" name="title" required />
        </div>
        <div class="mb-3">
            <label class="form-label">시작일</label>
            <input type="date" class="form-control" name="startDate" required />
        </div>
        <div class="mb-3">
            <label class="form-label">종료일</label>
            <input type="date" class="form-control" name="endDate" required />
        </div>
        <h5 class="mt-4">여행지 추가</h5>
        <div id="places">
            <div class="row mb-2 place-row-template" style="display:none;">
                <div class="col">
                    <select class="form-control" name="placeId">
                        <option value="">관광지 선택</option>
                        <% if (attractions != null) {
                            for (Attraction attr : attractions) { %>
                                <option value="<%=attr.getNo()%>"><%=attr.getTitle()%></option>
                        <% }} %>
                    </select>
                </div>
                <div class="col">
                    <input type="number" class="form-control" name="orderNum" placeholder="순서" />
                </div>
                <div class="col">
                    <input type="text" class="form-control" name="memo" placeholder="메모" />
                </div>
                <div class="col">
                    <button type="button" class="btn btn-danger" onclick="removePlaceRow(this)">삭제</button>
                </div>
            </div>
            <!-- 첫번째 행 항상 존재 -->
            <div class="row mb-2">
                <div class="col">
                    <select class="form-control" name="placeId">
                        <option value="">관광지 선택</option>
                        <% if (attractions != null) {
                            for (Attraction attr : attractions) { %>
                                <option value="<%=attr.getNo()%>"><%=attr.getTitle()%></option>
                        <% }} %>
                    </select>
                </div>
                <div class="col">
                    <input type="number" class="form-control" name="orderNum" placeholder="순서" />
                </div>
                <div class="col">
                    <input type="text" class="form-control" name="memo" placeholder="메모" />
                </div>
                <div class="col">
                    <button type="button" class="btn btn-danger" onclick="removePlaceRow(this)">삭제</button>
                </div>
            </div>
        </div>
        <button type="button" class="btn btn-success mt-2" onclick="addPlaceRow()">여행지 추가</button>
        <button type="submit" class="btn btn-primary w-100 mt-3">여행계획 저장</button>
    </form>
    <a href="tripplan?action=list" class="btn btn-secondary w-100 mt-2">목록으로</a>
</div>
</body>
</html>